package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.c4;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.net.URI;
import java.net.URISyntaxException;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.g4;

/* loaded from: classes6.dex */
public class h extends a {
    public h() {
        super(29);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) throws JSONException {
        boolean z16 = e0Var.f443453n.getBoolean("from_shortcut", false);
        e0Var.f172145l1.getClass();
        String str = null;
        String strT = x8.K0(null) ? e0Var.t() : null;
        if (x8.K0(null)) {
            c4 c4Var = e0Var.K;
            String strB = c4Var.b();
            if (!x8.K0(strB)) {
                str = (String) c4Var.f172124c.get(strB);
            }
        }
        if (z16 || x8.K0(strT) || x8.K0(str) || !e0Var.v(255)) {
            return;
        }
        g4Var.g(29, context.getString(R.string.hr8), R.raw.webview_add_shortcut);
        String strS = e0Var.s();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", strS);
        } catch (JSONException unused) {
        }
        com.tencent.mm.game.report.l.c(context, 34, 3401, 1, 1, 0, xd0.a.d(jSONObject.toString()));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) throws JSONException {
        String str;
        Bundle bundle = new Bundle();
        e0Var.f172145l1.getClass();
        if (x8.K0(null)) {
            c4 c4Var = e0Var.K;
            String strB = c4Var.b();
            String str2 = x8.K0(strB) ? null : (String) c4Var.f172124c.get(strB);
            if (x8.K0(str2)) {
                return;
            }
            int iLastIndexOf = str2.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                str = str2.substring(0, iLastIndexOf) + "/0";
            } else {
                str = str2;
            }
            m2.j("MicroMsg.MenuDelegate_AddShortcut", "rawIconUrl : %s, newIconUrl : %s", str2, str);
            bundle.putString("icon_url", str);
        } else {
            bundle.putString("icon_url", null);
        }
        if (x8.K0(null)) {
            String strS = e0Var.s();
            Uri uri = Uri.parse(strS);
            String query = uri.getQuery();
            try {
                strS = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), x8.K0(query) ? "ssid=25" : query.contains("ssid=") ? query.replaceFirst("ssid=[0-9]*", "ssid=25") : query.concat("&ssid=25"), uri.getFragment()).toString();
            } catch (URISyntaxException e16) {
                m2.n("MicroMsg.MenuDelegate_AddShortcut", e16, "", new Object[0]);
            }
            bundle.putString("page_url", strS);
        } else {
            bundle.putString("page_url", null);
        }
        if (x8.K0(null)) {
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, e0Var.t());
        } else {
            bundle.putString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, null);
        }
        d0.d(z9.f182649a, bundle, g.class, new e(this, e0Var, context));
        g0.INSTANCE.y(w9.CTRL_INDEX, 12);
        String strS2 = e0Var.s();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", strS2);
        } catch (JSONException unused) {
        }
        com.tencent.mm.game.report.l.c(context, 34, 3401, 1, 2, 0, xd0.a.d(jSONObject.toString()));
    }
}
