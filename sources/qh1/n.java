package qh1;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.backup.roambackup.o1;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import org.json.JSONException;
import tt.x;
import wk5.i0;

/* loaded from: classes7.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewPcDeviceUI f336999d;

    /* renamed from: e */
    public final /* synthetic */ ih1.d f337000e;

    public n(NewPcDeviceUI newPcDeviceUI, ih1.d dVar) {
        this.f336999d = newPcDeviceUI;
        this.f337000e = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$updateView$delay$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = NewPcDeviceUI.f87349u;
        NewPcDeviceUI newPcDeviceUI = this.f336999d;
        newPcDeviceUI.getClass();
        ih1.d device = this.f337000e;
        kotlin.jvm.internal.o.g(device, "device");
        if (i0.x(device.f270021a, "#OnlineDeviceId@", false, 2, null)) {
            m2.j(newPcDeviceUI.f87350e, "device=" + device + " is already bound", null);
            Intent intent = new Intent(newPcDeviceUI.getContext(), (Class<?>) CreatePackageUI.class);
            intent.putExtra("deviceInfo", device.c());
            newPcDeviceUI.finish();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(newPcDeviceUI, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI", "tryBindDevice", "(Lcom/tencent/mm/plugin/backup/roambackup/storage/entity/UnifyDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            newPcDeviceUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(newPcDeviceUI, "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI", "tryBindDevice", "(Lcom/tencent/mm/plugin/backup/roambackup/storage/entity/UnifyDeviceInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            newPcDeviceUI.f87352g = true;
            newPcDeviceUI.L6(device);
            j jVar = new j(newPcDeviceUI, device);
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            ((o1) ((x) n0.c(x.class))).Ia(string, device.f270027g, 8000L, new yg1.c(jVar, device));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/device/NewPcDeviceUI$updateView$delay$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
