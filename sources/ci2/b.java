package ci2;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.autogen.events.LiveThemeTagChangeEvent;
import com.tencent.mm.plugin.finder.nearby.ui.special.fragment.LiveThemeTagFragment;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dl.cj;
import fi2.n0;
import fi2.p0;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes9.dex */
public abstract class b implements ViewPager.OnPageChangeListener {

    /* renamed from: d */
    public final MMActivity f23899d;

    /* renamed from: e */
    public final List f23900e;

    /* renamed from: f */
    public int f23901f;

    /* renamed from: g */
    public String f23902g;

    public b(MMActivity activity, List fragments) {
        o.g(activity, "activity");
        o.g(fragments, "fragments");
        this.f23899d = activity;
        this.f23900e = fragments;
        this.f23901f = -1;
        this.f23902g = "";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        m2.j(FinderFragmentChangeObserver.TAG, "onPageScrollStateChanged position:" + i16, null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        int i17 = this.f23901f;
        List list = this.f23900e;
        if (i17 != i16) {
            int i18 = 0;
            LiveThemeTagFragment liveThemeTagFragment = null;
            for (Object obj : list) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                LiveThemeTagFragment liveThemeTagFragment2 = (LiveThemeTagFragment) obj;
                if (i16 == i18) {
                    liveThemeTagFragment = liveThemeTagFragment2;
                } else if (this.f23901f == i18) {
                    liveThemeTagFragment2.U();
                }
                i18 = i19;
            }
            int i26 = this.f23901f;
            String fromThemeTag = this.f23902g;
            String toThemeTag = ((LiveThemeTagFragment) list.get(i16)).f115177n.f211699c;
            o.g(fromThemeTag, "fromThemeTag");
            o.g(toThemeTag, "toThemeTag");
            m2.j(FinderFragmentChangeObserver.TAG, "onFragmentChange fromPos:" + i26 + " to:" + i16 + " fromThemeTag: " + fromThemeTag + " toThemeTag: " + toThemeTag, null);
            p0 p0Var = ((n0) this).f229556h;
            p0Var.getClass();
            LiveThemeTagChangeEvent liveThemeTagChangeEvent = new LiveThemeTagChangeEvent();
            cj cjVar = liveThemeTagChangeEvent.f51825g;
            cjVar.f212500b = i16;
            cjVar.f212499a = 2;
            liveThemeTagChangeEvent.e();
            p0Var.f229571h = i16;
            m2.j("Finder.ThemeLivingViewPagerConvert", "onSelectThemeTag pos: " + i16, null);
            if (liveThemeTagFragment != null) {
                liveThemeTagFragment.T();
            }
        }
        this.f23901f = i16;
        this.f23902g = ((LiveThemeTagFragment) list.get(i16)).f115177n.f211699c;
    }
}
