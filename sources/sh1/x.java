package sh1;

import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class x implements yg1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356435a;

    public x(CheckPackageContentUI checkPackageContentUI) {
        this.f356435a = checkPackageContentUI;
    }

    @Override // yg1.p
    public final void a(yg1.o it) {
        kotlin.jvm.internal.o.g(it, "it");
        CheckPackageContentUI checkPackageContentUI = this.f356435a;
        com.tencent.mm.sdk.platformtools.m2.s(checkPackageContentUI.f87381f, "Permission reauthorize result = " + it + '.', null);
        if (it == yg1.o.f436617f) {
            com.tencent.mm.plugin.backup.roambackup.b bVar = com.tencent.mm.plugin.backup.roambackup.b.f87146a;
            com.tencent.wechat.aff.affroam.g gVar = checkPackageContentUI.f87390r;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            bVar.c(gVar.f202440d, com.tencent.mm.plugin.backup.roambackup.a.f87138d, null);
            Intent intent = new Intent(checkPackageContentUI, (Class<?>) SelectPackageUI.class);
            intent.putExtra("expandCard", true);
            intent.putExtra("packageId", checkPackageContentUI.f87382g);
            CheckPackageContentUI checkPackageContentUI2 = this.f356435a;
            Intent intent2 = checkPackageContentUI2.getIntent();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(checkPackageContentUI2, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$checkPermission$1$1", "onResult", "(Lcom/tencent/mm/plugin/backup/roambackup/helper/RoamPermissionHelper$IReauthorizeCallback$ErrorCode;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            checkPackageContentUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(checkPackageContentUI2, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$checkPermission$1$1", "onResult", "(Lcom/tencent/mm/plugin/backup/roambackup/helper/RoamPermissionHelper$IReauthorizeCallback$ErrorCode;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
