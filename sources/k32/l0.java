package k32;

import com.tencent.mm.sdk.platformtools.m2;
import hu0.i1;
import hu0.j1;
import pp2.xa;
import wq4.ta2;

/* loaded from: classes7.dex */
public final class l0 implements hu0.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f286027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xa f286028b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f286029c;

    public l0(String str, xa xaVar, String str2) {
        this.f286027a = str;
        this.f286028b = xaVar;
        this.f286029c = str2;
    }

    @Override // hu0.m0
    public void a(j1 event) {
        kotlin.jvm.internal.o.g(event, "event");
        xa xaVar = this.f286028b;
        String str = this.f286029c;
        q0 q0Var = q0.f286042e;
        q0Var.getClass();
        String str2 = q0.f286043f;
        StringBuilder sb6 = new StringBuilder("upload head img action cdn ");
        i1 i1Var = event.f264993a;
        sb6.append(i1Var);
        sb6.append(" ret ");
        sb6.append(event.f264995c);
        m2.j(str2, sb6.toString(), null);
        if (i1Var == i1.f264969h) {
            dm.g gVar = event.f264998f;
            String str3 = gVar != null ? gVar.field_fileUrl : null;
            boolean z16 = str3 == null || str3.length() == 0;
            String str4 = this.f286027a;
            if (z16 || str4 == null) {
                q0Var.getClass();
                p0 p0Var = new p0(xaVar);
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ap.m0.g((ap.i) mVarC, str, 2, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? 0 : 0, (28 & 16) != 0 ? null : null, (28 & 32) != 0 ? null : new n0(str4, p0Var, xaVar), (28 & 64) != 0 ? null : new o0(p0Var));
                return;
            }
            ta2 ta2Var = new ta2();
            dm.g gVar2 = event.f264998f;
            kotlin.jvm.internal.o.d(gVar2);
            ta2Var.set(3, gVar2.field_fileUrl);
            ah0.v.V(k0.f286024d);
            u0.b(q0Var, str4, ta2Var, xaVar, false, false, 24, null);
        }
    }
}
