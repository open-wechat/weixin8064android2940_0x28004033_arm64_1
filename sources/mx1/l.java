package mx1;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.LauncherUI;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class l {
    public static Fragment a(int i16, List list, FragmentActivity fragmentActivity) throws NoSuchMethodException, SecurityException {
        Fragment fragmentB;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (i16 >= 0 && i16 < size) {
                if (i16 == 0) {
                    fragmentB = b("com.tencent.mm.ui.conversation.MainUI", list);
                } else if (i16 != 1) {
                    fragmentB = i16 != 2 ? i16 != 3 ? i16 != 4 ? null : b("com.tencent.mm.ui.chatting.ChattingUIFragment", list) : b("com.tencent.mm.ui.MoreTabUI", list) : b("com.tencent.mm.ui.FindMoreFriendsUI", list);
                } else {
                    fragmentB = b("com.tencent.mm.ui.contact.address.MvvmAddressUIFragment", list);
                    if (fragmentB == null) {
                        fragmentB = b("com.tencent.mm.ui.contact.AddressUI.AddressUIFragment", list);
                    }
                }
                if (fragmentB != null) {
                    m2.j("HABBYGE-MALI.FragmentUtil", "_getFragmentByIndex: " + fragmentB.getClass().getCanonicalName(), null);
                    return fragmentB;
                }
                try {
                    Fragment fragment = (Fragment) list.get(i16);
                    m2.j("HABBYGE-MALI.FragmentUtil", "getCurFragmentOfLauncherUI-1: " + fragment.getClass().getCanonicalName(), null);
                    return fragment;
                } catch (Exception unused) {
                    Fragment fragmentC = c(fragmentActivity);
                    m2.j("HABBYGE-MALI.FragmentUtil", "getCurFragmentOfLauncherUI-2:" + fragmentC.getClass().getCanonicalName(), null);
                    return fragmentC;
                }
            }
        }
        return null;
    }

    public static Fragment b(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && str.equals(fragment.getClass().getCanonicalName())) {
                return fragment;
            }
        }
        return null;
    }

    public static Fragment c(FragmentActivity fragmentActivity) throws NoSuchMethodException, SecurityException {
        Fragment fragment;
        Boolean bool;
        Fragment fragment2 = null;
        if (fragmentActivity == null) {
            return null;
        }
        try {
            Method declaredMethod = fragmentActivity.getClass().getDeclaredMethod("getCurrentFragmet", new Class[0]);
            declaredMethod.setAccessible(true);
            fragment = (Fragment) declaredMethod.invoke(fragmentActivity, new Object[0]);
            m2.j("HABBYGE-MALI.FragmentUtil", "getCurFragment, 1: " + fragment.getClass().getCanonicalName(), null);
        } catch (Exception unused) {
            fragment = null;
        }
        if (fragment != null) {
            return fragment;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        if (supportFragmentManager == null) {
            m2.e("HABBYGE-MALI.FragmentUtil", "getCurFragment, FragmentManager: NULL", null);
            return null;
        }
        List<Fragment> fragments = supportFragmentManager.getFragments();
        if (fragments == null) {
            m2.e("HABBYGE-MALI.FragmentUtil", "_getCurrentFragmentFromSystem, fragmentList NULL", null);
        } else {
            m2.j("HABBYGE-MALI.FragmentUtil", "_getCurrentFragmentFromSystem, fragmentList: " + fragments.size(), null);
            Iterator<Fragment> it = fragments.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Fragment next = it.next();
                if (next != null && next.isAdded()) {
                    try {
                        Method declaredMethod2 = Fragment.class.getDeclaredMethod("isMenuVisible", new Class[0]);
                        declaredMethod2.setAccessible(true);
                        bool = (Boolean) declaredMethod2.invoke(next, new Object[0]);
                    } catch (Throwable th6) {
                        m2.n("HABBYGE-MALI.FragmentUtil", th6, "isMenuVisible", new Object[0]);
                        bool = Boolean.FALSE;
                    }
                    if (bool.booleanValue()) {
                        m2.j("HABBYGE-MALI.FragmentUtil", "_getCurrentFragmentFromSystem: " + next.getClass().getCanonicalName(), null);
                        fragment2 = next;
                        break;
                    }
                }
            }
        }
        return fragment2;
    }

    public static Fragment d(Activity activity) {
        if (activity == null) {
            return null;
        }
        return e(activity.getClass().getCanonicalName());
    }

    public static Fragment e(String str) {
        if (str == null || !fx1.b.m(str)) {
            return null;
        }
        try {
            ArrayList arrayList = LauncherUI.f185233z;
            Method declaredMethod = LauncherUI.class.getDeclaredMethod("getCurrentTabIndex", new Class[0]);
            declaredMethod.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod.invoke(null, new Object[0])).intValue();
            m2.j("HABBYGE-MALI.FragmentUtil", "getCurFragmentOfLauncherUI, index: " + iIntValue, null);
            FragmentActivity fragmentActivityG = fx1.b.g();
            if (fragmentActivityG == null) {
                return null;
            }
            if (iIntValue <= 0) {
                return c(fragmentActivityG);
            }
            List<Fragment> fragments = fragmentActivityG.getSupportFragmentManager().getFragments();
            if (fragments != null) {
                return a(iIntValue, fragments, fragmentActivityG);
            }
            m2.e("HABBYGE-MALI.FragmentUtil", "getCurFragmentOfLauncherUI, fragmentList NULL", null);
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Fragment f(FragmentActivity fragmentActivity, String str) {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        if (fragmentActivity == null || str == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return null;
        }
        for (Fragment fragment : fragments) {
            if (fragment != null && str.equals(fragment.getClass().getCanonicalName())) {
                return fragment;
            }
        }
        return null;
    }
}
