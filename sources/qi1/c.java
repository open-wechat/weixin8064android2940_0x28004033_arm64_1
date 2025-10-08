package qi1;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Process;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.network.u2;
import com.tencent.mm.plugin.base.model.ShortcutBroadCastReceiver;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.r1;
import eo.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.b2;
import nt0.w1;
import nt0.x1;
import p53.u0;
import r53.i3;
import rg0.j1;
import tw4.e1;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a */
    public static final String f337244a = a3.f181961b;

    /* renamed from: b */
    public static final char[] f337245b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void a(Context context, Intent intent, String str, String str2, boolean z16) {
        b(context, intent, str, str2, z16, null);
    }

    public static void b(Context context, Intent intent, String str, String str2, boolean z16, Class cls) {
        String stringExtra;
        boolean z17;
        Bitmap bitmap;
        String str3;
        boolean z18;
        boolean z19;
        String str4;
        if (context == null) {
            m2.e("MicroMsg.ShortcutManager", "context is null", null);
            return;
        }
        if (intent == null) {
            m2.e("MicroMsg.ShortcutManager", "intent is null", null);
            return;
        }
        boolean z26 = true;
        boolean z27 = false;
        if (Build.VERSION.SDK_INT < 26) {
            context.sendBroadcast(intent);
            m(context, true, z16);
        } else {
            ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
            if (shortcutManager == null) {
                m2.e("MicroMsg.ShortcutManager", "shortcut manager is null", null);
            } else if (!shortcutManager.isRequestPinShortcutSupported()) {
                m2.e("MicroMsg.ShortcutManager", "not support pin shortcuts", null);
            } else if (intent.getBooleanExtra("is_main_shortcut", false)) {
                m2.j("MicroMsg.ShortcutManager", "main icon, do not create shortcut", null);
            } else {
                Intent intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
                if (intent2 == null) {
                    m2.e("MicroMsg.ShortcutManager", "shortcut intent is null", null);
                } else {
                    String stringExtra2 = x8.K0(str) ? intent2.getStringExtra("app_shortcut_custom_id") : str;
                    if (x8.K0(stringExtra2)) {
                        m2.j("MicroMsg.ShortcutManager", "shortcutId is null, then use short name as shortcutId", null);
                        stringExtra = intent.getStringExtra("android.intent.extra.shortcut.NAME");
                        z17 = true;
                    } else {
                        stringExtra = stringExtra2;
                        z17 = false;
                    }
                    m2.j("MicroMsg.ShortcutManager", "shortcutId: %s", stringExtra);
                    String stringExtra3 = intent.getStringExtra("android.intent.extra.shortcut.NAME");
                    Intent.ShortcutIconResource shortcutIconResource = (Intent.ShortcutIconResource) intent.getParcelableExtra("android.intent.extra.shortcut.ICON_RESOURCE");
                    if (shortcutIconResource != null) {
                        m2.j("MicroMsg.ShortcutManager", "icon resource name: %s, %s", shortcutIconResource.resourceName, shortcutIconResource.packageName);
                    }
                    Bitmap bitmap2 = (Bitmap) intent.getParcelableExtra("android.intent.extra.shortcut.ICON");
                    if (bitmap2 == null) {
                        m2.j("MicroMsg.ShortcutManager", "extra_shortcut_icon is null, use icon resource id", null);
                        int intExtra = intent.getIntExtra("shortcut_icon_resource_id", -1);
                        if (intExtra == -1) {
                            m2.e("MicroMsg.ShortcutManager", "icon resource id is null", null);
                        } else {
                            Resources resources = context.getResources();
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(Integer.valueOf(intExtra));
                            arrayList.add(resources);
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/base/model/ShortcutManager", "addShortcutAboveAndroidO", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/base/model/ShortcutManager", "addShortcutAboveAndroidO", "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                            bitmap = bitmapDecodeResource;
                        }
                    } else {
                        bitmap = bitmap2;
                    }
                    if (bitmap == null) {
                        m2.e("MicroMsg.ShortcutManager", "icon bitmap is null", null);
                    } else {
                        boolean booleanExtra = intent.getBooleanExtra("shortcut_is_adaptive_icon", false);
                        String str5 = stringExtra3;
                        String str6 = stringExtra;
                        ShortcutInfo shortcutInfoD = d(context, stringExtra, intent, intent2, booleanExtra, bitmap);
                        boolean booleanExtra2 = intent.getBooleanExtra("duplicate", false);
                        m2.j("MicroMsg.ShortcutManager", "add shortcut above android o, duplicate: %b", Boolean.valueOf(booleanExtra2));
                        if (booleanExtra2) {
                            shortcutManager.requestPinShortcut(shortcutInfoD, null);
                            m(context, true, z16);
                        } else {
                            List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= pinnedShortcuts.size()) {
                                    str3 = str5;
                                    z18 = false;
                                    z19 = false;
                                    break;
                                }
                                ShortcutInfo shortcutInfo = pinnedShortcuts.get(i16);
                                if (!z17) {
                                    str3 = str5;
                                    if (shortcutInfo != null && shortcutInfo.getId().equals(str2)) {
                                        z18 = true;
                                        z19 = true;
                                        break;
                                    }
                                    if (shortcutInfo != null) {
                                        str4 = str6;
                                        if (shortcutInfo.getId().equals(str4)) {
                                            z19 = true;
                                            z18 = false;
                                            break;
                                        }
                                    } else {
                                        str4 = str6;
                                    }
                                    i16++;
                                    str5 = str3;
                                    str6 = str4;
                                    z27 = false;
                                } else {
                                    if (shortcutInfo != null && shortcutInfo.getShortLabel() != null) {
                                        str3 = str5;
                                        if (shortcutInfo.getShortLabel().equals(str3)) {
                                            z19 = true;
                                            z18 = z27;
                                            break;
                                        }
                                    } else {
                                        str3 = str5;
                                    }
                                    str4 = str6;
                                    i16++;
                                    str5 = str3;
                                    str6 = str4;
                                    z27 = false;
                                }
                            }
                            m2.j("MicroMsg.ShortcutManager", "shortcut exist: %b, shortcutName: %s", Boolean.valueOf(z19), str3);
                            if (z18) {
                                shortcutInfoD = d(context, str2, intent, intent2, booleanExtra, bitmap);
                            }
                            if (z19) {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(shortcutInfoD);
                                m2.j("MicroMsg.ShortcutManager", "update shortcuts result: %b", Boolean.valueOf(shortcutManager.updateShortcuts(arrayList2)));
                                m(context, true, z16);
                            } else if (z16) {
                                k(shortcutInfoD, shortcutManager, context, null);
                            } else if (cls != null) {
                                k(shortcutInfoD, shortcutManager, context, cls);
                            } else {
                                shortcutManager.requestPinShortcut(shortcutInfoD, null);
                            }
                        }
                    }
                }
            }
            z26 = false;
        }
        if (z26 || !z16) {
            return;
        }
        m(context, false, z16);
    }

    public static boolean c(Context context, String str, boolean z16) {
        Intent intentF = f(context, str, true, w1.s());
        Intent intent = (Intent) intentF.getParcelableExtra("android.intent.extra.shortcut.INTENT");
        if (intent == null) {
            return false;
        }
        a(context, intentF, intent.getStringExtra("app_shortcut_custom_id"), null, z16);
        return true;
    }

    public static ShortcutInfo d(Context context, String str, Intent intent, Intent intent2, boolean z16, Bitmap bitmap) {
        ShortcutInfo.Builder intent3 = new ShortcutInfo.Builder(context, str).setShortLabel(intent.getStringExtra("android.intent.extra.shortcut.NAME")).setLongLabel(intent.getStringExtra("android.intent.extra.shortcut.NAME")).setIntent(intent2);
        if (z16) {
            intent3.setIcon(Icon.createWithBitmap(bitmap));
        } else {
            intent3.setIcon(Icon.createWithAdaptiveBitmap(bitmap));
        }
        return intent3.build();
    }

    public static String e(String str) {
        String strH;
        if (str != null && str.length() > 0) {
            String strV = x8.V(a3.f181960a, Process.myPid());
            String str2 = a3.f181961b;
            if (str2.equals(strV) && !j1.b().m()) {
                return null;
            }
            m2.j("MicroMsg.ShortcutManager", "process name: %s", strV);
            try {
                if (str2.equals(strV)) {
                    strH = h(str, "" + j1.b().h());
                } else {
                    strH = h(str, "" + u2.c().f67861n.f67779n);
                }
                if (x8.K0(strH)) {
                    return null;
                }
                return "shortcut_" + o(strH.getBytes());
            } catch (Exception e16) {
                m2.n("MicroMsg.ShortcutManager", null, "exception: %s", e16.getMessage());
            }
        }
        return null;
    }

    public static Intent f(Context context, String str, boolean z16, String str2) {
        Bitmap bitmapCreateScaledBitmap;
        if (str == null || context == null) {
            m2.e("MicroMsg.ShortcutManager", "getIntent, wrong parameters", null);
            return null;
        }
        int i16 = (int) (context.getResources().getDisplayMetrics().density * 48.0f);
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA == null) {
            m2.e("MicroMsg.ShortcutManager", "getScaledBitmap fail, bmp is null", null);
            bitmapA = x.X(R.drawable.bhm);
        }
        if (bitmapA == null) {
            m2.e("MicroMsg.ShortcutManager", "use default avatar, bmp is null", null);
            bitmapCreateScaledBitmap = null;
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA, i16, i16, false);
        }
        if (bitmapCreateScaledBitmap == null) {
            m2.e("MicroMsg.ShortcutManager", "no bmp", null);
            return null;
        }
        int i17 = 1;
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
            m2.e("MicroMsg.ShortcutManager", "no such user", null);
            return null;
        }
        String strE = e(str);
        m2.j("MicroMsg.ShortcutManager", "encryptShortcutUser: %s", strE);
        if (x8.K0(strE)) {
            return null;
        }
        Intent intent = new Intent("com.tencent.mm.action.BIZSHORTCUT");
        intent.putExtra("LauncherUI.Shortcut.Username", strE);
        intent.putExtra("LauncherUI.From.Biz.Shortcut", true);
        intent.putExtra("app_shortcut_custom_id", strE);
        intent.setPackage(context.getPackageName());
        intent.addFlags(67108864);
        Intent intent2 = new Intent(z16 ? "com.android.launcher.action.INSTALL_SHORTCUT" : "com.android.launcher.action.UNINSTALL_SHORTCUT");
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        intent2.putExtra("android.intent.extra.shortcut.NAME", x1.a(d3VarN, str));
        intent2.putExtra("duplicate", false);
        intent2.putExtra("android.intent.extra.shortcut.INTENT", intent);
        intent2.putExtra("android.intent.extra.shortcut.ICON", bitmapCreateScaledBitmap);
        intent2.putExtra("shortcut_is_adaptive_icon", true);
        intent2.putExtra("com.tencent.qlauncher.extra.EXTRA_PUSH_ITEM_SOURCE_KEY", f337244a);
        intent2.putExtra("com.tencent.qlauncher.extra.EXTRA_PUSH_ITEM_OWNER_ID", e(str2));
        intent2.putExtra("com.tencent.qlauncher.extra.EXTRA_PUSH_ITEM_UNIQUE_ID", strE);
        if (d3VarN.o2()) {
            i17 = 2;
        } else if (b2.S(d3VarN.h1())) {
            i17 = 0;
        }
        intent2.putExtra("com.tencent.qlauncher.extra.EXTRA_PUSH_ITEM_TYPE", i17);
        intent2.putExtra("com.tencent.qlauncher.extra.EXTRA_PUSH_ITEM_CONTAINER", 0);
        return intent2;
    }

    public static String g(String str) {
        int iH;
        if (str != null && str.length() > 0) {
            String strV = x8.V(a3.f181960a, Process.myPid());
            String str2 = a3.f181961b;
            m2.j("MicroMsg.ShortcutManager", "process name: %s", strV);
            try {
                if (!str2.equals(strV)) {
                    iH = u2.c().f67861n.f67779n;
                } else {
                    if (!j1.b().m()) {
                        return null;
                    }
                    iH = j1.b().h();
                }
                if (!str.startsWith("shortcut_")) {
                    return str;
                }
                return h(new String(n(str.substring(9))), "" + iH);
            } catch (Exception e16) {
                m2.n("MicroMsg.ShortcutManager", null, "exception: %s", e16.getMessage());
            }
        }
        return null;
    }

    public static String h(String str, String str2) {
        try {
            int[] iArr = new int[256];
            byte[] bArr = new byte[256];
            for (int i16 = 0; i16 < 256; i16++) {
                iArr[i16] = i16;
            }
            for (short s16 = 0; s16 < 256; s16 = (short) (s16 + 1)) {
                bArr[s16] = (byte) str2.charAt(s16 % str2.length());
            }
            int i17 = 0;
            for (int i18 = 0; i18 < 255; i18++) {
                int i19 = iArr[i18];
                i17 = ((i17 + i19) + bArr[i18]) % 256;
                iArr[i18] = iArr[i17];
                iArr[i17] = i19;
            }
            char[] charArray = str.toCharArray();
            char[] cArr = new char[charArray.length];
            int i26 = 0;
            int i27 = 0;
            for (short s17 = 0; s17 < charArray.length; s17 = (short) (s17 + 1)) {
                i26 = (i26 + 1) % 256;
                int i28 = iArr[i26];
                i27 = (i27 + i28) % 256;
                iArr[i26] = iArr[i27];
                iArr[i27] = i28;
                cArr[s17] = (char) (((char) iArr[(iArr[i26] + (i28 % 256)) % 256]) ^ charArray[s17]);
            }
            return new String(cArr);
        } catch (Exception e16) {
            m2.e("MicroMsg.ShortcutManager", "Exception in rc4, %s", e16.getMessage());
            m2.n("MicroMsg.ShortcutManager", e16, "", new Object[0]);
            return null;
        }
    }

    public static boolean i(Context context, Intent intent) {
        if (context == null) {
            m2.e("MicroMsg.ShortcutManager", "context is null", null);
            return false;
        }
        if (intent == null) {
            m2.e("MicroMsg.ShortcutManager", "intent is null", null);
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            context.sendBroadcast(intent);
        }
        return true;
    }

    public static boolean j(Context context, String str) {
        i(context, f(context, str, false, w1.s()));
        return true;
    }

    public static void k(ShortcutInfo shortcutInfo, ShortcutManager shortcutManager, Context context, Class cls) {
        Intent intentCreateShortcutResultIntent = shortcutManager.createShortcutResultIntent(shortcutInfo);
        if (cls != null) {
            intentCreateShortcutResultIntent.setClass(context, cls);
        } else {
            intentCreateShortcutResultIntent.setClass(context, ShortcutBroadCastReceiver.class);
        }
        shortcutManager.requestPinShortcut(shortcutInfo, PendingIntent.getBroadcast(context, 0, intentCreateShortcutResultIntent, g0.a(134217728)).getIntentSender());
    }

    public static void l(Activity activity) {
        if (a3.f181960a.getSharedPreferences(a3.e(), 0).getBoolean("no_more_show_add_short_cut_dialog", false)) {
            return;
        }
        r1 r1Var = new r1(activity);
        r1Var.f198587a.f198396b.f198321e = activity.getString(R.string.j4n);
        String string = activity.getString(R.string.j4p);
        String string2 = activity.getString(R.string.j4m);
        r1Var.t(string);
        r1Var.g(string2);
        r1Var.m(R.string.vj);
        r1Var.u(new b(r1Var, activity));
        r1Var.o();
    }

    public static void m(Context context, boolean z16, boolean z17) {
        if (z17) {
            e1.S(context, context.getString(z16 ? R.string.i8 : R.string.i7));
        }
    }

    public static final byte[] n(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 * 2;
            bArr[i16] = (byte) Integer.parseInt(str.substring(i17, i17 + 2), 16);
        }
        return bArr;
    }

    public static String o(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(bArr.length * 2);
        for (int i16 = 0; i16 < bArr.length; i16++) {
            char[] cArr = f337245b;
            sb6.append(cArr[(bArr[i16] & 240) >>> 4]);
            sb6.append(cArr[bArr[i16] & 15]);
        }
        return sb6.toString();
    }
}
