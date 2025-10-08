package h84;

import com.tencent.mm.sdk.platformtools.m2;
import ji1.j0;
import ji1.o;

/* loaded from: classes9.dex */
public final class b extends o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f259894a;

    public b(g gVar) {
        this.f259894a = gVar;
    }

    @Override // ji1.l0
    public void a() {
        g gVar = this.f259894a;
        m2.j(gVar.f259899n, "permissionEvent.onDialogShow", null);
        gVar.r2();
    }

    @Override // ji1.l0
    public void b() {
        g gVar = this.f259894a;
        m2.j(gVar.f259899n, "permissionEvent.onClickCancel", null);
        gVar.p2();
    }

    @Override // ji1.k0
    public void c(j0 permissionCheckResult) {
        kotlin.jvm.internal.o.g(permissionCheckResult, "permissionCheckResult");
        g gVar = this.f259894a;
        m2.j(gVar.f259899n, "permissionEvent.onCheckResult: " + permissionCheckResult, null);
        gVar.n2(permissionCheckResult);
    }

    @Override // ji1.l0
    public void d() {
        g gVar = this.f259894a;
        m2.j(gVar.f259899n, "permissionEvent.onClickSetting", null);
        gVar.q2();
    }
}
