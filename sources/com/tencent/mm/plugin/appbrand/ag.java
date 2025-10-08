package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class ag extends mq3.a {
    @Override // mq3.f
    public void f(Context context, Intent intent) {
        boolean z16 = Build.VERSION.SDK_INT >= 26;
        if (!n(intent, z16)) {
            q(context, intent, false);
        } else {
            q(context, intent, true);
            p(context, intent, z16);
        }
    }

    public boolean n(Intent intent, boolean z16) {
        String strDa;
        String strDa2;
        if (z16) {
            strDa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).fa(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
            strDa2 = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).fa(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info"));
        } else {
            strDa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
            strDa2 = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info"));
        }
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "token");
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "ext_info_1", 0);
        if (TextUtils.isEmpty(strDa) || TextUtils.isEmpty(strDa2) || TextUtils.isEmpty(strL)) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.WxaShortcutEntry", "jump to Wxa failed, username or appId or token is null or nil.", null);
            return false;
        }
        if (!vt0.m.a(strDa)) {
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.WxaShortcutEntry", "jump to Wxa failed, username %s invalid ", strDa);
            ql3.f.INSTANCE.idkeyStat(647L, 1L, 1L, false);
            return false;
        }
        if (!strL.equals(((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).aa(strDa2, "" + rg0.j1.b().h()))) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("app_brand_global_sp", 0);
            if (sharedPreferences == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MiroMsg.WxaShortcutEntry", "jump to Wxa failed, sp is null.", null);
                return false;
            }
            Set<String> stringSet = sharedPreferences.getStringSet("uin_set", new HashSet());
            if (stringSet == null || stringSet.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.s("MiroMsg.WxaShortcutEntry", "jump to Wxa failed, uin set is null or nil.", null);
                return false;
            }
            HashSet hashSet = new HashSet();
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                hashSet.add(((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).aa(strDa2, it.next()));
            }
            if (!hashSet.contains(strL)) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.WxaShortcutEntry", "jump to Wxa failed, illegal token(%s).", strL);
                return false;
            }
        }
        if (vs4.c.a() || iG != 1) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.WxaShortcutEntry", "can not open testing WeApp in released WeChat.", null);
        return false;
    }

    public abstract int o(Intent intent);

    public void p(Context context, Intent intent, boolean z16) {
        String strDa;
        String strDa2;
        if (z16) {
            strDa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).fa(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
            strDa2 = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).fa(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info"));
        } else {
            strDa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
            strDa2 = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info"));
        }
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "ext_info_1", 0);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213343h = strDa2;
        jxVar.f213336a = strDa;
        jxVar.f213338c = iG;
        jxVar.f213339d = o(intent);
        jxVar.f213348m = true;
        jxVar.f213341f = context;
        jxVar.f213349n = false;
        startAppBrandUIFromOuterEvent.e();
        if (startAppBrandUIFromOuterEvent.f52196h.f213451a) {
            com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.WxaShortcutEntry", "open wxa with id : %s", strDa);
        } else if (iG == 1) {
            co.a.makeText(context, R.string.kl, 0).show();
        } else if (iG == 2) {
            co.a.makeText(context, R.string.ny, 0).show();
        }
    }

    public abstract void q(Context context, Intent intent, boolean z16);
}
