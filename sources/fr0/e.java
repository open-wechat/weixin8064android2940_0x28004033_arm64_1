package fr0;

import com.tencent.maas.camstudio.frame.TextureVideoFrame;

/* loaded from: classes6.dex */
public final class e implements TextureVideoFrame {

    /* renamed from: a, reason: collision with root package name */
    public long f232905a = Long.MIN_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public final int f232906b;

    /* renamed from: c, reason: collision with root package name */
    public final int f232907c;

    /* renamed from: d, reason: collision with root package name */
    public final int f232908d;

    public e(int i16, int i17, int i18) {
        this.f232906b = i16;
        this.f232907c = i17;
        this.f232908d = i18;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int accessibility() {
        return 0;
    }

    @Override // com.tencent.maas.camstudio.frame.TextureVideoFrame
    public long getFenceSyncObj() {
        return 0L;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getFrameCWAngle() {
        return 0;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getHeight() {
        return this.f232908d;
    }

    @Override // com.tencent.maas.camstudio.frame.TextureVideoFrame
    public int getTextureName() {
        return this.f232906b;
    }

    @Override // com.tencent.maas.camstudio.frame.Frame
    public long getTimestamp() {
        return this.f232905a;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public int getWidth() {
        return this.f232907c;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public boolean isMirrored() {
        return false;
    }

    @Override // com.tencent.maas.camstudio.frame.VideoFrame
    public void release() {
    }

    @Override // com.tencent.maas.camstudio.frame.TextureVideoFrame
    public void release(long j16) {
    }
}
