package com.tencent.maas.camerafun;

import com.tencent.maas.camstudio.frame.BufferVideoFrame;
import com.tencent.maas.camstudio.frame.Plane;
import java.nio.ByteBuffer;
import qf.e;

/* loaded from: classes13.dex */
public class MJVideoFrame implements BufferVideoFrame {

    /* renamed from: a, reason: collision with root package name */
    public final int f29337a;

    /* renamed from: b, reason: collision with root package name */
    public final int f29338b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29339c;

    /* renamed from: d, reason: collision with root package name */
    public final long f29340d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29341e = false;

    /* renamed from: f, reason: collision with root package name */
    public final e[] f29342f;

    public MJVideoFrame(int i16, int i17, int i18, int i19, ByteBuffer byteBuffer, int i26, long j16) {
        this.f29337a = i16;
        this.f29338b = i17;
        this.f29339c = i26;
        this.f29340d = j16;
        this.f29342f = new e[]{new e(i18, i19, byteBuffer)};
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int accessibility() {
        return 0;
    }

    public ByteBuffer getBuffer() {
        return this.f29342f[0].f336404c;
    }

    @Override // com.tencent.maas.camstudio.frame.BufferVideoFrame
    public int getFormat() {
        return 0;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getFrameCWAngle() {
        return this.f29339c;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getHeight() {
        return this.f29338b;
    }

    public boolean getIsMirrored() {
        return this.f29341e;
    }

    public int getPixelStride() {
        return this.f29342f[0].f336403b;
    }

    @Override // com.tencent.maas.camstudio.frame.BufferVideoFrame
    public Plane[] getPlanes() {
        return this.f29342f;
    }

    public int getRowStride() {
        return this.f29342f[0].f336402a;
    }

    @Override // com.tencent.maas.camstudio.frame.Frame
    public long getTimestamp() {
        return this.f29340d;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getWidth() {
        return this.f29337a;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public boolean isMirrored() {
        return this.f29341e;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public void release() {
    }
}
