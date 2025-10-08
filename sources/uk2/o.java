package uk2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import dz0.pa;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import yc2.u3;

/* loaded from: classes3.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ h1 f373789d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(h1 h1Var) {
        super(2);
        this.f373789d = h1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        ((Boolean) obj).booleanValue();
        j11.w0 w0Var = (j11.w0) obj2;
        if (w0Var != null) {
            b2.f373613a.k(w0Var);
            h1 h1Var = this.f373789d;
            h1.c(h1Var, w0Var);
            pa paVar = (pa) bv4.n0.c(pa.class);
            com.tencent.mm.plugin.finder.live.plugin.i iVar = h1Var.f373700h;
            com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = iVar != null ? iVar.R0() : null;
            FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0VarR0 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarR0 : null;
            ((dz0.d2) paVar).yc(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null, 18054, k4.m0(k4.f304092a, h1Var.f373698f, 26, null, 0, 12, null));
            if (h1Var.f373697e.getLiveRole() == 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("if_show_tip", h1Var.W ? 1 : 0);
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Zb((yc2.p0) mVarC, u3.f434610h, w0Var.f275968l, null, null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
                h1Var.W = false;
            }
        }
        return oh5.f0.f319900a;
    }
}
