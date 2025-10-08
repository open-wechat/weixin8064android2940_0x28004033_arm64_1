package pv1;

import android.app.ProgressDialog;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.exdevice.model.a2;
import com.tencent.mm.plugin.exdevice.model.h2;
import com.tencent.mm.plugin.exdevice.model.j2;
import com.tencent.mm.plugin.exdevice.model.x1;
import com.tencent.mm.plugin.exdevice.model.y1;
import com.tencent.mm.plugin.exdevice.model.z1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import rd5.t0;
import wq4.p44;
import wq4.q44;
import wq4.rg3;
import wq4.t23;

/* loaded from: classes7.dex */
public class x implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        com.tencent.mm.protobuf.f fVar;
        z1 z1Var;
        z1 z1Var2;
        LinkedList linkedList;
        z1 z1Var3;
        com.tencent.mm.protobuf.f fVar2;
        a2 a2Var = a2.INSTANCE;
        a2Var.getClass();
        m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "onSceneEnd errType = " + i16 + ", errCode = " + i17 + ",errMsg = " + str, null);
        if (n1Var == null) {
            m2.e("MicroMsg.exdevice.GetBoundDeviceLogic", "scene == null, do scene failed : %d, %d", Integer.valueOf(i17), Integer.valueOf(i16));
            ProgressDialog progressDialog = a2Var.f93301d;
            if (progressDialog == null || !progressDialog.isShowing()) {
                return;
            }
            a2Var.f93301d.dismiss();
            a2Var.f93301d = null;
            return;
        }
        m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "scene.getType() = %s", Integer.valueOf(n1Var.getType()));
        int i19 = 0;
        if (n1Var.getType() != 539) {
            if (n1Var.getType() == 6693) {
                a2Var.f93303f = false;
                if (i16 != 0 || i17 != 0) {
                    m2.e("MicroMsg.exdevice.GetBoundDeviceLogic", "scene.getType() = %s, %s, %s", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17));
                    return;
                }
                boolean z16 = x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "update get bound hard device time : %d", Long.valueOf(jCurrentTimeMillis));
                r4.H("exdevice_kv").putLong(rg0.j1.b().h() + "_iot", jCurrentTimeMillis);
                com.tencent.mm.modelbase.o oVar = ((j2) n1Var).f93398e;
                rg3 rg3Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (rg3) fVar;
                if (rg3Var == null) {
                    m2.e("MicroMsg.exdevice.GetBoundDeviceLogic", "nsResp == null, bind iot device", null);
                    return;
                }
                Iterator it = rg3Var.f409046e.iterator();
                while (it.hasNext()) {
                    p44 p44Var = ((q44) it.next()).f408002i;
                    if (p44Var != null && ((i18 = p44Var.f407069e) == 4011 || i18 == 13000 || i18 == 13001)) {
                        i19++;
                    }
                }
                m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "storage_device_count=%s, device_cnt=%d", Integer.valueOf(i19), Integer.valueOf(rg3Var.f409045d));
                m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "device_list_size:%d", Integer.valueOf(rg3Var.f409046e.size()));
                ((t0) t0.f344539d).h(new x1(a2Var, i19, rg3Var), "updateIotDevice");
                return;
            }
            return;
        }
        a2Var.f93302e = false;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.exdevice.GetBoundDeviceLogic", "scene.getType() = %s, %s, %s", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17));
            WeakReference weakReference = a2Var.f93304g;
            if (weakReference != null && (z1Var = (z1) weakReference.get()) != null) {
                z1Var.a(false);
            }
            ProgressDialog progressDialog2 = a2Var.f93301d;
            if (progressDialog2 == null || !progressDialog2.isShowing()) {
                return;
            }
            a2Var.f93301d.dismiss();
            a2Var.f93301d = null;
            return;
        }
        com.tencent.mm.modelbase.o oVar2 = ((h2) n1Var).f93372e;
        t23 t23Var = (oVar2 == null || (fVar2 = oVar2.f66621b.f66604a) == null) ? null : (t23) fVar2;
        if (t23Var == null || (linkedList = t23Var.f410414e) == null) {
            WeakReference weakReference2 = a2Var.f93304g;
            if (weakReference2 != null && (z1Var2 = (z1) weakReference2.get()) != null) {
                z1Var2.a(false);
            }
            ProgressDialog progressDialog3 = a2Var.f93301d;
            if (progressDialog3 == null || !progressDialog3.isShowing()) {
                return;
            }
            a2Var.f93301d.dismiss();
            return;
        }
        m2.j("MicroMsg.exdevice.GetBoundDeviceLogic", "hard device_cnt:%d", Integer.valueOf(linkedList.size()));
        rg0.j1.e().j(new y1(a2Var, t23Var));
        WeakReference weakReference3 = a2Var.f93304g;
        if (weakReference3 != null && (z1Var3 = (z1) weakReference3.get()) != null) {
            z1Var3.a(true);
        }
        ProgressDialog progressDialog4 = a2Var.f93301d;
        if (progressDialog4 == null || !progressDialog4.isShowing()) {
            return;
        }
        a2Var.f93301d.dismiss();
        a2Var.f93301d = null;
    }
}
