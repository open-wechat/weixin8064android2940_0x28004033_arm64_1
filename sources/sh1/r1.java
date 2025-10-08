package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;

/* loaded from: classes7.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f356371d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356372e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f356373f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f356374g;

    public r1(di5.a aVar, CreatePackageUI createPackageUI, kotlin.jvm.internal.h0 h0Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f356371d = aVar;
        this.f356372e = createPackageUI;
        this.f356373f = h0Var;
        this.f356374g = r3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        this.f356371d.invoke();
        ih1.d dVar = (ih1.d) this.f356373f.f292782d;
        com.tencent.mm.ui.widget.dialog.r3 waitDialog = this.f356374g;
        kotlin.jvm.internal.o.f(waitDialog, "$waitDialog");
        CreatePackageUI.L6(this.f356372e, dVar, waitDialog);
    }
}
