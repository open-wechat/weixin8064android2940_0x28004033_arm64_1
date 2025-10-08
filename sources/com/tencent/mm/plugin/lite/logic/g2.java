package com.tencent.mm.plugin.lite.logic;

import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mars.Mars;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.udr.api.CheckParameterModel;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;

/* loaded from: classes12.dex */
final class g2 implements com.tencent.mm.ipcinvoker.j {
    private g2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        String str;
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("appId");
        long j16 = bundle.getLong("timeout");
        int i16 = bundle.getInt("from");
        boolean z16 = bundle.getBoolean("syncCheckUpdate");
        z0.r().p();
        if (j16 <= 0) {
            j16 = 20000;
        }
        long j17 = j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "checkLiteApp appId:%s", string);
        WxaLiteAppInfo wxaLiteAppInfoX = z0.r().x(string, null);
        if (!z0.r().F(wxaLiteAppInfoX)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "no need download, local pkg is debug", null);
            rVar.a(new IPCBoolean(true));
            return;
        }
        if (!z0.r().m(string, wxaLiteAppInfoX, z16, i16, j17, null, new d2(this, rVar))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "appId: %s, not need to checkUpdate.", null);
            return;
        }
        c2 c2Var = (c2) ((ConcurrentHashMap) z0.r().f135458e).get(string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "begin to check appId: %s", string);
        boolean zL = qy1.d.g().l("clicfg_liteapp_update_use_ilink", false, true, true);
        if (zL) {
            if (!((CopyOnWriteArraySet) z0.r().f135459f).contains(string)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteApp.LiteAppLogic", "udr register appId: %s", string);
                ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).Ba(string, LiteAppUDRCheckService.class.getName());
                ((CopyOnWriteArraySet) z0.r().f135459f).add(string);
            }
            CheckParameterModel checkParameterModel = new CheckParameterModel(string, null, 0, LiteAppUDRCheckService.configCheckParameters());
            ArrayList arrayList = new ArrayList();
            arrayList.add(string);
            z0.r().K(arrayList, Mars.CerName_Ilink, false);
            ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).da(checkParameterModel, null);
            return;
        }
        String str2 = "";
        if (Arrays.asList(qy1.d.g().j("clicfg_liteapp_use_raven_list", "", true, true).split(",")).contains(string) || zL) {
            ArrayList arrayList2 = new ArrayList();
            if (wxaLiteAppInfoX != null) {
                arrayList2.add(new y20.m(FlattProperty.PROC_MM, wxaLiteAppInfoX.iLinkVersion));
            }
            y20.n nVar = new y20.n(string, null, arrayList2);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(string);
            z0.r().K(arrayList3, Mars.CerName_Ilink, false);
            ((my2.v) ((y20.r) bv4.n0.c(y20.r.class))).ga(nVar, new e2(this, c2Var, wxaLiteAppInfoX, string));
            return;
        }
        if (wxaLiteAppInfoX != null && (str = wxaLiteAppInfoX.patchId) != null && !str.isEmpty()) {
            str2 = wxaLiteAppInfoX.patchId;
        }
        hj1.r rVar2 = new hj1.r();
        rVar2.f262110a = string;
        rVar2.f262111b = string;
        rVar2.f262112c = str2;
        if (wxaLiteAppInfoX == null || z16) {
            rVar2.f262113d = 1;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(string);
        z0.r().K(arrayList4, ShareConstants.PATCH_DIRECTORY_NAME, false);
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).aa(rVar2, new f2(this, c2Var, string, wxaLiteAppInfoX));
    }
}
