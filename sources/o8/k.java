package o8;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* loaded from: classes13.dex */
public final class k implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f317281a;

    /* renamed from: b, reason: collision with root package name */
    public MediaCodecInfo[] f317282b;

    public k(boolean z16) {
        this.f317281a = z16 ? 1 : 0;
    }

    @Override // o8.i
    public MediaCodecInfo a(int i16) {
        if (this.f317282b == null) {
            this.f317282b = new MediaCodecList(this.f317281a).getCodecInfos();
        }
        return this.f317282b[i16];
    }

    @Override // o8.i
    public boolean b(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    @Override // o8.i
    public int c() {
        if (this.f317282b == null) {
            this.f317282b = new MediaCodecList(this.f317281a).getCodecInfos();
        }
        return this.f317282b.length;
    }

    @Override // o8.i
    public boolean d() {
        return true;
    }
}
