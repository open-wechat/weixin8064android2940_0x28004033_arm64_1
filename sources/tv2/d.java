package tv2;

import com.tencent.mm.modelvideo.MMVideoView;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f367234d;

    /* renamed from: e */
    public final /* synthetic */ long f367235e;

    /* renamed from: f */
    public final /* synthetic */ long f367236f;

    /* renamed from: g */
    public final /* synthetic */ f f367237g;

    public d(f fVar, String str, long j16, long j17) {
        this.f367237g = fVar;
        this.f367234d = str;
        this.f367235e = j16;
        this.f367236f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMVideoView mMVideoView = this.f367237g.f367243d.f367244d;
        if (mMVideoView != null) {
            mMVideoView.f(this.f367234d, this.f367235e, this.f367236f);
        }
    }
}
