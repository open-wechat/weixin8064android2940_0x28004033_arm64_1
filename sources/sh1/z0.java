package sh1;

import android.content.Intent;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356453e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f356454f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f356455g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f356456h;

    public z0(com.tencent.mm.ui.widget.dialog.r3 r3Var, CreatePackageUI createPackageUI, ih1.d dVar, int i16, long j16) {
        this.f356452d = r3Var;
        this.f356453e = createPackageUI;
        this.f356454f = dVar;
        this.f356455g = i16;
        this.f356456h = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f356452d.dismiss();
        CreatePackageUI createPackageUI = this.f356453e;
        Button button = createPackageUI.f87404o;
        if (button == null) {
            kotlin.jvm.internal.o.o("createBtn");
            throw null;
        }
        button.setEnabled(true);
        StringBuilder sb6 = new StringBuilder("createBackupPackage done, device.deviceId = ");
        ih1.d dVar = this.f356454f;
        sb6.append(dVar.f270021a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", sb6.toString(), null);
        if (this.f356455g == 0) {
            Intent intent = new Intent();
            intent.putExtra("deviceId", dVar.f270021a);
            intent.putExtra("packageId", this.f356456h);
            createPackageUI.setResult(-1, intent);
            createPackageUI.finish();
            return;
        }
        int size = com.tencent.mm.plugin.backup.roambackup.q0.f87256a.h(false).size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Create package failed, count of packages is " + size, null);
        if (size >= 20) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(createPackageUI);
            b4Var.d(R.string.mx5);
            b4Var.c();
        }
    }
}
