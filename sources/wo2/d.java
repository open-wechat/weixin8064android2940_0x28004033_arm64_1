package wo2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderNotifyFragment;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import ph5.c0;
import po2.y;

/* loaded from: classes2.dex */
public final class d extends po2.d {
    public d() {
        FinderNotifyFragment finderNotifyFragment = new FinderNotifyFragment();
        finderNotifyFragment.f121580p = 0;
        FinderNotifyFragment finderNotifyFragment2 = new FinderNotifyFragment();
        finderNotifyFragment2.f121580p = 1;
        FinderNotifyFragment finderNotifyFragment3 = new FinderNotifyFragment();
        finderNotifyFragment3.f121580p = 2;
        setFragments(c0.d(finderNotifyFragment, finderNotifyFragment2, finderNotifyFragment3));
        setTabContainer(new c());
        o.f(a3.f181960a.getString(R.string.ery), "getString(...)");
        setTabs(c0.d(new b(R.string.erx, 0), new b(R.string.erv, 0), new b(R.string.erw, 0)));
        setTabViewAction(new y());
        this.f329197a = new po2.b(1);
    }
}
