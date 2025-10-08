package com.tencent.liteav.extensions.codec;

import android.media.MediaFormat;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.extensions.codec.AacMediaCodecWrapper;
import com.tencent.thumbplayer.tmediacodec.util.TUtils;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class HardwareAacDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final AacMediaCodecWrapper f28010a = new AacMediaCodecWrapper(AacMediaCodecWrapper.a.f28008b);

    public ByteBuffer decode(ByteBuffer byteBuffer) {
        return this.f28010a.processFrame(byteBuffer);
    }

    public int getCacheSize() {
        return this.f28010a.f28002b;
    }

    public int getOutputChannelCount() {
        MediaFormat mediaFormat = this.f28010a.f28001a;
        if (mediaFormat == null) {
            return -1;
        }
        try {
            return mediaFormat.getInteger("channel-count");
        } catch (Exception e16) {
            Log.e("HardwareAacDecoder", "getOutputChannelCount failed. ".concat(String.valueOf(e16)), new Object[0]);
            return -1;
        }
    }

    public int getOutputSampleRate() {
        MediaFormat mediaFormat = this.f28010a.f28001a;
        if (mediaFormat == null) {
            return -1;
        }
        try {
            return mediaFormat.getInteger("sample-rate");
        } catch (Exception e16) {
            Log.e("HardwareAacDecoder", "getOutputSampleRate failed. ".concat(String.valueOf(e16)), new Object[0]);
            return -1;
        }
    }

    public boolean init(int i16, int i17, ByteBuffer byteBuffer) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i16, i17);
        mediaFormatCreateAudioFormat.setString("mime", "audio/mp4a-latm");
        mediaFormatCreateAudioFormat.setByteBuffer(TUtils.CSD_0, byteBuffer);
        return this.f28010a.a(mediaFormatCreateAudioFormat);
    }

    public void unInit() {
        this.f28010a.a();
    }
}
