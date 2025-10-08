package tv2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelvideo.MMVideoView;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f367218d;

    /* renamed from: e */
    public final /* synthetic */ long f367219e;

    /* renamed from: f */
    public final /* synthetic */ long f367220f;

    /* renamed from: g */
    public final /* synthetic */ CdnLogic.VideoInfo f367221g;

    /* renamed from: h */
    public final /* synthetic */ f f367222h;

    public b(f fVar, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        this.f367222h = fVar;
        this.f367218d = str;
        this.f367219e = j16;
        this.f367220f = j17;
        this.f367221g = videoInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMVideoView mMVideoView = this.f367222h.f367243d.f367244d;
        if (mMVideoView != null) {
            mMVideoView.e0(this.f367218d, this.f367219e, this.f367220f, this.f367221g.svrFlag);
        }
    }
}
