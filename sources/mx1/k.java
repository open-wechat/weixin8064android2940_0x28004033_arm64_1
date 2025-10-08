package mx1;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MoreTabUI;
import iw1.h0;
import iw1.j0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.a2;
import wq4.q96;
import wq4.xv2;
import wq4.yv2;

/* loaded from: classes14.dex */
public final class k implements fx1.e, fx1.d {

    /* renamed from: b, reason: collision with root package name */
    public h0 f307494b;

    /* renamed from: e, reason: collision with root package name */
    public final nx1.a f307497e = new j(this);

    /* renamed from: c, reason: collision with root package name */
    public final List f307495c = new CopyOnWriteArrayList();

    /* renamed from: a, reason: collision with root package name */
    public final i f307493a = new i(this);

    /* renamed from: d, reason: collision with root package name */
    public final boolean f307496d = ex1.a.a();

    public static boolean c(FragmentActivity fragmentActivity, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Fragment fragmentF = l.f(fragmentActivity, str);
            int i16 = MoreTabUI.f185370s1;
            Field declaredField = MoreTabUI.class.getDeclaredField("storyGallery");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(fragmentF);
            int i17 = StoryGalleryView.f162191l1;
            Field declaredField2 = StoryGalleryView.class.getDeclaredField("mIsActive");
            declaredField2.setAccessible(true);
            return ((Boolean) declaredField2.get(obj)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public final void a(FragmentActivity fragmentActivity, String str, int i16, long j16) {
        if (fragmentActivity == null && str == null) {
            a2 a2VarG = jx1.c.d().g();
            if (a2VarG != null) {
                String str2 = a2VarG.f394362d.f408147d;
                h0 h0Var = this.f307494b;
                if (h0Var != null) {
                    ((ex1.d) h0Var).a("Biz", str2, i16, j16);
                    return;
                }
                return;
            }
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        String canonicalName = fragmentActivity.getClass().getCanonicalName();
        m2.j("HABBYGE-MALI.FragmentMonitor", "_onPause: %s, %s", canonicalName, str);
        jx1.c.d().i(canonicalName, str, i16);
        if (str.equals("com.tencent.mm.ui.MoreTabUI")) {
            m2.j("HABBYGE-MALI.FragmentMonitor", "MoreTabUI, _onPause-2", null);
            nx1.c cVarC = nx1.c.c();
            cVarC.b(fragmentActivity);
            int i17 = cVarC.f315095b;
            if (i17 == 1 || i17 == -1) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "MoreTabUI, _onPause-2", null);
            } else if (i17 == 0) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "StoryGalleryView, _onPause", null);
                cVarC.f315095b = -1;
                h0 h0Var2 = this.f307494b;
                if (h0Var2 != null) {
                    ((ex1.d) h0Var2).c(3, j16);
                    return;
                }
                return;
            }
        }
        h0 h0Var3 = this.f307494b;
        if (h0Var3 != null) {
            ((ex1.d) h0Var3).a(canonicalName, str, i16, j16);
        }
    }

    public final void b(int i16, long j16) {
        h0 h0Var;
        m2.j("HABBYGE-MALI.FragmentMonitor", "_onStoryCallback: %d", Integer.valueOf(i16));
        if (i16 == 0) {
            h0 h0Var2 = this.f307494b;
            if (h0Var2 != null) {
                ((ex1.d) h0Var2).d(0, j16);
                return;
            }
            return;
        }
        if (i16 != 1 || (h0Var = this.f307494b) == null) {
            return;
        }
        ((ex1.d) h0Var).c(1, j16);
    }

    public final void d(FragmentActivity fragmentActivity, Fragment fragment, String str, int i16, long j16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        h0 h0Var;
        Bundle arguments;
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            String string = arguments.getString("Chat_User");
            if (!TextUtils.isEmpty(string)) {
                e.b("Chat_User", string);
            }
        }
        if (fragmentActivity == null && fragment == null && str == null) {
            a2 a2VarG = jx1.c.d().g();
            if (a2VarG != null) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "onFragmentResume -> _onResumeForBiz --2", null);
                h0 h0Var2 = this.f307494b;
                if (h0Var2 != null) {
                    ((ex1.d) h0Var2).b("Biz", a2VarG.f394362d.f408147d, i16, j16);
                    return;
                }
                return;
            }
            return;
        }
        if (fragmentActivity == null) {
            return;
        }
        String canonicalName = fragmentActivity.getClass().getCanonicalName();
        m2.j("HABBYGE-MALI.FragmentMonitor", "_onFragmentResume: %s, %s", canonicalName, str);
        jx1.c.d().j(canonicalName, str, i16);
        if (str.equals("com.tencent.mm.ui.MoreTabUI")) {
            m2.j("HABBYGE-MALI.FragmentMonitor", "MoreTabUI, onResume-1", null);
            nx1.c cVarC = nx1.c.c();
            cVarC.e(fragmentActivity, this.f307497e);
            int i17 = cVarC.f315095b;
            if (i17 == 1 || i17 == -1) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "MoreTabUI, _onResume-2", null);
            } else if (i17 == 0) {
                boolean zC = c(fragmentActivity, str);
                m2.j("HABBYGE-MALI.FragmentMonitor", "StoryGalleryView, _onResume: %b", Boolean.valueOf(zC));
                if (!zC || (h0Var = this.f307494b) == null) {
                    return;
                }
                ((ex1.d) h0Var).d(2, j16);
                return;
            }
        }
        h0 h0Var3 = this.f307494b;
        if (h0Var3 != null) {
            ((ex1.d) h0Var3).b(canonicalName, str, i16, j16);
        }
    }

    public void e(FragmentActivity fragmentActivity, String str, int i16, long j16, boolean z16) {
        if (z16 && this.f307496d) {
            xv2 xv2Var = new xv2();
            q96 q96Var = new q96();
            xv2Var.f414660d = q96Var;
            if (fragmentActivity != null) {
                q96Var.f408147d = fragmentActivity.getClass().getCanonicalName();
                xv2Var.f414660d.f408148e = fragmentActivity.hashCode();
                xv2Var.f414660d.f408149f = j16;
            }
            xv2Var.f414661e = str;
            xv2Var.f414663g = i16;
            xv2Var.f414662f = j16;
            if (fragmentActivity != null && "com.tencent.mm.ui.MoreTabUI".equals(str)) {
                m2.j("HABBYGE-MALI.FragmentMonitor", "stopStoryMonitor: %s", str);
                nx1.c.c().b(fragmentActivity);
            }
            hx1.e.a().e(6, xv2Var);
        } else {
            a(fragmentActivity, str, i16, j16);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f307495c).iterator();
        while (it.hasNext()) {
            ((j0) it.next()).W(i16);
        }
    }

    public void f(FragmentActivity fragmentActivity, Fragment fragment, String str, int i16, long j16, boolean z16) {
        Bundle arguments;
        if (fragment != null) {
            fx1.a aVarA = fx1.a.a();
            aVarA.getClass();
            m2.s("HABBYGE-MALI.HellhoundMonitor", "HellhoundMonitor-setPageObj: %s", fragment.getClass().getSimpleName());
            aVarA.f233981c = new WeakReference(fragment);
        }
        if (z16 && this.f307496d) {
            yv2 yv2Var = new yv2();
            if (fragment != null && (arguments = fragment.getArguments()) != null) {
                yv2Var.f415556e = arguments.getString("Chat_User");
            }
            yv2Var.f415558g = str;
            yv2Var.f415561m = i16;
            yv2Var.f415557f = true;
            yv2Var.f415560i = j16;
            q96 q96Var = new q96();
            yv2Var.f415555d = q96Var;
            if (fragmentActivity != null) {
                q96Var.f408147d = fragmentActivity.getClass().getCanonicalName();
                yv2Var.f415555d.f408148e = fragmentActivity.hashCode();
                yv2Var.f415555d.f408149f = j16;
            }
            if (fragmentActivity != null) {
                yv2Var.f415559h = c(fragmentActivity, str);
                if ("com.tencent.mm.ui.MoreTabUI".equals(str)) {
                    nx1.c.c().e(fragmentActivity, this.f307497e);
                }
            }
            hx1.e.a().e(5, yv2Var);
        } else {
            d(fragmentActivity, fragment, str, i16, j16);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f307495c).iterator();
        while (it.hasNext()) {
            ((j0) it.next()).J(fragmentActivity, fragment);
        }
    }
}
