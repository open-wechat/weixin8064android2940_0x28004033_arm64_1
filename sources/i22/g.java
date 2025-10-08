package i22;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import pp2.f5;
import wq4.g81;
import wq4.sn2;

/* loaded from: classes.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public static void b(g gVar, Context context, String username, String str, int i16, Object obj) throws JSONException {
        String kv5 = (i16 & 4) != 0 ? "" : str;
        gVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(kv5, "kv");
        Intent intent = new Intent();
        intent.putExtra("finder_username", username);
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_udf_kv", kv5);
        a20 a20Var = a20.f118939a;
        intent.putExtra("key_enter_profile_tab", ((Number) ((o32.g) ((oh5.n) a20.f119047h2).getValue()).p()).intValue() == 1 ? 6 : 5);
        fz.e(jz.f126821y1, context, intent, 0L, null, 0, 1, false, 0, 192, null);
        ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
    }

    public final void a(Context context, sn2 singerInfo) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(singerInfo, "singerInfo");
        g81 g81Var = (g81) singerInfo.getCustom(4);
        String string3 = g81Var != null ? g81Var.getString(0) : null;
        Bundle bundle = new Bundle();
        g81 g81Var2 = (g81) singerInfo.getCustom(4);
        String str = "";
        if (g81Var2 == null || (string = g81Var2.getString(1)) == null) {
            string = "";
        }
        g81 g81Var3 = (g81) singerInfo.getCustom(4);
        if (g81Var3 != null && (string2 = g81Var3.getString(2)) != null) {
            str = string2;
        }
        bundle.putString("appId", string3);
        bundle.putString("query", str);
        bundle.putInt("nextAnimIn", R.anim.f34733ea);
        bundle.putInt("currentAnimOut", R.anim.f34736ed);
        m2.j("FinderMusicTopicHeaderUIC", "OpenLiteApp: " + string3 + ", page:" + string + " query:" + str, null);
        ((f5) n0.c(f5.class)).getClass();
        a1 a1Var = a1.f11528a;
        String string4 = singerInfo.getString(2);
        if (a1Var.G(context, bundle, !(string4 == null || string4.length() == 0), new f(string3, context, singerInfo))) {
            return;
        }
        String string5 = singerInfo.getString(2);
        if (string5 == null || string5.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string5);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
