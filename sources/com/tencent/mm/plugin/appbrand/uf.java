package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CollectAppBrandDesktopShortcutInfoEvent;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes8.dex */
public final class uf extends ag implements mq3.g {
    @Override // com.tencent.mm.plugin.appbrand.ag, mq3.f
    public void f(Context context, Intent intent) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(443L, 2L, 1L, false);
        if (context instanceof MMActivity) {
            ((MMActivity) context).setNavigationbarColor(0);
        }
        super.f(context, intent);
    }

    @Override // com.tencent.mm.plugin.appbrand.ag
    public int o(Intent intent) {
        return 1023;
    }

    @Override // com.tencent.mm.plugin.appbrand.ag
    public void p(Context context, Intent intent, boolean z16) {
        super.p(context, intent, z16);
        String strFa = z16 ? ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).fa(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID)) : ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "ext_info_1", 0);
        String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "digest");
        if (!TextUtils.isEmpty(strL)) {
            try {
                h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(strFa);
                if (b5VarDa == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.WxaLauncherShortcutEntry", "no such WeApp(%s)", strFa);
                    return;
                }
                if (!strL.equals(rj.k.g(("" + b5VarDa.field_nickname + b5VarDa.field_roundedSquareIconURL + b5VarDa.field_brandIconURL + b5VarDa.field_bigHeadURL).getBytes()))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.WxaLauncherShortcutEntry", "update shortcut for wxa(%s)", strFa);
                    if (context == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "remove fail, context or username is null.", null);
                    } else if (intent == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "remove fail, intent is null", null);
                    } else {
                        CollectAppBrandDesktopShortcutInfoEvent collectAppBrandDesktopShortcutInfoEvent = new CollectAppBrandDesktopShortcutInfoEvent();
                        collectAppBrandDesktopShortcutInfoEvent.f51415g.f212991a = strFa;
                        collectAppBrandDesktopShortcutInfoEvent.e();
                        dl.i3 i3Var = collectAppBrandDesktopShortcutInfoEvent.f51416h;
                        if (i3Var.f213125b == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandShortcutManager", "no such WeApp(%s)", strFa);
                        } else {
                            String str = TextUtils.isEmpty(i3Var.f213124a) ? strFa : i3Var.f213124a;
                            Intent intent2 = new Intent("com.android.launcher.action.UNINSTALL_SHORTCUT");
                            intent2.putExtra("android.intent.extra.shortcut.NAME", str);
                            intent2.putExtra("duplicate", false);
                            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
                            ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).getClass();
                            qi1.c.i(context, intent2);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandShortcutManager", "remove shortcut %s", strFa);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.x3.i(new tf(this, b5VarDa, context, iG, z16), 1000L);
                }
            } catch (NullPointerException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.WxaLauncherShortcutEntry", "query attrs with username[%s], e=%s", strFa, e16);
                return;
            }
        }
        intent.putExtra("type", 0);
        intent.putExtra(gl.d4.COL_ID, "");
    }

    @Override // com.tencent.mm.plugin.appbrand.ag
    public void q(Context context, Intent intent, boolean z16) {
        if (z16) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(443L, 3L, 1L, false);
        if (Build.VERSION.SDK_INT >= 26) {
            String strFa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).fa(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID));
            if (vt0.m.a(strFa)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MiroMsg.WxaLauncherShortcutEntry", "jump to Wxa with androidId decode failed, username %s invalid , try to decode with imei", strFa);
            if (vt0.m.a(((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).da(com.tencent.mm.sdk.platformtools.c2.l(intent, gl.d4.COL_ID)))) {
                p(context, intent, false);
            } else {
                co.a.makeText(context, context.getString(R.string.lbh), 1).show();
            }
        }
    }
}
