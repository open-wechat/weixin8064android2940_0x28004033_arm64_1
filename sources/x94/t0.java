package x94;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a95;

/* loaded from: classes4.dex */
public class t0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k94.e f421748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f421749e;

    public t0(z0 z0Var, k94.e eVar) {
        this.f421749e = z0Var;
        this.f421748d = eVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if ((n1Var instanceof k94.e) && n1Var.equals(this.f421748d)) {
            s1 s1VarD = rg0.j1.d();
            this.f421748d.getClass();
            s1VarD.s(2579, this);
            if (i16 != 0 || i17 != 0) {
                m2.e("MicroMsg.TopStory.TopStoryVideoDataMgr", "fetch videourl failed!, errType %s, errCode %s", Integer.valueOf(i16), Integer.valueOf(i17));
                return;
            }
            a95 a95Var = (a95) ((k94.e) n1Var).f287851e.f66621b.f66604a;
            ((rd5.t0) rd5.t0.f344539d).g(new s0(this, a95Var));
        }
    }
}
