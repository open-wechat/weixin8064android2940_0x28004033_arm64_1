package r45;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public final FragmentManager f342037a;

    /* renamed from: b */
    public final int f342038b;

    public a(FragmentManager fragmentManager, int i16) {
        o.g(fragmentManager, "fragmentManager");
        this.f342037a = fragmentManager;
        this.f342038b = i16;
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder("closeAll() called backCount:");
        FragmentManager fragmentManager = this.f342037a;
        sb6.append(fragmentManager.getBackStackEntryCount());
        m2.j("MicroMsg.VAS.VASReplaceController", sb6.toString(), null);
        while (fragmentManager.getBackStackEntryCount() > 0 && b() != null) {
            fragmentManager.popBackStackImmediate();
        }
        VASCommonFragment vASCommonFragmentB = b();
        VASActivity vASActivity = vASCommonFragmentB != null ? vASCommonFragmentB.f197740p : null;
        if (vASActivity != null) {
            vASActivity.finish();
        }
        t45.a.f361446a = 0;
        t45.a.f361447b = null;
        t45.a.f361448c = -1;
        t45.a.f361449d = false;
    }

    public final VASCommonFragment b() {
        VASCommonFragment vASCommonFragment;
        List<Fragment> fragments = this.f342037a.getFragments();
        o.f(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Fragment fragment = (Fragment) it.next();
            vASCommonFragment = fragment instanceof VASCommonFragment ? (VASCommonFragment) fragment : null;
            if (vASCommonFragment != null && o.b(vASCommonFragment.G, this)) {
                break;
            }
        }
        return vASCommonFragment;
    }

    public final void c(VASCommonFragment fragment, int i16) {
        o.g(fragment, "fragment");
        boolean z16 = !(b() != null);
        if (i16 != -1) {
            fragment.setTargetFragment(null, i16);
        }
        i2 i2VarBeginTransaction = this.f342037a.beginTransaction();
        if (!z16) {
            i2VarBeginTransaction.l(R.anim.g2, R.anim.g1, R.anim.g0, R.anim.g3);
        }
        i2VarBeginTransaction.k(this.f342038b, fragment, null);
        if (!z16) {
            i2VarBeginTransaction.c(null);
            i2VarBeginTransaction.f7035p = true;
        }
        i2VarBeginTransaction.e();
        fragment.G = this;
    }
}
