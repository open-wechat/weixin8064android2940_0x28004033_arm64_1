package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tav.decoder.EncoderWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f90437a;

    /* renamed from: b, reason: collision with root package name */
    public final int f90438b;

    /* renamed from: c, reason: collision with root package name */
    public final MediaMuxer f90439c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodec f90440d;

    /* renamed from: e, reason: collision with root package name */
    public final MediaCodec f90441e;

    /* renamed from: f, reason: collision with root package name */
    public int f90442f;

    /* renamed from: g, reason: collision with root package name */
    public int f90443g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f90444h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f90445i;

    public c0(String outputFile, int i16, int i17, b0 audioInfo, long j16) throws IOException {
        kotlin.jvm.internal.o.g(outputFile, "outputFile");
        kotlin.jvm.internal.o.g(audioInfo, "audioInfo");
        this.f90437a = i16;
        this.f90438b = i17;
        this.f90439c = new MediaMuxer(outputFile, 0);
        this.f90442f = -1;
        this.f90443g = -1;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i16, i17);
        kotlin.jvm.internal.o.f(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", audioInfo.f90431a, audioInfo.f90432b);
        kotlin.jvm.internal.o.f(mediaFormatCreateAudioFormat, "createAudioFormat(...)");
        mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
        mediaFormatCreateVideoFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, i16 * i17 * 6);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        kotlin.jvm.internal.o.f(mediaCodecCreateEncoderByType, "createEncoderByType(...)");
        this.f90440d = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        mediaCodecCreateEncoderByType.start();
        mediaFormatCreateAudioFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, EncoderWriter.OUTPUT_AUDIO_BIT_RATE);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        MediaCodec mediaCodecCreateEncoderByType2 = MediaCodec.createEncoderByType("audio/mp4a-latm");
        kotlin.jvm.internal.o.f(mediaCodecCreateEncoderByType2, "createEncoderByType(...)");
        this.f90441e = mediaCodecCreateEncoderByType2;
        mediaCodecCreateEncoderByType2.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        mediaCodecCreateEncoderByType2.start();
    }

    public final void a(byte[] input, long j16) throws MediaCodec.CryptoException {
        kotlin.jvm.internal.o.g(input, "input");
        MediaCodec mediaCodec = this.f90441e;
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
            if (inputBuffer != null) {
                inputBuffer.clear();
            }
            if (inputBuffer != null) {
                inputBuffer.put(input);
            }
            this.f90441e.queueInputBuffer(iDequeueInputBuffer, 0, input.length, j16, 0);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
        MediaMuxer mediaMuxer = this.f90439c;
        if (iDequeueOutputBuffer == -2) {
            Objects.toString(mediaCodec.getOutputFormat());
            this.f90443g = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
            this.f90445i = true;
            if (this.f90444h) {
                mediaMuxer.start();
            }
        }
        while (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
            if ((bufferInfo.flags & 2) != 0) {
                bufferInfo.size = 0;
            }
            if (bufferInfo.size != 0) {
                if (outputBuffer != null) {
                    outputBuffer.position(bufferInfo.offset);
                }
                if (outputBuffer != null) {
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                }
                int i16 = this.f90443g;
                kotlin.jvm.internal.o.d(outputBuffer);
                mediaMuxer.writeSampleData(i16, outputBuffer, bufferInfo);
            }
            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
        }
    }

    public final void b(byte[] input, long j16) throws MediaCodec.CryptoException {
        kotlin.jvm.internal.o.g(input, "input");
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        MediaCodec mediaCodec = this.f90440d;
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(10000L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer);
            if (inputBuffer == null) {
                return;
            }
            inputBuffer.put(input);
            this.f90440d.queueInputBuffer(iDequeueInputBuffer, 0, input.length, j16, 0);
        }
        int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
        MediaMuxer mediaMuxer = this.f90439c;
        if (iDequeueOutputBuffer == -2) {
            Objects.toString(mediaCodec.getOutputFormat());
            this.f90442f = mediaMuxer.addTrack(mediaCodec.getOutputFormat());
            this.f90444h = true;
            if (this.f90445i) {
                mediaMuxer.start();
            }
        }
        while (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
            if (outputBuffer == null) {
                return;
            }
            try {
                mediaMuxer.writeSampleData(this.f90442f, outputBuffer, bufferInfo);
            } catch (IllegalStateException e16) {
                e16.toString();
            }
            mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
        }
    }

    public final void c() {
        MediaMuxer mediaMuxer = this.f90439c;
        MediaCodec mediaCodec = this.f90441e;
        MediaCodec mediaCodec2 = this.f90440d;
        try {
            mediaCodec2.stop();
            mediaCodec2.release();
            mediaCodec.stop();
            mediaCodec.release();
            mediaMuxer.stop();
            mediaMuxer.release();
        } catch (IllegalStateException e16) {
            e16.toString();
        }
    }
}
