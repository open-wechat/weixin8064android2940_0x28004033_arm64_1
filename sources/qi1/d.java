package qi1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Process;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.AndroidShortCutPermissionCompactStruct;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rg0.j1;
import v55.c1;

/* loaded from: classes8.dex */
public abstract class d {
    public static void a(Context context, boolean z16, int i16, String str, m90.e eVar) {
        Intent intent = new Intent();
        int iOrdinal = eVar.ordinal();
        intent.putExtra("rawUrl", iOrdinal != 0 ? iOrdinal != 1 ? context.getResources().getString(R.string.j4q) : context.getResources().getString(R.string.nsg) : context.getResources().getString(R.string.a4y));
        intent.putExtra("showShare", false);
        intent.putExtra("extra_app_id", str);
        intent.putExtra("extra_permission_and_jump_status", i16);
        oq4.l.j(context, "appbrand", ".ui.ShortCutPermissionDetailUI", intent, null);
        if (eVar == m90.e.APP_BRAND) {
            if (z16) {
                g0.INSTANCE.c(15785, Integer.valueOf(i16), 0, str);
            } else {
                g0.INSTANCE.c(15784, Integer.valueOf(i16), 0, str);
            }
        }
    }

    public static void b(r1 r1Var, int i16, String str, boolean z16) {
        r1Var.f198589c.dismiss();
        if (z16) {
            g0.INSTANCE.c(15790, Integer.valueOf(i16), 0, str);
        }
    }

    public static void c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ShortcutInfo.Builder(a3.f181960a, "launch_type_scan_qrcode").setShortLabel(a3.f181960a.getString(R.string.cfs)).setLongLabel(a3.f181960a.getString(R.string.cfs)).setIcon(Icon.createWithResource(a3.f181960a, R.drawable.cbd)).setIntent(new Intent("com.tencent.mm.ui.ShortCutDispatchAction").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_scan_qrcode")).build());
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, -1)).intValue();
        m2.j("MicroMsg.ShortcutUtil", "offline shorcut walletRegion : %s", Integer.valueOf(iIntValue));
        if (iIntValue == 0 || iIntValue == 1 || iIntValue == 8) {
            arrayList.add(new ShortcutInfo.Builder(a3.f181960a, "launch_type_offline_wallet").setShortLabel(a3.f181960a.getString(R.string.j4i)).setLongLabel(a3.f181960a.getString(R.string.j4i)).setIcon(Icon.createWithResource(a3.f181960a, R.drawable.cbc)).setIntent(new Intent("com.tencent.mm.ui.ShortCutDispatchAction").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_offline_wallet")).build());
        }
        arrayList.add(new ShortcutInfo.Builder(a3.f181960a, "launch_type_my_qrcode").setShortLabel(a3.f181960a.getString(R.string.j4h)).setLongLabel(a3.f181960a.getString(R.string.j4h)).setIcon(Icon.createWithResource(a3.f181960a, R.drawable.cbb)).setIntent(new Intent("com.tencent.mm.ui.ShortCutDispatchAction").putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_my_qrcode")).build());
        try {
            ShortcutManager shortcutManager = (ShortcutManager) a3.f181960a.getSystemService(ShortcutManager.class);
            List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
            if (pinnedShortcuts != null && pinnedShortcuts.size() != 0) {
                Iterator<ShortcutInfo> it = pinnedShortcuts.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ShortcutInfo next = it.next();
                    m2.j("MicroMsg.ShortcutUtil", "pinnedShortcut id :" + next.getId(), null);
                    if (next.getId().equals(a3.f181960a.getString(R.string.cfs))) {
                        c.a(a3.f181960a, e(a3.f181960a, true), null, null, false);
                        break;
                    }
                }
            }
            shortcutManager.removeDynamicShortcuts(x8.P1(new String[]{"launch_type_scan_qrcode", "launch_type_offline_wallet", "launch_type_my_qrcode"}));
            shortcutManager.addDynamicShortcuts(arrayList);
        } catch (Exception e16) {
            m2.j("MicroMsg.ShortcutUtil", "remove error : %s", e16.getMessage());
        }
    }

    public static String d(String str, String str2) {
        String strSubstring;
        if (str == null || str.length() <= 0 || x8.K0(str2)) {
            return null;
        }
        m2.j("MicroMsg.ShortcutUtil", "process name: %s", x8.V(a3.f181960a, Process.myPid()));
        return (!str.startsWith("shortcut_") || str.length() <= 9 || (strSubstring = str.substring(9)) == null || strSubstring.length() <= 0) ? str : c.h(new String(c.n(strSubstring)), str2);
    }

    public static Intent e(Context context, boolean z16) {
        Intent intent = new Intent(z16 ? "com.android.launcher.action.INSTALL_SHORTCUT" : "com.android.launcher.action.UNINSTALL_SHORTCUT");
        intent.putExtra("android.intent.extra.shortcut.NAME", context.getString(R.string.cfs));
        intent.putExtra("duplicate", false);
        Intent intent2 = new Intent("com.tencent.mm.ui.ShortCutDispatchAction");
        intent2.putExtra("LauncherUI.From.Scaner.Shortcut", true);
        intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
        intent.putExtra("shortcut_is_adaptive_icon", true);
        intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context, R.drawable.scan_shortcut_icon));
        intent.putExtra("shortcut_icon_resource_id", R.drawable.scan_shortcut_icon);
        return intent;
    }

    public static void f() {
        if (eo.h.c(25)) {
            c1 c1Var = c1.f378898a;
            if (!c1.f378901d.get()) {
                c1Var.n(new d$$a());
            } else {
                m2.j("MicroMsg.ShortcutUtil", "need addShortCuts", null);
                c();
            }
        }
    }

    public static void g(Context context, int i16, int i17, boolean z16, String str, m90.e eVar, di5.a aVar) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        m90.e eVar2 = m90.e.APP_BRAND;
        if (i16 == 0) {
            if (eVar == m90.e.FINDER && aVar != null) {
                aVar.invoke();
                return;
            }
            com.tencent.mm.ui.widget.snackbar.j.b(resources.getString(R.string.j4r), null, (Activity) context, null, null);
            if (eVar == eVar2) {
                g0.INSTANCE.c(15787, Integer.valueOf(i17), 0, str);
                return;
            }
            return;
        }
        if (z16) {
            if (i17 == 2 || i17 == 4) {
                Resources resources2 = context.getResources();
                com.tencent.mm.ui.widget.snackbar.j.b(resources2.getString(R.string.j4r), resources2.getString(R.string.j4k), (Activity) context, new g(context, i17, str, eVar), null);
                if (eVar == eVar2) {
                    g0.INSTANCE.c(15787, Integer.valueOf(i17), 0, str);
                }
            }
        }
    }

    public static void h(Context context, int i16, int i17, boolean z16, String str, boolean z17) throws Resources.NotFoundException {
        g(context, i16, i17, z16, str, z17 ? m90.e.APP_BRAND : m90.e.OTHER, null);
    }

    public static Pair i(Context context, String str, boolean z16, boolean z17, m90.f fVar) throws Resources.NotFoundException {
        m90.g gVarJ = j(context, str, z16, z17 ? m90.e.APP_BRAND : m90.e.OTHER, fVar);
        return new Pair(Integer.valueOf(gVarJ.f303613a), Integer.valueOf(gVarJ.f303614b));
    }

    public static m90.g j(Context context, String str, boolean z16, m90.e eVar, m90.f fVar) throws Resources.NotFoundException {
        Object[] objArr;
        int i16;
        boolean z17 = eVar == m90.e.APP_BRAND;
        nq3.i iVar = nq3.i.f313342b;
        int iA = iVar.a();
        boolean zB = iVar.b();
        AndroidShortCutPermissionCompactStruct androidShortCutPermissionCompactStruct = new AndroidShortCutPermissionCompactStruct();
        androidShortCutPermissionCompactStruct.f52424d = z17 ? 1L : 0L;
        androidShortCutPermissionCompactStruct.f52425e = androidShortCutPermissionCompactStruct.b("AppId", str, true);
        androidShortCutPermissionCompactStruct.f52426f = iA;
        androidShortCutPermissionCompactStruct.f52427g = zB ? 1 : 0;
        androidShortCutPermissionCompactStruct.k();
        r1 r1Var = new r1(context);
        Resources resources = context.getResources();
        int i17 = -1;
        if (iA == -1) {
            r1Var.f198587a.f198396b.f198321e = resources.getString(R.string.j4n);
            String string = resources.getString(R.string.j4p);
            String string2 = resources.getString(R.string.j4m);
            r1Var.t(string);
            if (zB) {
                LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.d8, (ViewGroup) null);
                TextView textView = (TextView) linearLayout.findViewById(R.id.s5);
                TextView textView2 = (TextView) linearLayout.findViewById(R.id.hro);
                textView.setText(string2);
                textView2.setText(R.string.j4k);
                r1Var.d(linearLayout);
                r1Var.m(R.string.j4j);
                r1Var.j(resources.getString(R.string.ig));
                i17 = 2;
                textView2.setOnClickListener(new j(context, 2, str, eVar));
                objArr = null;
                r1Var.u(new k(iVar, context, z17, 2, str, r1Var, fVar));
                i16 = i17;
            } else {
                objArr = null;
                r1Var.g(string2);
                r1Var.m(R.string.j4k);
                r1Var.j(resources.getString(R.string.ig));
                r1Var.u(new l(context, 4, str, eVar, r1Var, z17, fVar));
                i16 = 4;
            }
        } else if (iA == 1) {
            String string3 = resources.getString(R.string.j4o);
            String string4 = resources.getString(R.string.j4l);
            r1Var.j(resources.getString(R.string.sg));
            r1Var.t(string3);
            if (zB) {
                LinearLayout linearLayout2 = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.d8, (ViewGroup) null);
                TextView textView3 = (TextView) linearLayout2.findViewById(R.id.s5);
                TextView textView4 = (TextView) linearLayout2.findViewById(R.id.hro);
                textView3.setText(string4);
                textView4.setText(R.string.j4k);
                r1Var.d(linearLayout2);
                r1Var.m(R.string.j4j);
                i16 = 1;
                textView4.setOnClickListener(new m(context, 1, str, eVar));
                objArr = null;
                r1Var.c(new n(r1Var, 1, str, z17), new o(iVar, context, z17, 1, str));
            } else {
                objArr = null;
                r1Var.g(string4);
                r1Var.m(R.string.j4k);
                r1Var.j(resources.getString(R.string.sg));
                i16 = 3;
                r1Var.c(new e(r1Var, 3, str, z17), new f(context, 3, str, eVar));
            }
        } else {
            objArr = null;
            i16 = i17;
        }
        if (iA == 0 || z16) {
            return new m90.g(iA, i16, r1Var.f198589c);
        }
        r1Var.o();
        if (z17) {
            g0.INSTANCE.c(15788, Integer.valueOf(i16), 0, str);
        }
        m2.j("MicroMsg.ShortcutUtil", "permissionJumpStatus = " + i16, objArr);
        return new m90.g(iA, i16, r1Var.f198589c);
    }
}
