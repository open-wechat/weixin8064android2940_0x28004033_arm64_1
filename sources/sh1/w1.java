package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class w1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356426a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ih1.d f356427b;

    public w1(CreatePackageUI createPackageUI, ih1.d dVar) {
        this.f356426a = createPackageUI;
        this.f356427b = dVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "[onVolumeMounted] user click is " + z16, null);
        if (z16) {
            WeakReference weakReference = CreatePackageUI.f87396v;
            this.f356426a.P6(this.f356427b);
        }
    }
}
