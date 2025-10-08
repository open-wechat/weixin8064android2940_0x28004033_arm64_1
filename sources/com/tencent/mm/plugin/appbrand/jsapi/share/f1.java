package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.mm.vfs.r6;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 957;
    private static final String NAME = "shareVideoMessage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strD;
        String strC;
        r6 absoluteFile;
        r6 absoluteFile2;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, env is null", null);
            return;
        }
        Context f139119d = yVar.getF139119d();
        Activity activity = f139119d instanceof Activity ? (Activity) f139119d : null;
        if (activity == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, activity is null", null);
            yVar.a(i16, o("fail:activity is null"));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, data is null", null);
            yVar.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("videoPath");
        boolean z16 = true;
        if (strOptString == null || strOptString.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, videoPath is empty", null);
            yVar.a(i16, o("fail:videoPath is empty"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, videoPath: " + strOptString, null);
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = yVar.getFileSystem();
        String strO = (fileSystem == null || (absoluteFile2 = fileSystem.getAbsoluteFile(strOptString)) == null) ? null : absoluteFile2.o();
        if (strO != null && strO.length() != 0) {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, videoPath is illegal", null);
            yVar.a(i16, o("fail:videoPath is illegal"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, realVideoPath: " + strO, null);
        String strOptString2 = jSONObject.optString("thumbPath");
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem2 = yVar.getFileSystem();
        String strO2 = (fileSystem2 == null || (absoluteFile = fileSystem2.getAbsoluteFile(strOptString2)) == null) ? null : absoluteFile.o();
        boolean zOptBoolean = jSONObject.optBoolean("needShowEntrance", false);
        String strOptString3 = jSONObject.optString("entrancePath");
        boolean zOptBoolean2 = jSONObject.optBoolean("useForChatTool", false);
        if (zOptBoolean2) {
            wg0.a aVarI1 = yVar.getRuntime().i1(g21.c.class);
            kotlin.jvm.internal.o.d(aVarI1);
            strD = ((v41.g) ((g21.c) aVarI1)).d();
        } else {
            strD = "";
        }
        if (zOptBoolean2) {
            wg0.a aVarI12 = yVar.getRuntime().i1(g21.c.class);
            kotlin.jvm.internal.o.d(aVarI12);
            strC = ((v41.g) ((g21.c) aVarI12)).c();
        } else {
            strC = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareVideoMessage", "invoke, thumbPath: " + strOptString2 + ", realThumbPath: " + strO2 + " needEntrance: " + zOptBoolean + " entrancePath: " + strOptString3 + " useForChatTool:" + zOptBoolean2 + " chatToolRoom:" + strC, null);
        ShareVideoToConversationRequest shareVideoToConversationRequest = new ShareVideoToConversationRequest(strO, strO2, new ChatToolParams(zOptBoolean, yVar.getAppId(), strOptString3, 1, je.b.a(yVar).f72850f, je.b.a(yVar).f72849e, zOptBoolean2, strD, strC, je.b.a(yVar).f72851g));
        e1 e1Var = new e1(activity, yVar, i16, this);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activity, AppBrandProcessProxyUI.class, shareVideoToConversationRequest, e1Var, null);
    }
}
