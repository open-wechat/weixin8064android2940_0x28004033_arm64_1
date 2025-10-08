package k84;

import com.tencent.mm.sdk.platformtools.m2;
import ji1.j0;
import ji1.o;

/* loaded from: classes9.dex */
public final class a extends o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f287693a;

    public a(f fVar) {
        this.f287693a = fVar;
    }

    @Override // ji1.l0
    public void a() {
        f fVar = this.f287693a;
        m2.j(fVar.f287700p, "permissionEvent.onDialogShow", null);
        fVar.getClass();
    }

    @Override // ji1.l0
    public void b() {
        f fVar = this.f287693a;
        m2.j(fVar.f287700p, "permissionEvent.onClickCancel", null);
        fVar.getClass();
    }

    @Override // ji1.k0
    public void c(j0 permissionCheckResult) {
        kotlin.jvm.internal.o.g(permissionCheckResult, "permissionCheckResult");
        f fVar = this.f287693a;
        m2.j(fVar.f287700p, "permissionEvent.onCheckResult: " + permissionCheckResult, null);
        fVar.getClass();
    }

    @Override // ji1.l0
    public void d() {
        f fVar = this.f287693a;
        m2.j(fVar.f287700p, "permissionEvent.onClickSetting", null);
        fVar.getClass();
    }
}
