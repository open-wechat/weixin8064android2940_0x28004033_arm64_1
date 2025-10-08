package fx1;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.LauncherUI;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import rg0.j1;
import wq4.sm3;

/* loaded from: classes14.dex */
public abstract class b {
    public static Pair a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return Pair.create(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    public static sm3 b(String str) {
        List listF = dy1.b.f(str);
        if (listF == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) listF;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (sm3) arrayList.get(arrayList.size() - 1);
    }

    public static String c() {
        try {
            if (!j1.a()) {
                return "";
            }
            StringBuilder sb6 = new StringBuilder("getFinderContextId USERINFO_FINDER_CONTEXT_ID_STRING:");
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_CONTEXT_ID_STRING;
            sb6.append((String) r2VarD.m(y2Var, ""));
            m2.j("HABBYGE-MALI.HellhoundUtil", sb6.toString(), null);
            return (String) j1.u().d().m(y2Var, "");
        } catch (Exception unused) {
            return "";
        }
    }

    public static String d() {
        try {
            return !j1.a() ? "" : (String) j1.u().d().m(y2.USERINFO_FINDER_ALL_CLICK_TAB_CONTEXT_ID_STRING, "");
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellhoundUtil", e16, "getFinderCurTabContextId crash: %s", e16.getMessage());
            return "";
        }
    }

    public static String e() {
        try {
            return !j1.a() ? "" : (String) j1.u().d().m(y2.USERINFO_FINDER_TAB_CLICK_TAB_CONTEXT_ID_STRING, "");
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.HellhoundUtil", e16, "getFinderReportTabContextId crash: %s", e16.getMessage());
            return "";
        }
    }

    public static Fragment f(String str) {
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivityG = g();
        List<Fragment> fragments = (fragmentActivityG == null || (supportFragmentManager = fragmentActivityG.getSupportFragmentManager()) == null) ? null : supportFragmentManager.getFragments();
        if (fragments != null) {
            for (Fragment fragment : fragments) {
                if (fragment != null && fragment.getClass().getSimpleName().equals(str)) {
                    return fragment;
                }
            }
        }
        return null;
    }

    public static FragmentActivity g() {
        try {
            ArrayList arrayList = LauncherUI.f185233z;
            Method declaredMethod = LauncherUI.class.getDeclaredMethod("getInstance", new Class[0]);
            declaredMethod.setAccessible(true);
            return (FragmentActivity) declaredMethod.invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strReplace = str.replace("/", ".");
        int iLastIndexOf = strReplace.lastIndexOf(".");
        return (iLastIndexOf < 0 || iLastIndexOf >= strReplace.length() + (-1)) ? strReplace : strReplace.substring(iLastIndexOf + 1);
    }

    public static int i() {
        int iM = qy1.d.g().m();
        if (iM == 0) {
            return 0;
        }
        return iM;
    }

    public static Pair j(View view) {
        return Pair.create(Float.valueOf(Math.max(view.getMeasuredWidth(), view.getWidth())), Float.valueOf(Math.max(view.getMeasuredHeight(), view.getHeight())));
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches("^(AppBrandUI)[0-9]*$", str);
    }

    public static boolean l(String str) {
        String str2 = com.tencent.mm.plugin.expt.hellhound.ext.session.config.c.f94240c;
        return k(str) && ("143".equals(str2) || "155".equals(str2));
    }

    public static boolean m(String str) {
        return "com.tencent.mm.ui.LauncherUI".equals(str);
    }

    public static boolean n(String str) {
        if (str == null) {
            return false;
        }
        return str.contains(".") ? "com.tencent.mm.ui.conversation.MainUI".equals(str) || "com.tencent.mm.ui.contact.AddressUI.AddressUIFragment".equals(str) || "com.tencent.mm.ui.contact.address.MvvmAddressUIFragment".equals(str) || "com.tencent.mm.ui.FindMoreFriendsUI".equals(str) || "com.tencent.mm.ui.MoreTabUI".equals(str) || "com.tencent.mm.ui.chatting.ChattingUIFragment".equals(str) : "MainUI".equals(str) || "AddressUIFragment".equals(str) || "MvvmAddressUIFragment".equals(str) || "FindMoreFriendsUI".equals(str) || "MoreTabUI".equals(str) || "ChattingUIFragment".equals(str);
    }

    public static boolean o() {
        Context context = a3.f181960a;
        String str = ((vg0.c) j1.p().a()).f381488a;
        if (str == null) {
            return false;
        }
        return context.getPackageName().equals(str);
    }

    public static boolean p(String str) {
        if (str == null) {
            return false;
        }
        return str.contains(".") ? "com.tencent.mm.ui.conversation.MainUI".equals(str) || "com.tencent.mm.ui.contact.AddressUI.AddressUIFragment".equals(str) || "com.tencent.mm.ui.contact.address.MvvmAddressUIFragment".equals(str) || "com.tencent.mm.ui.FindMoreFriendsUI".equals(str) || "com.tencent.mm.ui.MoreTabUI".equals(str) : "MainUI".equals(str) || "AddressUIFragment".equals(str) || "MvvmAddressUIFragment".equals(str) || "FindMoreFriendsUI".equals(str) || "MoreTabUI".equals(str);
    }

    public static boolean q(String str) {
        return (str == null || "".equals(str.trim()) || !str.matches("^[0-9]*$")) ? false : true;
    }

    public static boolean r(String str) {
        return "com.tencent.mm.app.WeChatSplashActivity".equals(str);
    }

    public static String s(long j16) {
        return new BigInteger(Long.toBinaryString(j16), 2).toString();
    }

    public static String t(int i16) {
        if (i16 == -1) {
            return "-1";
        }
        return "0x" + Integer.toHexString(i16);
    }
}
