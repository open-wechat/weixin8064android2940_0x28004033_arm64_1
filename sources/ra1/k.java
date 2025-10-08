package ra1;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.k2;

/* loaded from: classes6.dex */
public final class k implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f343753d;

    public k(n nVar) {
        this.f343753d = nVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "onDismiss", null);
        u0 u0Var = this.f343753d.f343776n;
        if (u0Var != null) {
            u0Var.a();
        }
        va1.f fVar = (va1.f) this.f343753d.f343773h;
        synchronized (fVar) {
            m2.j(fVar.f380542m, "updateSessionId", null);
            String strA = k2.a("OpenMaterial#" + fVar.f380531b.name());
            kotlin.jvm.internal.o.f(strA, "buildSessionId(...)");
            fVar.f380541l = strA;
            fVar.f380542m = "MicroMsg.AppBrand.AppBrandOpenMaterialReporter#" + fVar.f380541l;
        }
    }
}
