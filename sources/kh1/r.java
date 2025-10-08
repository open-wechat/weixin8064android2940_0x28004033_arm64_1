package kh1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import java.util.Collections;
import tt.a0;
import tt.x;

/* loaded from: classes7.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f289490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f289491e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f289492f;

    public r(Context context, v1 v1Var, ih1.d dVar) {
        this.f289490d = context;
        this.f289491e = v1Var;
        this.f289492f = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showNewDeviceDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zYa = ((o1) ((x) n0.c(x.class))).ya();
        v1 v1Var = this.f289491e;
        Context context = this.f289490d;
        if (zYa) {
            ((o1) ((x) n0.c(x.class))).Fa(context, null, a0.f366864f);
            v1Var.o();
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showNewDeviceDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) SelectPackageUI.class);
        intent.putExtra("sub-intent", true);
        intent.putExtra("deviceInfo", this.f289492f.c());
        intent.setFlags(335544320);
        Context context2 = this.f289490d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showNewDeviceDialog$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showNewDeviceDialog$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        v1Var.o();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/udisk/UsbDevicesDiscover$showNewDeviceDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
