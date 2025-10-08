package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f356314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356315f;

    public n1(CreatePackageUI createPackageUI, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f356313d = createPackageUI;
        this.f356314e = h0Var;
        this.f356315f = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        ih1.d dVar = (ih1.d) this.f356314e.f292782d;
        com.tencent.mm.ui.widget.dialog.r3 waitDialog = this.f356315f;
        kotlin.jvm.internal.o.f(waitDialog, "$waitDialog");
        CreatePackageUI.L6(this.f356313d, dVar, waitDialog);
    }
}
