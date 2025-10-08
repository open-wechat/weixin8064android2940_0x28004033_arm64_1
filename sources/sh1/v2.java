package sh1;

import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class v2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageManagerUI f356414d;

    public v2(PackageManagerUI packageManagerUI) {
        this.f356414d = packageManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.P, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 6L;
        roamBackupRecoverReport28098Struct.k();
        ih1.c cVar = ih1.d.f270020i;
        com.tencent.wechat.aff.affroam.g gVar = this.f356414d.f87421f;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        com.tencent.wechat.aff.affroam.u uVar = gVar.f202443g;
        kotlin.jvm.internal.o.f(uVar, "getTargetDevice(...)");
        ih1.d dVarA = cVar.a(uVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PackageManagerUI", "openLocation, device=" + dVarA, null);
        JSONObject jSONObject = new JSONObject();
        if (dVarA.f270022b == ih1.g.f270036h) {
            ArrayList arrayList2 = (ArrayList) kh1.v.f289500a.b();
            if (arrayList2.isEmpty()) {
                z16 = false;
                String str = dVarA.f270023c;
                String str2 = dVarA.f270024d;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("deviceId", dVarA.f270021a);
                jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                jSONObject2.put("remark", str2);
                jSONObject2.put(ConstantsKinda.INTENT_LITEAPP_PATH, dVarA.f270025e);
                jSONObject2.put("connection", z16);
                jSONObject.put("portableDevice", jSONObject2);
            } else {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(((ih1.d) it.next()).f270026f, dVarA.f270026f)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
                String str3 = dVarA.f270023c;
                String str22 = dVarA.f270024d;
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("deviceId", dVarA.f270021a);
                jSONObject22.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str3);
                jSONObject22.put("remark", str22);
                jSONObject22.put(ConstantsKinda.INTENT_LITEAPP_PATH, dVarA.f270025e);
                jSONObject22.put("connection", z16);
                jSONObject.put("portableDevice", jSONObject22);
            }
        } else {
            jSONObject.put("deviceId", dVarA.f270021a);
        }
        eh1.g.f221323a.b(jSONObject);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
