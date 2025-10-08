package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/x5;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class x5 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public static String f135207g = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f135208h = "";

    /* renamed from: i, reason: collision with root package name */
    public static String f135209i = "";

    /* renamed from: m, reason: collision with root package name */
    public static String f135210m = "";

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsapiOpenFinderMovieEditor", "fail, data is null", null);
            this.f134947f.a("openFinderMovieEditor:data is null");
            return;
        }
        if (!((js0.m0) ((zj0.h0) bv4.n0.c(zj0.h0.class))).Fa()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LiteAppJsapiOpenFinderMovieEditor", "fail isMovieComposingEnabled:false", null);
            this.f134947f.a("function not support");
            return;
        }
        if (str != null) {
            f135207g = str;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("localIds");
        if ((jSONArrayOptJSONArray == null) || jSONArrayOptJSONArray.length() == 0) {
            this.f134947f.a("openFinderMovieEditor:invalid localIds");
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            String strQb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, jSONArrayOptJSONArray.optString(i16));
            kotlin.jvm.internal.o.d(strQb);
            arrayList.add(strQb);
        }
        if (arrayList.isEmpty()) {
            this.f134947f.a("openFinderMovieEditor:invalid localIds");
            return;
        }
        if (f135208h.length() == 0) {
            String str2 = com.tencent.mm.plugin.lite.logic.p2.e(f135207g, null, null) + "LiteAppMJVideo";
            f135208h = str2;
            z7 z7VarA = z7.a(str2);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
        }
        String str4 = "MicroMsg_" + System.currentTimeMillis();
        f135209i = f135208h + '/' + str4 + ".mp4";
        f135210m = f135208h + '/' + str4 + ResourcesUtils.JPG;
        StringBuilder sb6 = new StringBuilder("start edit video and save to ");
        sb6.append(f135209i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsapiOpenFinderMovieEditor", sb6.toString(), null);
        HashMap map = new HashMap();
        map.put("mediaPathsStr", arrayList.toString());
        map.put("savePath", f135209i);
        Intent intent = new Intent();
        intent.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent.putExtra("proxyui_action_code_key", 16);
        intent.putExtra("open_finder_movie_editor_params", map);
        int i17 = vz2.j.G + 1;
        vz2.j.G = i17;
        vz2.j.H.put(Integer.valueOf(i17), this);
        intent.putExtra("callback_id", vz2.j.G);
        Context contextC = c();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(contextC, arrayList2.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsapiOpenFinderMovieEditor", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsapiOpenFinderMovieEditor", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x011b  */
    @Override // com.tencent.mm.plugin.lite.api.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(int r19, int r20, android.content.Intent r21) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.x5.o(int, int, android.content.Intent):void");
    }
}
