package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f172506d;

    /* renamed from: e */
    public final /* synthetic */ q5 f172507e;

    /* renamed from: f */
    public final /* synthetic */ Context f172508f;

    /* renamed from: g */
    public final /* synthetic */ j4 f172509g;

    public z4(j4 j4Var, String str, q5 q5Var, Context context) {
        this.f172509g = j4Var;
        this.f172506d = str;
        this.f172507e = q5Var;
        this.f172508f = context;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        String strEncode = "";
        String str = this.f172506d;
        boolean zK0 = x8.K0(str);
        final q5 q5Var = this.f172507e;
        if (zK0) {
            q5Var.a("params is empty", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extInfo");
            final j4 j4Var = this.f172509g;
            j4Var.getClass();
            f5 f5Var = f5.GAME_SHARE_TYPE_LINK;
            if (jSONObject.optString("shareType", "link").equals("image")) {
                f5Var = f5.GAME_SHARE_TYPE_IMG;
            }
            j4Var.f172328e = f5Var;
            if (jSONObjectOptJSONObject != null) {
                try {
                    strEncode = URLEncoder.encode(jSONObjectOptJSONObject.toString(), ProtocolPackage.ServerEncoding);
                } catch (UnsupportedEncodingException unused) {
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("menuItems");
            final JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("opItems");
            final Context context = this.f172508f;
            final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 0, false);
            i1Var.f198461i = new s4(this, jSONArrayOptJSONArray);
            i1Var.f198469q = new t4(this, jSONObject, strEncode, i1Var);
            if (jSONArrayOptJSONArray2 != null) {
                i1Var.f198463m = new tw4.o4() { // from class: com.tencent.mm.plugin.webview.luggage.jsapi.j4$$a
                    @Override // tw4.o4
                    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
                        j4Var.j(jSONArrayOptJSONArray2, g4Var, context);
                    }
                };
                i1Var.f198475t = new tw4.t4() { // from class: com.tencent.mm.plugin.webview.luggage.jsapi.j4$$b
                    @Override // tw4.t4
                    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
                        j4Var.getClass();
                        int itemId = menuItem.getItemId();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(gl.d4.COL_ID, itemId - 1000);
                        } catch (JSONException unused2) {
                        }
                        q5 q5Var2 = q5Var;
                        q5Var2.b("onShareCustomMenuItemClick", jSONObject2);
                        q5Var2.a(null, null);
                        i1Var.t();
                    }
                };
            }
            i1Var.f198453d = new u4(this, strEncode);
            if (jSONObject.optBoolean("enableQuickSend", true)) {
                nj4.u.a(context, i1Var, new y4(this, jSONObject, strEncode));
            }
            i1Var.u();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShareCustomContent", e16, "", new Object[0]);
            q5Var.a("parse data Json fail", null);
        }
    }
}
