package com.tencent.mm.ui.tools;

import android.content.BroadcastReceiver;
import android.content.SharedPreferences;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class QbCallBackBroadcast extends BroadcastReceiver {

    /* renamed from: a */
    public static final Runnable f196899a = new o6();

    public final void a(MaterialModel materialModel) {
        boolean z16;
        String string;
        SharedPreferences.Editor editorPutString;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "reportBottomSheetShown, materialModel: " + materialModel, null);
        com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
        if (m4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "reportBottomSheetShown, openMaterialService is null", null);
            return;
        }
        ta1.g gVar = ta1.g.ATTACH;
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionFa = ((ra1.p) m4Var).Fa(materialModel);
        gVar.toString();
        String str = va1.g.a(2L, gVar, appBrandOpenMaterialCollectionFa).f380541l;
        kotlin.jvm.internal.o.f(str, "getSessionId(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenMaterialsTempStorage", "saveSessionId, materialModel: " + materialModel + ", sessionId: " + str, null);
        JSONObject jSONObjectE = sa1.d.e(materialModel);
        if (jSONObjectE == null || (string = jSONObjectE.toString()) == null) {
            z16 = false;
        } else {
            com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
            com.tencent.mm.sdk.platformtools.r4 r4VarA = k0Var.a();
            if ((r4VarA != null ? r4VarA.getString(string, null) : null) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.OpenMaterialsTempStorage", "saveSessionId, openMaterialCollectionStr is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.r4 r4VarA2 = k0Var.a();
                if (r4VarA2 != null) {
                    String string2 = r4VarA2.getString("lastSaveSessionId#OpenMaterial", null);
                    if (string2 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenMaterialsTempStorage", "saveSessionId, remove old sessionId", null);
                        r4VarA2.remove(string2.concat("#sessionId"));
                    }
                    r4VarA2.putString(string.concat("#sessionId"), str);
                    editorPutString = r4VarA2.putString("lastSaveSessionId#OpenMaterial", string);
                } else {
                    editorPutString = null;
                }
                if (editorPutString != null) {
                    z16 = true;
                }
            }
            z16 = false;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "reportBottomSheetShown, saveOpenMaterialReporter fail", null);
    }

    public final void b(MaterialModel materialModel) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "reportOpenMaterialEntranceExposure, materialModel: " + materialModel, null);
        com.tencent.mm.plugin.appbrand.service.m4 m4Var = (com.tencent.mm.plugin.appbrand.service.m4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m4.class);
        if (m4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FilesFloatBall.QbCallBackBroadcast", "reportOpenMaterialEntranceExposure, openMaterialService is null", null);
        } else {
            ra1.p pVar = (ra1.p) m4Var;
            ((va1.f) pVar.Ia(ta1.g.ATTACH, materialModel, pVar.Fa(materialModel), false)).d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x00d4  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r24, android.content.Intent r25) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.QbCallBackBroadcast.onReceive(android.content.Context, android.content.Intent):void");
    }
}
