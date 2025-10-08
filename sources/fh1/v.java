package fh1;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.roamlite.RoamLiteTaskDetailUI;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final v f229305d = new v();

    public v() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        com.tencent.wechat.aff.affroam.g pkg = (com.tencent.wechat.aff.affroam.g) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(pkg, "pkg");
        Context context = a3.f181960a;
        Intent intent = new Intent(context, (Class<?>) RoamLiteTaskDetailUI.class);
        intent.addFlags(268435456);
        intent.putExtra("packageId", pkg.f202440d);
        intent.putExtra("dummyAsRestore", !zBooleanValue);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLitePackageListUI$FillRootView$1$2$2", "invoke", "(Lcom/tencent/wechat/aff/affroam/AffRoamBackupPackage;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/backup/roambackup/roamlite/RoamLitePackageListUI$FillRootView$1$2$2", "invoke", "(Lcom/tencent/wechat/aff/affroam/AffRoamBackupPackage;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
