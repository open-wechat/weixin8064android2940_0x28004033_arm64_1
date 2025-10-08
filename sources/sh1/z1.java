package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ CreatePackageUI f356457d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f356458e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(CreatePackageUI createPackageUI, com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        super(1);
        this.f356457d = createPackageUI;
        this.f356458e = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ih1.d device = (ih1.d) obj;
        kotlin.jvm.internal.o.g(device, "device");
        yg1.d dVar = yg1.d.f436588a;
        boolean zB = dVar.b(device);
        CreatePackageUI createPackageUI = this.f356457d;
        if (!zB || dVar.c(device)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Selected device is " + device, null);
            WeakReference weakReference = CreatePackageUI.f87396v;
            createPackageUI.P6(device);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Selected an unbind online PC/MAC and version check failed. device=" + device, null);
            Intent intent = new Intent(createPackageUI, (Class<?>) NewPcDeviceUI.class);
            intent.putExtra("deviceInfo", device.c());
            CreatePackageUI createPackageUI2 = this.f356457d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(createPackageUI2, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$showDeviceSelectDialog$3", "invoke", "(Lcom/tencent/mm/plugin/backup/roambackup/storage/entity/UnifyDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            createPackageUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(createPackageUI2, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$showDeviceSelectDialog$3", "invoke", "(Lcom/tencent/mm/plugin/backup/roambackup/storage/entity/UnifyDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        this.f356458e.o();
        return oh5.f0.f319900a;
    }
}
