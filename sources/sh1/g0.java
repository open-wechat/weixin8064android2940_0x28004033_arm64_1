package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;

/* loaded from: classes7.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356230d;

    public g0(CheckPackageContentUI checkPackageContentUI) {
        this.f356230d = checkPackageContentUI;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        boolean zB;
        ih1.c cVar = ih1.d.f270020i;
        CheckPackageContentUI checkPackageContentUI = this.f356230d;
        com.tencent.wechat.aff.affroam.g gVar = checkPackageContentUI.f87390r;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        com.tencent.wechat.aff.affroam.u uVar = gVar.f202443g;
        kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        boolean z16 = true;
        if (dVarA.f270022b != ih1.g.f270036h) {
            zB = true;
        } else {
            ih1.d dVarE = kh1.v.f289500a.e(dVarA.f270021a);
            zB = ((dVarE == null || lh1.b.f298093a.h(dVarE)) ? lh1.g.f298105a : mh1.g.f304946a).b(checkPackageContentUI, dVarA);
        }
        if (!zB) {
            com.tencent.mm.sdk.platformtools.m2.j(checkPackageContentUI.f87381f, "Check permission failed.", null);
            ue.e.e(new y(checkPackageContentUI, dVarA));
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
            com.tencent.wechat.aff.affroam.g gVar2 = checkPackageContentUI.f87390r;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            String str = gVar2.f202443g.f202604e;
            kotlin.jvm.internal.o.f(str, "getDeviceId(...)");
            boolean zM = q0Var.m(str);
            String str2 = checkPackageContentUI.f87381f;
            StringBuilder sb6 = new StringBuilder("Connectivity of Device=");
            com.tencent.wechat.aff.affroam.g gVar3 = checkPackageContentUI.f87390r;
            if (gVar3 == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            sb6.append(gVar3.f202443g.f202604e);
            sb6.append(" is ");
            sb6.append(zM);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            if (checkPackageContentUI.isFinishing() || checkPackageContentUI.isDestroyed()) {
                return;
            }
            if (!zM) {
                ue.e.e(new f0(checkPackageContentUI));
            } else {
                checkPackageContentUI.getClass();
                q0Var.l(checkPackageContentUI.f87382g, new k0(System.currentTimeMillis(), checkPackageContentUI));
            }
        }
    }
}
