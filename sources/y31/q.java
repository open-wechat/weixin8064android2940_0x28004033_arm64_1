package y31;

import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.plugin.appbrand.page.p5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lb1.j2;
import lb1.l2;
import wd1.g2;
import wq4.oj6;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class q implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ p5 f429016a;

    /* renamed from: b */
    public final /* synthetic */ j0 f429017b;

    /* renamed from: c */
    public final /* synthetic */ wd1.g1 f429018c;

    public q(p5 p5Var, j0 j0Var, wd1.g1 g1Var) {
        this.f429016a = p5Var;
        this.f429017b = j0Var;
        this.f429018c = g1Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        a41.d dVarQ7;
        oj6 oj6Var;
        String str;
        vi5 vi5Var;
        String str2;
        vi5 vi5Var2;
        String str3;
        h65.b bVar = (h65.b) obj;
        p5 component = this.f429016a;
        kotlin.jvm.internal.o.g(component, "component");
        a41.c cVar = (a41.c) component.B(a41.c.class);
        if (cVar == null || (dVarQ7 = cVar.Q7(component)) == null) {
            dVarQ7 = a41.b.f945a.Q7(component);
        }
        a41.d dVar = dVarQ7;
        l2 l2Var = l2.f297218a;
        String appId = component.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        j2 j2VarA = l2Var.a(appId);
        p pVar = new p(component);
        j0 j0Var = this.f429017b;
        j0Var.getClass();
        Collection collection = bVar != null ? (List) bVar.a(0) : null;
        i iVar = bVar != null ? (i) bVar.a(1) : null;
        e65.b bVarC = e65.u.c();
        g2 dialogContainer = component.getDialogContainer();
        if (dialogContainer != null) {
            dialogContainer.c(this.f429018c);
        }
        String str4 = ((h21.o0) component.b(h21.o0.class)).f258266d;
        if (str4 == null) {
            str4 = "";
        }
        dVar.setAppBrandName(str4);
        String str5 = ((h21.o0) component.b(h21.o0.class)).f258268f;
        dVar.setIconUrl(str5 != null ? str5 : "");
        if (iVar != null && (vi5Var2 = iVar.f428982a) != null && (str3 = vi5Var2.f412562i) != null) {
            dVar.setDialogSubDesc(str3);
        }
        if (iVar != null && (vi5Var = iVar.f428982a) != null && (str2 = vi5Var.f412558e) != null) {
            dVar.setDialogRequestDesc(str2);
        }
        if (iVar != null && (str = iVar.f428984c) != null) {
            dVar.setDialogApplyWording(str);
        }
        dVar.setOnDeny(new x(j2VarA, bVarC));
        dVar.setOnCancel(new y(j2VarA, bVarC));
        dVar.setOnAccept(new z(pVar));
        dVar.setOnAddPhoneNumber(new c0(j2VarA, component, dVar));
        dVar.setOnManagePhoneNumber(new f0(j2VarA, component, dVar));
        dVar.setOnPhoneItemSelect(new h0(j2VarA, dVar, component, iVar, bVarC));
        if (j0Var.C(component, iVar)) {
            dVar.j(true);
            dVar.setOnExplain(new w(j2VarA, dVar, component, iVar));
        } else {
            dVar.j(false);
        }
        ArrayList arrayList = collection instanceof ArrayList ? (ArrayList) collection : null;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        dVar.setPhoneItems(arrayList);
        if (iVar != null && (oj6Var = iVar.f428985d) != null && oj6Var.f406603d) {
            String wording = oj6Var.f406604e;
            kotlin.jvm.internal.o.f(wording, "wording");
            if (!wk5.n0.K(wording)) {
                String wording2 = oj6Var.f406604e;
                kotlin.jvm.internal.o.f(wording2, "wording");
                dVar.setUserAgreementCheckBoxWording(wording2);
                dVar.setIExternalToolsHelper((q1) component.B(q1.class));
            }
        }
        dVar.l(component);
        return new com.tencent.mm.plugin.appbrand.jsapi.i0("ok", new Object[0]);
    }
}
