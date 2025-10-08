package com.tencent.mm.booter.notification;

import android.app.Notification;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.oj;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import nt0.e2;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class h0 {

    /* renamed from: a */
    public static boolean f60578a = true;

    /* renamed from: b */
    public static boolean f60579b = true;

    /* renamed from: c */
    public static boolean f60580c = false;

    /* renamed from: d */
    public static boolean f60581d = true;

    /* renamed from: e */
    public static boolean f60582e = true;

    /* renamed from: f */
    public static boolean f60583f = false;

    /* renamed from: g */
    public static int f60584g = -1;

    /* renamed from: h */
    public static final Uri f60585h = Uri.parse("content://com.meizu.flyme.launcher.app_extras/badge_extras");

    /* renamed from: i */
    public static final Uri f60586i = Uri.parse("content://com.zte.mifavor.launcher.unreadbadge");

    /* renamed from: j */
    public static final ComponentName f60587j = new ComponentName(a3.f181961b, LauncherUI.class.getName());

    /* renamed from: k */
    public static boolean f60588k = true;

    /* renamed from: l */
    public static final Uri f60589l = Uri.parse("content://com.android.badge/badge");

    public static int a(Notification notification, ql.z zVar) throws IllegalAccessException, NoSuchFieldException, InstantiationException, SecurityException, IllegalArgumentException {
        if (notification == null || !f60578a) {
            return 0;
        }
        int iC = zVar == null ? 0 : zVar.c() - pl.f.f328105a.e();
        try {
            Object objNewInstance = Class.forName("android.app.MiuiNotification").newInstance();
            Field declaredField = objNewInstance.getClass().getDeclaredField("messageCount");
            declaredField.setAccessible(true);
            declaredField.set(objNewInstance, Integer.valueOf(iC));
            notification.getClass().getField("extraNotification").set(notification, objNewInstance);
            m2.j("MicroMsg.BusinessNotification", "miuiNotification: %d", Integer.valueOf(iC));
        } catch (ClassNotFoundException unused) {
            f60578a = false;
        } catch (IllegalAccessException unused2) {
            f60578a = false;
        } catch (IllegalArgumentException unused3) {
            f60578a = false;
        } catch (InstantiationException unused4) {
            f60578a = false;
        } catch (NoSuchFieldException unused5) {
            f60578a = false;
        } catch (Exception unused6) {
            f60578a = false;
        }
        return iC;
    }

    public static void b(String str, int i16) {
        Context context = a3.f181960a;
        if (context == null) {
            m2.n("MicroMsg.BusinessNotification", null, "normal badge context is null", new Object[0]);
            return;
        }
        if (i16 < 0) {
            i16 = ho.l.b();
        }
        ot4.d.f322362a.a(new g0(context, str, i16), "normalNotification", false);
    }

    public static void c(boolean z16) {
        Context context;
        ContentResolver contentResolver;
        if (!f60588k || (context = a3.f181960a) == null || (contentResolver = context.getContentResolver()) == null) {
            return;
        }
        try {
            m2.j("MicroMsg.BusinessNotification", "sync all user badge", null);
            Bundle bundleCall = contentResolver.call(f60589l, "getShortcutList", (String) null, (Bundle) null);
            if (bundleCall == null) {
                m2.j("MicroMsg.BusinessNotification", "getShortcutList return null", null);
                return;
            }
            String string = bundleCall.getString("shortcut_list");
            if (string != null) {
                JSONArray jSONArray = new JSONArray(string);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    String string2 = ((JSONObject) jSONArray.get(i16)).getString("app_shortcut_custom_id");
                    if (string2 != null && !string2.equalsIgnoreCase("null")) {
                        String strG = qi1.c.g(string2);
                        e(strG, z16 ? 0 : e2.d(strG, null));
                    }
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BusinessNotification", e16, "sync all user badge: no support getShortcutList", new Object[0]);
        }
    }

    public static void d(int i16) {
        boolean z16;
        boolean z17;
        boolean z18;
        if (a3.f181960a != null) {
            if (f60583f) {
                z17 = f60582e;
            } else {
                f60583f = true;
                if (Build.BRAND.equals("samsung")) {
                    f60582e = true;
                    z17 = true;
                } else {
                    f60582e = false;
                    z17 = false;
                }
            }
            if (z17) {
                Context context = a3.f181960a;
                int iB = i16 == -1 ? ho.l.b() : i16;
                if (context != null) {
                    if (f60583f) {
                        z18 = f60582e;
                    } else {
                        f60583f = true;
                        if (Build.BRAND.equals("samsung")) {
                            f60582e = true;
                            z18 = true;
                        } else {
                            f60582e = false;
                            z18 = false;
                        }
                    }
                    if (z18 && f60584g != iB) {
                        f60584g = iB;
                        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
                        intent.putExtra("badge_count", iB);
                        intent.putExtra("badge_count_package_name", a3.f181961b);
                        intent.putExtra("badge_count_class_name", LauncherUI.class.getName());
                        m2.j("MicroMsg.BusinessNotification", "samsungNotification: %d, %s", Integer.valueOf(iB), Build.BRAND);
                        context.sendBroadcast(intent);
                    }
                }
            }
        }
        if (f60581d && -1 != i16) {
            ot4.d.b(new f0(i16), "huaweiNotification");
        }
        if (f60580c) {
            z16 = f60579b;
        } else {
            f60580c = true;
            String str = Build.BRAND;
            if (str.equals("vivo") || str.equals("iQOO") || str.equals("JOVI")) {
                f60579b = true;
                z16 = true;
            } else {
                f60579b = false;
                z16 = false;
            }
        }
        if (z16 && -1 != i16) {
            try {
                Intent intent2 = new Intent("launcher.action.CHANGE_APPLICATION_NOTIFICATION_NUM");
                intent2.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, a3.f181961b);
                intent2.putExtra("className", LauncherUI.class.getName());
                intent2.putExtra("notificationNum", i16);
                a3.f181960a.sendBroadcast(intent2);
                m2.j("MicroMsg.BusinessNotification", "vivo badge: %d", Integer.valueOf(i16));
            } catch (Exception e16) {
                f60579b = false;
                m2.n("MicroMsg.BusinessNotification", e16, "", new Object[0]);
            }
        }
        if (oj.V()) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("package", a3.f181961b);
                bundle.putString("class", LauncherUI.class.getName());
                bundle.putInt("badge_number", i16);
                a3.f181960a.getContentResolver().call(f60585h, "change_badge", (String) null, bundle);
                m2.j("MicroMsg.BusinessNotification", "meizuNotification %s , totalUnreadMsg:%s", Boolean.valueOf(oj.V()), Integer.valueOf(i16));
            } catch (Exception e17) {
                m2.e("MicroMsg.BusinessNotification", "meizu executeBadge exception: " + e17, null);
            }
        }
        if (eo.e0.f222305q == null) {
            String str2 = eo.e0.f222289a;
            eo.e0.f222305q = (str2.contains("zte") || str2.contains("nubia") || str2.contains("vertu") || str2.contains("leia inc")) ? Boolean.TRUE : Boolean.FALSE;
        }
        if (eo.e0.f222305q.booleanValue() && Build.VERSION.SDK_INT >= 30) {
            try {
                Bundle bundle2 = new Bundle();
                bundle2.putString("app_badge_pkg_name", a3.f181961b);
                ComponentName componentName = f60587j;
                bundle2.putString("app_badge_component_name", componentName.flattenToString());
                bundle2.putInt("app_badge_count", i16);
                bundle2.putInt("uid", Process.myUid());
                a3.f181960a.getContentResolver().call(f60586i, "setAppUnreadCount", (String) null, bundle2);
                m2.j("MicroMsg.BusinessNotification", "zteNotification , totalUnreadMsg:%s", componentName.flattenToString(), Integer.valueOf(i16));
                f60588k = false;
            } catch (Exception e18) {
                m2.e("MicroMsg.BusinessNotification", "zte executeBadge exception: " + e18, null);
            }
        }
        b(null, i16);
    }

    public static void e(String str, int i16) {
        if (x8.K0(str)) {
            m2.n("MicroMsg.BusinessNotification", null, "syncUserBadge username is null", new Object[0]);
            return;
        }
        String strE = qi1.c.e(str);
        if (x8.K0(strE)) {
            return;
        }
        b(strE, i16);
    }
}
