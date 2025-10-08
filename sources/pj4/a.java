package pj4;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.plugin.webview.model.p5;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.cd;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lf0.g;
import mh4.d2;
import mh4.w0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f327791d;

    public a(b bVar) {
        this.f327791d = bVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException, UnsupportedEncodingException {
        String str;
        o.g(it, "it");
        m2.j("MicroMsg.WebViewFtsQuickHelper", "user click search!", null);
        b bVar = this.f327791d;
        WebViewUI webViewUI = bVar.f327792a;
        boolean zJ = webViewUI.f173777n2.j();
        d2 d2Var = new d2();
        d2Var.f305075a = bVar.f327793b;
        d2Var.f305080f = true;
        d2Var.f305077c = 0;
        d2Var.f305076b = zJ ? 135 : 137;
        d2Var.A = true;
        d2Var.f305082h = true;
        d2Var.f305085k = true;
        d2Var.H = true;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("url", webViewUI.l7());
        jSONArray.put(jSONObject2);
        jSONObject.put("doc_list", jSONArray);
        d2Var.I = jSONObject.toString();
        String strEncode = URLEncoder.encode(webViewUI.l7(), rv.f32703b);
        p5.b(strEncode, 10, webViewUI.getMMTitle().toString(), webViewUI.f173763h);
        str = "";
        if (zJ) {
            cd cdVarK7 = webViewUI.k7();
            Map extParams = d2Var.f305081g;
            o.f(extParams, "extParams");
            String str2 = cdVarK7 != null ? cdVarK7.f174001a : null;
            if (str2 == null) {
                str2 = "";
            }
            ((HashMap) extParams).put("userName", str2);
            g gVar = new g();
            String str3 = cdVarK7 != null ? cdVarK7.f174001a : null;
            if (str3 == null) {
                str3 = "";
            }
            gVar.h("bizUserName", str3);
            String str4 = cdVarK7 != null ? cdVarK7.f174002b : null;
            if (str4 == null) {
                str4 = "";
            }
            gVar.h("bizNickName", str4);
            gVar.h("pageUrl", strEncode);
            CharSequence mMTitle = webViewUI.getMMTitle();
            if (mMTitle == null) {
                mMTitle = "";
            }
            gVar.h("page_title", mMTitle);
            d2Var.f305074J = gVar.toString();
            StringBuilder sb6 = new StringBuilder("Mp, userName = ");
            String str5 = cdVarK7 != null ? cdVarK7.f174001a : null;
            if (str5 == null) {
                str5 = "";
            }
            sb6.append(str5);
            sb6.append(", bizUserName = ");
            String str6 = cdVarK7 != null ? cdVarK7.f174001a : null;
            if (str6 == null) {
                str6 = "";
            }
            sb6.append(str6);
            sb6.append(", bizNickName = ");
            String str7 = cdVarK7 != null ? cdVarK7.f174002b : null;
            sb6.append(str7 != null ? str7 : "");
            sb6.append(", pageUrl = ");
            sb6.append(strEncode);
            m2.j("MicroMsg.WebViewFtsQuickHelper", sb6.toString(), null);
        } else {
            g gVar2 = new g();
            gVar2.h("pageUrl", strEncode);
            CharSequence mMTitle2 = webViewUI.getMMTitle();
            CharSequence charSequence = str;
            if (mMTitle2 != null) {
                charSequence = mMTitle2;
            }
            gVar2.h("page_title", charSequence);
            m2.j("MicroMsg.WebViewFtsQuickHelper", "not Mp, pageTitle = " + ((Object) webViewUI.getMMTitle()) + ", pageUrl = " + strEncode, null);
            d2Var.f305074J = gVar2.toString();
        }
        ((d1) ((w0) n0.c(w0.class))).Ba(d2Var);
        return false;
    }
}
