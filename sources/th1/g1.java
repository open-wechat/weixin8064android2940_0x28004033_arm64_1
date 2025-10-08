package th1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.j7;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes7.dex */
public final class g1 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public String f364463d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f364464e = "";

    /* renamed from: f, reason: collision with root package name */
    public q2 f364465f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o1 f364466g;

    public g1(o1 o1Var) {
        this.f364466g = o1Var;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        o1 o1Var = this.f364466g;
        this.f364465f = d05.e.launch$default(o1Var, null, null, new f1(this, o1Var, null), 3, null);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String searchText) {
        kotlin.jvm.internal.o.g(searchText, "searchText");
        this.f364464e = searchText;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        m2.j("RoamSearchContactUIC", "onQuitSearch", null);
        q2 q2Var = this.f364465f;
        if (q2Var == null) {
            kotlin.jvm.internal.o.o("searchJob");
            throw null;
        }
        o2.a(q2Var, null, 1, null);
        o1 o1Var = this.f364466g;
        h1 h1Var = o1Var.f364513d;
        if (h1Var != null) {
            h1Var.r();
        }
        this.f364463d = "";
        this.f364464e = "";
        o1.I3(o1Var);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
