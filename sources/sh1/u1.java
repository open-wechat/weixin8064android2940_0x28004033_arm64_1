package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class u1 implements kh1.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356399a;

    public u1(CreatePackageUI createPackageUI) {
        this.f356399a = createPackageUI;
    }

    @Override // kh1.h
    public void a(String deviceId) {
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "save new device successfully, deviceId=".concat(deviceId), null);
        ih1.d dVarE = kh1.v.f289500a.e(deviceId);
        kotlin.jvm.internal.o.d(dVarE);
        WeakReference weakReference = CreatePackageUI.f87396v;
        this.f356399a.P6(dVarE);
    }

    @Override // kh1.h
    public void onFailed(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Fail to save new device", null);
    }
}
