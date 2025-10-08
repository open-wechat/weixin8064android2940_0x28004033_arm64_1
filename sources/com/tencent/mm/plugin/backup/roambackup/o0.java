package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f87244d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(long j16) {
        super(1);
        this.f87244d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context it = (Context) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("[For delete] Enter SelectPackageUI from force notify. pkgId=");
        long j16 = this.f87244d;
        sb6.append(j16);
        m2.j("MicroMsg.NewRoamBackupManager", sb6.toString(), null);
        SelectPackageUI selectPackageUIA = SelectPackageUI.f87446r.a();
        Intent intent = new Intent(a3.f181960a, (Class<?>) SelectPackageUI.class);
        intent.putExtra("expandCard", true);
        intent.putExtra("packageId", j16);
        if (selectPackageUIA == null || selectPackageUIA.isFinishing() || selectPackageUIA.isDestroyed()) {
            intent.setFlags(268435456);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/NewRoamBackupManager$tryForceNotifyForDelete$msgItem$1", "invoke", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/backup/roambackup/NewRoamBackupManager$tryForceNotifyForDelete$msgItem$1", "invoke", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            intent.setFlags(67108864);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(selectPackageUIA, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/NewRoamBackupManager$tryForceNotifyForDelete$msgItem$1", "invoke", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            selectPackageUIA.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(selectPackageUIA, "com/tencent/mm/plugin/backup/roambackup/NewRoamBackupManager$tryForceNotifyForDelete$msgItem$1", "invoke", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
