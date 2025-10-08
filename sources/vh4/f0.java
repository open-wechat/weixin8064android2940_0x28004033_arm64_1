package vh4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.util.Map;
import mh4.n2;
import wk5.n0;
import wq4.i70;

/* loaded from: classes9.dex */
public final class f0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f381832d = new f0();

    /* JADX WARN: Removed duplicated region for block: B:13:0x008d  */
    @Override // gj4.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(gj4.j r21, gj4.y2 r22) {
        /*
            Method dump skipped, instructions count: 1089
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vh4.f0.a(gj4.j, gj4.y2):boolean");
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "startSearchItemDetailPageJsApi";
    }

    public final Bundle e(Context context) {
        if (!(context instanceof AppCompatActivity)) {
            return null;
        }
        Bundle bundle = new Bundle();
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        bundle.putString("publishIdPrefix", appCompatActivity.getIntent().getStringExtra("publishIdPrefix"));
        bundle.putString("reportSessionId", appCompatActivity.getIntent().getStringExtra("reportSessionId"));
        return bundle;
    }

    public final mh4.d f(Map map) {
        mh4.d dVar = new mh4.d();
        dVar.f305057a = o1.e(map, "userName");
        dVar.f305058b = o1.e(map, "nickName");
        dVar.f305059c = o1.e(map, "headHDImgUrl");
        dVar.f305061e = o1.d(map, "verifyFlag", 0);
        dVar.f305060d = o1.e(map, "signature");
        dVar.f305062f = o1.d(map, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        dVar.f305063g = o1.d(map, "sceneActionType", 1);
        i70 i70Var = new i70();
        dVar.f305064h = i70Var;
        i70Var.f401386d = o1.d(map, "brandFlag", 0);
        dVar.f305064h.f401389g = o1.e(map, "iconUrl");
        dVar.f305064h.f401388f = o1.e(map, "brandInfo");
        dVar.f305064h.f401387e = o1.e(map, "externalInfo");
        dVar.f305065i = o1.e(map, "searchId");
        dVar.f305066j = o1.e(map, "searchClickId");
        dVar.f305067k = o1.e(map, "query");
        dVar.f305068l = o1.d(map, "position", 0);
        dVar.f305069m = o1.c(map, "isCurrentDetailPage", false);
        dVar.f305070n = o1.e(map, "extraParams");
        dVar.f305071o = o1.d(map, "friendScene", 0);
        if (o1.d(map, "bizTabType", 0) == 2) {
            dVar.f305072p = 1;
        } else {
            dVar.f305072p = 0;
        }
        return dVar;
    }

    public final void g(Context context, mh4.d dVar, boolean z16) {
        int i16 = dVar.f305071o;
        if (i16 == 0) {
            if (dVar.f305063g == 2) {
                i16 = 89;
            } else if (z16) {
                i16 = 85;
            } else {
                int i17 = dVar.f305062f;
                i16 = (i17 == 3 || i17 == 16) ? dVar.f305069m ? 88 : 87 : 39;
            }
        }
        if (a3.q()) {
            n2.a(dVar.f305057a);
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", dVar.f305057a);
        intent.putExtra("Contact_Nick", dVar.f305058b);
        intent.putExtra("Contact_BrandIconURL", dVar.f305059c);
        intent.putExtra("Contact_Signature", dVar.f305060d);
        intent.putExtra("Contact_VUser_Info_Flag", dVar.f305061e);
        intent.putExtra("Contact_Scene", i16);
        i70 i70Var = dVar.f305064h;
        if (i70Var != null) {
            try {
                intent.putExtra("Contact_customInfo", i70Var.toByteArray());
            } catch (IOException unused) {
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("Contact_Ext_Args_Search_Id", dVar.f305065i);
        bundle.putString("Contact_Ext_Args_Search_Click_Id", dVar.f305066j);
        bundle.putString("Contact_Ext_Args_Query_String", dVar.f305067k);
        bundle.putInt("Contact_Scene", i16);
        bundle.putInt("Contact_Ext_Args_Index", dVar.f305068l);
        bundle.putString("Contact_Ext_Extra_Params", dVar.f305070n);
        intent.putExtra("preChatTYPE", 10);
        intent.putExtra("Contact_Ext_Args", bundle);
        intent.putExtra("biz_profile_tab_type", dVar.f305072p);
        intent.putExtra("force_get_contact", true);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void h(Context context, String str, Bundle bundle, int i16, String str2, String str3, int i17, String str4, int i18, int i19, String str5, int i26, String str6) {
        String str7;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("convertActivityFromTranslucent", false);
        intent.putExtra("customize_status_bar_color", i16);
        intent.putExtra("status_bar_style", str2);
        intent.putExtra("from_scence", i18);
        intent.putExtra("subtype", i19);
        intent.putExtra("key_h5pay_cookie", str5);
        intent.putExtra("key_enable_fts_quick", true);
        try {
            intent.putExtra("KPageScene", 1);
            if (n0.K(str6)) {
                str7 = "";
                try {
                    if (!n0.K(str)) {
                        String queryParameter = Uri.parse(str).getQueryParameter("search_click_id");
                        if (queryParameter != null) {
                            str7 = queryParameter;
                        }
                    }
                } catch (Exception unused) {
                }
            } else {
                str7 = str6;
            }
            intent.putExtra("KPageInfo", "{ \"searchClickId\" : \"" + str7 + "\"}");
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.StartSearchItemDetailPageJSApi", e16, "startSearchItemDetailPageUrl getSearchClickId exception", new Object[0]);
        }
        if (!x8.K0(str3)) {
            intent.putExtra("prePublishId", str3);
            intent.putExtra("KPublisherId", str3);
        } else if (bundle != null && !x8.K0(str)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(bundle.getString("publishIdPrefix", "gs"));
            sb6.append('_');
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            sb6.append(rj.k.g(bytes));
            String string = sb6.toString();
            intent.putExtra("prePublishId", string);
            intent.putExtra("KPublisherId", string);
        }
        if (i17 > 0) {
            intent.putExtra("pay_channel", i17);
        }
        intent.putExtra("geta8key_scene", 65);
        intent.putExtra("preChatTYPE", 10);
        if (!x8.K0(str4)) {
            intent.putExtra("srcUsername", str4);
        }
        if (i26 == 3) {
            intent.putExtra("show_native_web_view", true);
        }
        oq4.l.j(context, "webview", ".ui.tools.fts.MMSosWebViewUI", intent, null);
    }
}
