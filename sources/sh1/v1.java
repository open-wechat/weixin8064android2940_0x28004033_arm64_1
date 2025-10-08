package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.tc;

/* loaded from: classes7.dex */
public final class v1 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ih1.d f356413b;

    public v1(CreatePackageUI createPackageUI, ih1.d dVar) {
        this.f356412a = createPackageUI;
        this.f356413b = dVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "[onVolumeMounted] user click is " + z16, null);
        if (z16) {
            CreatePackageUI activity = this.f356412a;
            u1 u1Var = new u1(activity);
            kotlin.jvm.internal.o.g(activity, "activity");
            ih1.d deviceInfo = this.f356413b;
            kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
            Intent intent = new Intent(activity, (Class<?>) PermissionRequestUI.class);
            intent.putExtra("deviceInfo", deviceInfo.c());
            ((tc) activity.startActivityForResult(intent)).f196675a = new mh1.e(u1Var);
        }
    }
}
