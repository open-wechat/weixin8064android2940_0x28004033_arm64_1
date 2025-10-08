package kh1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import java.util.Collections;
import tt.a0;
import tt.x;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f289485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f289486e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f289487f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f289488g;

    public p(Context context, v1 v1Var, ih1.d dVar, boolean z16) {
        this.f289485d = context;
        this.f289486e = v1Var;
        this.f289487f = dVar;
        this.f289488g = z16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showBoundDeviceDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zYa = ((o1) ((x) n0.c(x.class))).ya();
        v1 v1Var = this.f289486e;
        Context context = this.f289485d;
        if (zYa) {
            m2.j("MicroMsg.RoamBackup.UsbDevicesDiscover", "click", null);
            ((o1) ((x) n0.c(x.class))).Fa(context, null, a0.f366864f);
            v1Var.o();
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showBoundDeviceDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        hh1.q qVar = hh1.q.f261632a;
        ih1.d dVar = this.f289487f;
        qVar.a(dVar.f270021a);
        Intent intent = new Intent(context, (Class<?>) SelectPackageUI.class);
        if (this.f289488g) {
            intent.putExtra("sub-intent", true);
            intent.putExtra("deviceInfo", dVar.c());
        } else {
            intent.putExtra("expandCard", true);
            intent.putExtra("deviceId", dVar.f270021a);
        }
        intent.setFlags(335544320);
        Context context2 = this.f289485d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showBoundDeviceDialog$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showBoundDeviceDialog$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        v1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showBoundDeviceDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
