package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class c0 extends mq3.a implements mq3.g {

    /* renamed from: d, reason: collision with root package name */
    public static String f172762d = "";

    @Override // mq3.f
    public void f(Context context, Intent intent) throws NoSuchAlgorithmException {
        String strDa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
        String strDa2 = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info"));
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "token");
        if (TextUtils.isEmpty(strDa) || TextUtils.isEmpty(strDa2) || TextUtils.isEmpty(strL)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewShortcutEntry", "jump to webview  failed, username or appId or token is null or nil.", null);
            return;
        }
        if (!strL.equals(j0.d(strDa2, "" + rg0.j1.b().h()))) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("app_brand_global_sp", 0);
            if (sharedPreferences == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewShortcutEntry", "jump to webview failed, sp is null.", null);
                return;
            }
            Set<String> stringSet = sharedPreferences.getStringSet("uin_set", new HashSet());
            if (stringSet == null || stringSet.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewShortcutEntry", "jump to webview failed, uin set is null or nil.", null);
                return;
            }
            HashSet hashSet = new HashSet();
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                hashSet.add(((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).aa(strDa2, it.next()));
            }
            if (!hashSet.contains(strL)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewShortcutEntry", "jump to webview failed, illegal token(%s).", strL);
                co.a.makeText(context, context.getString(R.string.lay), 1).show();
                return;
            }
        }
        intent.putExtra("type", 0);
        intent.putExtra(gl.d4.COL_ID, "");
        String str = "https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/gameloading/index.html?wegame_ssid=25&appid=" + strDa2;
        if (!x8.K0(f172762d)) {
            str = str + "&" + f172762d;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", str);
        intent2.putExtra("from_shortcut", true);
        intent2.putExtra("game_hv_menu_appid", strDa2);
        intent2.addFlags(67108864);
        intent2.addFlags(268435456);
        oq4.l.j(context, "webview", ".ui.tools.game.H5GameWebViewUI", intent2, null);
        bu0.x2.da().c(strDa, null);
        String strL2 = com.tencent.mm.sdk.platformtools.c2.l(intent, "digest");
        if (TextUtils.isEmpty(strL2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutEntry", "digest is null", null);
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strDa, true);
        if (d3VarN == null || x8.K0(d3VarN.k2())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutEntry", "no need update, displayName is null", null);
            return;
        }
        String strK2 = d3VarN.k2();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(strDa);
        if (q0VarQ0 == null || x8.K0(q0VarQ0.d())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutEntry", "no need update, imgFlag is null", null);
            return;
        }
        if (strL2.equals(rj.k.g((strK2 + q0VarQ0.d()).getBytes()))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutEntry", "no need update, digest is same", null);
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(strDa);
        if (bitmapA == null || bitmapA.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutEntry", "icon is not downloaded, next time update", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewShortcutEntry", "update shortcut, displayName = %s", strK2);
        String strDa3 = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info_1"));
        if (context == null || x8.K0(strDa3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "remove failed, invalid params", null);
        }
        Intent intentC = j0.c(context, strDa, strDa2, strDa3, null, false);
        if (intentC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewShrotcutManager", "remove failed, intent is null", null);
        } else {
            ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
            qi1.c.i(context, intentC);
        }
        com.tencent.mm.sdk.platformtools.x3.i(new b0(this, strDa, strDa2), 1000L);
    }
}
