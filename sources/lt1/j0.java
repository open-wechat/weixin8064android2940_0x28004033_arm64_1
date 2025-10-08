package lt1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.modelvideo.MMVideoView;

/* loaded from: classes4.dex */
public final class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l0 f300350d;

    /* renamed from: e */
    public final /* synthetic */ String f300351e;

    /* renamed from: f */
    public final /* synthetic */ long f300352f;

    /* renamed from: g */
    public final /* synthetic */ long f300353g;

    /* renamed from: h */
    public final /* synthetic */ CdnLogic.VideoInfo f300354h;

    public j0(l0 l0Var, String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        this.f300350d = l0Var;
        this.f300351e = str;
        this.f300352f = j16;
        this.f300353g = j17;
        this.f300354h = videoInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aw0.f0 f0Var = this.f300350d.f300363f;
        kotlin.jvm.internal.o.d(f0Var);
        String str = this.f300351e;
        long j16 = this.f300352f;
        long j17 = this.f300353g;
        CdnLogic.VideoInfo videoInfo = this.f300354h;
        String str2 = videoInfo != null ? videoInfo.svrFlag : null;
        if (str2 == null) {
            str2 = "";
        }
        ((MMVideoView) f0Var).e0(str, j16, j17, str2);
    }
}
