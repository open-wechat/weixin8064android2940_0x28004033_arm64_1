package x94;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ox6;

/* loaded from: classes14.dex */
public class v0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f421753d;

    public v0(z0 z0Var) {
        this.f421753d = z0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "onSceneEnd, errType: %s, errCode: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(i17), n1Var);
        if (!n1Var.equals(this.f421753d.f421773d)) {
            if (n1Var.equals(this.f421753d.f421774e)) {
                rg0.j1.d().s(1943, this.f421753d.f421775f);
                this.f421753d.f421774e = null;
                k94.h hVar = (k94.h) n1Var;
                if (i16 == 0 && i17 == 0) {
                    m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "onSceneEnd relevantVideoNetScene %s", ((ox6) hVar.f287859e.f66621b.f66604a).f406877f);
                    ((rd5.t0) rd5.t0.f344539d).h(new u0(this, hVar), "TopStory.DecodeRelevantResult");
                    return;
                } else {
                    m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "requestRelVideo failed!, errType:%s, errCode:%s", Integer.valueOf(i16), Integer.valueOf(i17));
                    oh4.a.a(2);
                    return;
                }
            }
            return;
        }
        rg0.j1.d().s(1943, this.f421753d.f421775f);
        z0 z0Var = this.f421753d;
        z0Var.f421773d = null;
        k94.k kVar = (k94.k) n1Var;
        if (i16 == 0 && i17 == 0) {
            y0 y0Var = new y0(z0Var, null);
            y0Var.f421764d = ((ox6) kVar.f287872e.f66621b.f66604a).f406877f;
            y0Var.f421765e = kVar.f287873f.f402231s == 0;
            ((rd5.t0) rd5.t0.f344539d).h(y0Var, "TopStory.DecodeRecommendResultTask");
            return;
        }
        m2.e("MicroMsg.TopStory.TopStoryVideoDataMgr", "fetch page failed!, response json: %s", ((ox6) kVar.f287872e.f66621b.f66604a).f406877f);
        oh4.a.a(2);
        this.f421753d.f421770a.C4(-1, str);
        this.f421753d.f421771b = false;
    }
}
