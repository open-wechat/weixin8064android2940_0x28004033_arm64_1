package sh1;

import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.device.NewPcDeviceUI;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRequestUI;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CreatePackageUI;
import com.tencent.mm.ui.tc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreatePackageUI f356307d;

    public m1(CreatePackageUI createPackageUI) {
        this.f356307d = createPackageUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CreatePackageUI createPackageUI = this.f356307d;
        if (createPackageUI.f87409t == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CreatePackageUI", "Notify user device is null", null);
            TextView textView = createPackageUI.f87398f;
            if (textView == null) {
                kotlin.jvm.internal.o.o("deviceNameTv");
                throw null;
            }
            textView.setTextColor(createPackageUI.getColor(R.color.a2y));
            TextView textView2 = createPackageUI.f87398f;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("deviceNameTv");
                throw null;
            }
            textView2.setText(R.string.f48654o53);
        } else {
            Button button = createPackageUI.f87404o;
            if (button == null) {
                kotlin.jvm.internal.o.o("createBtn");
                throw null;
            }
            button.setEnabled(false);
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(createPackageUI, createPackageUI.getString(R.string.mwv), false, 3, null);
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            ih1.d dVar = createPackageUI.f87409t;
            kotlin.jvm.internal.o.d(dVar);
            h0Var.f292782d = dVar;
            t1 t1Var = new t1(h0Var, createPackageUI);
            yg1.d dVar2 = yg1.d.f436588a;
            if (dVar2.b(dVar)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "The target device is a unbind online PC/MAC. device=" + h0Var.f292782d, null);
                if (dVar2.c((ih1.d) h0Var.f292782d)) {
                    ih1.d device = (ih1.d) h0Var.f292782d;
                    p1 p1Var = new p1(h0Var, t1Var, createPackageUI, r3VarG);
                    kotlin.jvm.internal.o.g(device, "device");
                    String string = UUID.randomUUID().toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).Ia(string, device.f270027g, 8000L, new yg1.c(p1Var, device));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "PC/MAC client version is not satisfied.", null);
                    t1Var.invoke();
                    Intent intent = new Intent(createPackageUI, (Class<?>) NewPcDeviceUI.class);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(createPackageUI, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI", "onCreateBtnClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    createPackageUI.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(createPackageUI, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI", "onCreateBtnClicked", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    Button button2 = createPackageUI.f87404o;
                    if (button2 == null) {
                        kotlin.jvm.internal.o.o("createBtn");
                        throw null;
                    }
                    button2.setEnabled(true);
                    r3VarG.dismiss();
                }
            } else if (kh1.v.f289500a.f((ih1.d) h0Var.f292782d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Start bind a new device=" + h0Var.f292782d + " before create package", null);
                ih1.d deviceInfo = (ih1.d) h0Var.f292782d;
                q1 q1Var = new q1(r3VarG, h0Var, t1Var, createPackageUI);
                kotlin.jvm.internal.o.g(deviceInfo, "deviceInfo");
                if (deviceInfo.f270022b != ih1.g.f270036h) {
                    com.tencent.mm.sdk.platformtools.m2.e("UDiskDeviceManager", "[addUDiskDevice] error device type, " + deviceInfo.f270022b, null);
                } else {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    Iterator it = lh1.b.f298093a.d().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (kotlin.jvm.internal.o.b(((ih1.d) next).f270026f, deviceInfo.f270026f)) {
                                break;
                            }
                        }
                    }
                    ih1.d dVar3 = (ih1.d) next;
                    if (dVar3 != null) {
                        String str2 = deviceInfo.f270025e;
                        String str3 = deviceInfo.f270027g;
                        deviceInfo.d(dVar3.f270025e);
                        String str4 = dVar3.f270027g;
                        kotlin.jvm.internal.o.g(str4, "<set-?>");
                        deviceInfo.f270027g = str4;
                        kh1.k kVar = new kh1.k(q1Var, deviceInfo, str2, str3, createPackageUI);
                        com.tencent.mm.sdk.platformtools.m2.j("DirectDiskDeviceDelegate", "[addUDiskDevice] device=" + deviceInfo, null);
                        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                        ((rd5.t0) rd5.t0.f344539d).p(new lh1.f(deviceInfo, kVar));
                    } else {
                        Intent intent2 = new Intent(createPackageUI, (Class<?>) PermissionRequestUI.class);
                        intent2.putExtra("deviceInfo", deviceInfo.c());
                        ((tc) createPackageUI.startActivityForResult(intent2)).f196675a = new mh1.e(q1Var);
                    }
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "Device is already bind, create package ", null);
                ((rd5.t0) rd5.t0.f344539d).g(new r1(t1Var, createPackageUI, h0Var, r3VarG));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CreatePackageUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
