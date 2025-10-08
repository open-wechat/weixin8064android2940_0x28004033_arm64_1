package rc1;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import kotlin.jvm.internal.o;
import oh5.f0;
import p55.j;

/* loaded from: classes4.dex */
public abstract class c {
    public static final MMActivity a(MMFragment mMFragment) {
        o.g(mMFragment, "<this>");
        FragmentActivity fragmentActivityThisActivity = mMFragment.thisActivity();
        if (fragmentActivityThisActivity instanceof MMActivity) {
            return (MMActivity) fragmentActivityThisActivity;
        }
        return null;
    }

    public static final f0 b(MMFragment mMFragment) {
        o.g(mMFragment, "<this>");
        MMActivity mMActivityA = a(mMFragment);
        if (mMActivityA == null) {
            return null;
        }
        mMActivityA.hideActionbarLine();
        return f0.f319900a;
    }

    public static final void c(Intent intent, Class clazz) {
        o.g(intent, "<this>");
        o.g(clazz, "clazz");
        String name = clazz.getName();
        m2.j("MicroMsg.AppBrand.Privacy.MMFragmentExt", "putMMFragment, className: ".concat(name), null);
        intent.putExtra("MMFragment_ClassName", name);
    }

    public static final Context d(MMFragment mMFragment) {
        o.g(mMFragment, "<this>");
        MMActivity mMActivityA = a(mMFragment);
        if (mMActivityA != null) {
            return mMActivityA;
        }
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        return context;
    }

    public static final void e(MMFragment mMFragment, int i16) {
        j bounceView;
        o.g(mMFragment, "<this>");
        MMActivity mMActivityA = a(mMFragment);
        if (mMActivityA != null) {
            mMActivityA.setActionbarColor(i16);
            if (-1 != mMFragment.getCustomBounceId() || (bounceView = mMFragment.getBounceView()) == null) {
                return;
            }
            bounceView.setStart2EndBgColorByActionBar(i16);
        }
    }

    public static final void f(MMFragment mMFragment, int i16) {
        j bounceView;
        o.g(mMFragment, "<this>");
        MMActivity mMActivityA = a(mMFragment);
        if (mMActivityA != null) {
            mMActivityA.setNavigationbarColor(i16);
            if (-1 != mMFragment.getCustomBounceId() || (bounceView = mMFragment.getBounceView()) == null) {
                return;
            }
            bounceView.setEnd2StartBgColorByNavigationBar(i16);
        }
    }
}
