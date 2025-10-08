package x94;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f421633d;

    /* renamed from: e */
    public final /* synthetic */ long f421634e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.sight.base.b f421635f;

    /* renamed from: g */
    public final /* synthetic */ CdnLogic.VideoInfo f421636g;

    /* renamed from: h */
    public final /* synthetic */ String f421637h;

    /* renamed from: i */
    public final /* synthetic */ i1 f421638i;

    public e1(i1 i1Var, long j16, long j17, com.tencent.mm.plugin.sight.base.b bVar, CdnLogic.VideoInfo videoInfo, String str) {
        this.f421638i = i1Var;
        this.f421633d = j16;
        this.f421634e = j17;
        this.f421635f = bVar;
        this.f421636g = videoInfo;
        this.f421637h = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar;
        i1 i1Var = this.f421638i;
        l1 l1Var = i1Var.f421696f;
        if (l1Var.f421712b == null || (bVar = l1Var.f421720j) == null) {
            return;
        }
        j94.d dVar = bVar.q4().f421618f;
        if (dVar != null && dVar.f278713n == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - dVar.f278700a;
            dVar.f278713n = jCurrentTimeMillis;
            long j16 = this.f421633d;
            dVar.f278714o = j16;
            long j17 = this.f421634e;
            dVar.f278715p = j16 + j17;
            dVar.f278721v = this.f421635f;
            m2.j("MicroMsg.TopStory.TopStoryVideoViewMgr", "onMoovReady %d %d %d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Long.valueOf(j17));
        }
        CdnLogic.VideoInfo videoInfo = this.f421636g;
        i1Var.f421696f.f421712b.e0(this.f421637h, this.f421633d, this.f421634e, videoInfo != null ? videoInfo.svrFlag : "");
    }
}
