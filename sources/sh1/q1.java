package sh1;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class q1 implements kh1.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356361a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f356362b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f356363c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356364d;

    public q1(com.tencent.mm.ui.widget.dialog.r3 r3Var, kotlin.jvm.internal.h0 h0Var, di5.a aVar, CreatePackageUI createPackageUI) {
        this.f356361a = r3Var;
        this.f356362b = h0Var;
        this.f356363c = aVar;
        this.f356364d = createPackageUI;
    }

    @Override // kh1.h
    public void a(String deviceId) throws InterruptedException {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        com.tencent.mm.ui.widget.dialog.r3 waitDialog = this.f356361a;
        waitDialog.dismiss();
        ih1.d dVarE = kh1.v.f289500a.e(deviceId);
        kotlin.jvm.internal.o.d(dVarE);
        kotlin.jvm.internal.h0 h0Var = this.f356362b;
        h0Var.f292782d = dVarE;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreatePackageUI", "Bind new device=" + h0Var.f292782d + " successful.", null);
        this.f356363c.invoke();
        ih1.d dVar = (ih1.d) h0Var.f292782d;
        kotlin.jvm.internal.o.f(waitDialog, "$waitDialog");
        CreatePackageUI.L6(this.f356364d, dVar, waitDialog);
    }

    @Override // kh1.h
    public void onFailed(int i16) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreatePackageUI", "Bind new device=" + this.f356362b.f292782d + " failed.", null);
        CreatePackageUI createPackageUI = this.f356364d;
        Button button = createPackageUI.f87404o;
        if (button == null) {
            kotlin.jvm.internal.o.o("createBtn");
            throw null;
        }
        button.setEnabled(true);
        this.f356361a.dismiss();
        this.f356363c.invoke();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "[onFailed] err=" + i16, null);
        if (i16 != -2) {
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(createPackageUI);
            b4Var.d(R.string.mxr);
            b4Var.c();
        }
    }
}
