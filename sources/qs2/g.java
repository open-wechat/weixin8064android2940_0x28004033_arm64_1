package qs2;

import ah0.v;
import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import d05.z;
import gl.d4;
import java.net.URLDecoder;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import mh4.d2;
import mh4.i2;
import mh4.w0;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.a2;
import tb0.v0;
import ti4.y;
import wq4.m51;
import wq4.n51;

/* loaded from: classes9.dex */
public final class g extends y {

    /* renamed from: h */
    public final AppCompatActivity f339521h;

    /* renamed from: i */
    public long f339522i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity activity, h uiComponent) {
        ft4.f stateCenter;
        super(uiComponent);
        o.g(activity, "activity");
        o.g(uiComponent, "uiComponent");
        this.f339521h = activity;
        if (!(activity instanceof BaseMvvmActivity) || (stateCenter = ((BaseMvvmActivity) activity).getStateCenter()) == null) {
            return;
        }
        stateCenter.r(activity, new a(this, uiComponent));
    }

    @JavascriptInterface
    public final void getFTSHotData(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            m2.j("MicroMsg.FTS.FTSHotSearchJSApi", "getFTSHotData params:" + str, null);
            m51 m51Var = new m51();
            String strOptString = jSONObject.optString("requestId", "");
            m51Var.set(1, jSONObject.optString("json", ""));
            l lVar = new l();
            lVar.f66577d = 6289;
            lVar.f66576c = "/cgi-bin/micromsg-bin/finderglobalsearchpage";
            lVar.f66574a = m51Var;
            lVar.f66575b = new n51();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            AppCompatActivity activity = this.f339521h;
            o.g(activity, "activity");
            LifecycleScope lifecycleScopeB3 = ((mb3.b) z.f207384a.a(activity).a(mb3.b.class)).B3();
            us4.i.d(lifecycleScopeB3, null, new d(oVarA, strOptString, lifecycleScopeB3, this, null), 1, null);
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public final String getWebConfig(String str) throws JSONException {
        try {
            String strOptString = new JSONObject(str).optString("key");
            ((a2) ((v0) n0.c(v0.class))).getClass();
            JSONObject jSONObjectD = i2.d(strOptString);
            JSONObject jSONObjectG = g();
            jSONObjectG.put("configStr", jSONObjectD.toString());
            v.V(new e(this));
            String string = jSONObjectG.toString();
            o.f(string, "toString(...)");
            return string;
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.FTSHotSearchJSApi", e16, "getWebConfig", new Object[0]);
            String string2 = f().toString();
            o.f(string2, "toString(...)");
            return string2;
        }
    }

    @JavascriptInterface
    public String openBizProfile(String str) {
        try {
            String strOptString = new JSONObject(str).optString(d4.COL_USERNAME);
            Intent intent = new Intent();
            intent.putExtra("Chat_User", strOptString);
            intent.putExtra("finish_direct", true);
            intent.putExtra("specific_chat_from_scene", 3);
            intent.putExtra("preChatTYPE", 9);
            intent.putExtra("chat_from_scene", 5);
            vh4.c cVar = this.f381850a;
            o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.hotsearch.webview.FTSHotSearchUIComponent");
            oq4.l.u(((h) cVar).f339523d, ".ui.chatting.ChattingUI", intent, null);
            String string = g().toString();
            o.f(string, "toString(...)");
            return string;
        } catch (Exception unused) {
            String string2 = f().toString();
            o.f(string2, "toString(...)");
            return string2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f3 A[Catch: Exception -> 0x0167, TryCatch #3 {Exception -> 0x0167, blocks: (B:48:0x004b, B:52:0x0077, B:58:0x00da, B:60:0x00f3, B:68:0x0108), top: B:84:0x004b }] */
    @android.webkit.JavascriptInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String openSearchWebView(java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qs2.g.openSearchWebView(java.lang.String):java.lang.String");
    }

    @JavascriptInterface
    public final String startWebSearch(String str) {
        JSONObject jSONObjectOptJSONObject;
        String str2 = "";
        if (kc.c() - this.f339522i < 1500) {
            String string = f().toString();
            o.f(string, "toString(...)");
            return string;
        }
        this.f339522i = kc.c();
        try {
            boolean z16 = true;
            m2.j("MicroMsg.FTS.FTSHotSearchJSApi", "startWebSearch %s", String.valueOf(str));
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("type", 0);
            String strOptString = jSONObject.optString("sessionId", "");
            int iOptInt2 = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
            String strOptString2 = jSONObject.optString("query");
            String strOptString3 = jSONObject.optString("extParams", "");
            String strOptString4 = jSONObject.optString("extReqParams", "");
            String strOptString5 = jSONObject.optString("searchPlaceHolder", "");
            int iOptInt3 = jSONObject.optInt("ftsNeedHideKeyBoard", 0);
            boolean zOptBoolean = jSONObject.optBoolean("needPreGet", true);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("customNavBarParams");
            boolean zOptBoolean2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optBoolean("hideSearchBar", false) : false;
            String strOptString6 = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("nativeConfig")) == null) ? null : jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (strOptString6 != null) {
                str2 = strOptString6;
            }
            d2 d2Var = new d2();
            d2Var.f305098x = URLDecoder.decode(strOptString3, rv.f32703b);
            d2Var.f305099y = strOptString4;
            Context context = a3.f181960a;
            d2Var.f305075a = context;
            d2Var.f305076b = iOptInt2;
            d2Var.f305078d = strOptString2;
            d2Var.f305077c = iOptInt;
            d2Var.f305079e = strOptString;
            d2Var.f305080f = true;
            d2Var.f305082h = true;
            d2Var.f305083i = zOptBoolean2;
            d2Var.f305097w = zOptBoolean;
            d2Var.f305091q = str2;
            if (iOptInt3 == 1 || iOptInt3 == 2) {
                if (iOptInt3 != 1) {
                    z16 = false;
                }
                d2Var.A = z16;
            }
            d2Var.f305095u = false;
            d2Var.f305089o = is4.a.d(context, R.color.aaw);
            d2Var.f305090p = false;
            d2Var.f305100z = strOptString5;
            ((d1) ((w0) n0.c(w0.class))).Ba(d2Var);
            String string2 = g().toString();
            o.f(string2, "toString(...)");
            return string2;
        } catch (Exception unused) {
            String string3 = f().toString();
            o.f(string3, "toString(...)");
            return string3;
        }
    }

    public final void u(String state, String extData) throws JSONException {
        o.g(state, "state");
        o.g(extData, "extData");
        m2.j("MicroMsg.FTS.FTSHotSearchJSApi", "onActivityStateChanged, state %s, extData %s", state, extData);
        vh4.c cVar = this.f381850a;
        o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.hotsearch.webview.FTSHotSearchUIComponent");
        AppCompatActivity context = ((h) cVar).f339523d;
        o.g(context, "context");
        LifecycleScope lifecycleScopeB3 = ((mb3.b) z.f207384a.a(context).a(mb3.b.class)).B3();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", state);
        jSONObject.put("extData", extData);
        if (lifecycleScopeB3 != null) {
            o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeB3, b0.f293133a, null, new f(this, jSONObject, null), 2, null);
        }
    }
}
