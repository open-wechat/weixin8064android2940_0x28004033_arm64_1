package tv2;

import com.tencent.mm.modelvideo.MMVideoView;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f367228d;

    /* renamed from: e */
    public final /* synthetic */ long f367229e;

    /* renamed from: f */
    public final /* synthetic */ long f367230f;

    /* renamed from: g */
    public final /* synthetic */ f f367231g;

    public c(f fVar, String str, long j16, long j17) {
        this.f367231g = fVar;
        this.f367228d = str;
        this.f367229e = j16;
        this.f367230f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMVideoView mMVideoView = this.f367231g.f367243d.f367244d;
        if (mMVideoView != null) {
            mMVideoView.onDataAvailable(this.f367228d, this.f367229e, this.f367230f);
        }
    }
}
