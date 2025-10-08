package tp3;

import java.util.LinkedHashMap;
import oh5.f0;
import ph5.c1;
import ph5.n0;

/* loaded from: classes9.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p f366482d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar) {
        super(0);
        this.f366482d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar;
        p pVar = this.f366482d;
        ft4.f fVarD3 = pVar.D3();
        if (fVarD3 == null || (rVar = (r) fVarD3.getState()) == null) {
            return null;
        }
        for (t tVar : n0.Q0(((LinkedHashMap) rVar.f366486e).values())) {
            String str = tVar.f366488b;
            if (str == null) {
                str = "";
            }
            String str2 = tVar.f366489c;
            if ((!wk5.n0.K(str)) && (!wk5.n0.K(str2)) && !kotlin.jvm.internal.o.b(str, str2)) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("setting_switch_succeed", null, c1.k(new oh5.l("page_name_kv", pVar.I3()), new oh5.l("view_name_kv", tVar.f366487a), new oh5.l("switch_status_before", str), new oh5.l("switch_status_after", str2)), 33328);
            }
        }
        return f0.f319900a;
    }
}
