package com.tencent.mm.plugin.vlog.parallel;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.decoder.AssetWriterVideoEncoder;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes13.dex */
public final class d extends TAVKitMuxer$SightVideoJNIMediaMuxer {

    /* renamed from: a, reason: collision with root package name */
    public final String f165754a;

    /* renamed from: b, reason: collision with root package name */
    public final String f165755b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f165756c;

    /* renamed from: d, reason: collision with root package name */
    public b f165757d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String path, int i16) {
        super(path, i16);
        o.g(path, "path");
        this.f165754a = path;
        this.f165755b = "MicroMsg.ParallelSoftWriter[" + hashCode() + ']';
    }

    @Override // com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer, com.tencent.tav.decoder.muxer.IMediaMuxer
    public int addTrack(MediaFormat mediaFormat) {
        o.g(mediaFormat, "mediaFormat");
        boolean z16 = false;
        if (mediaFormat.containsKey("mime")) {
            String string = mediaFormat.getString("mime");
            o.d(string);
            if (n0.y(string, "video", false)) {
                z16 = true;
            }
        }
        if (z16) {
            return super.addTrack(mediaFormat);
        }
        setAudioFormat(mediaFormat);
        this.f165757d = b.f165731l.a(mediaFormat, String.valueOf(hashCode()));
        return getAudioId();
    }

    @Override // com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer, com.tencent.tav.decoder.muxer.IMediaMuxer
    /* renamed from: audioTrackIndex */
    public int getAudioId() {
        b bVar = this.f165757d;
        if (bVar != null) {
            return bVar.f165733b;
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer, com.tencent.tav.decoder.muxer.IMediaMuxer
    public void clearResource() {
        m2.j(this.f165755b, "clearResource", null);
        super.clearResource();
        super.release();
    }

    @Override // com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer, com.tencent.tav.decoder.muxer.IMediaMuxer
    public void release() {
        m2.j(this.f165755b, "release", null);
    }

    @Override // com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer, com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean stop(boolean z16) throws IOException {
        if (this.f165756c) {
            return true;
        }
        this.f165756c = true;
        AssetWriterVideoEncoder encoder = getEncoder();
        if (encoder != null) {
            encoder.stop();
        }
        b bVar = this.f165757d;
        if (bVar != null) {
            try {
                WritableByteChannel writableByteChannel = bVar.f165741j;
                if (writableByteChannel != null) {
                    writableByteChannel.close();
                }
            } catch (Exception unused) {
            }
        }
        if (getDuration() > 0) {
            setStarted(false);
            return true;
        }
        m2.e(this.f165755b, "error duration is 0", null);
        setStarted(false);
        return false;
    }

    @Override // com.tencent.mm.plugin.vlog.model.TAVKitMuxer$SightVideoJNIMediaMuxer, com.tencent.tav.decoder.muxer.IMediaMuxer
    public void writeSampleData(int i16, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) throws IOException {
        o.g(byteBuffer, "byteBuffer");
        o.g(bufferInfo, "bufferInfo");
        if (i16 != getAudioId()) {
            super.writeSampleData(i16, byteBuffer, bufferInfo);
            return;
        }
        b bVar = this.f165757d;
        if (bVar != null) {
            bVar.a(byteBuffer, bufferInfo);
        }
    }
}
