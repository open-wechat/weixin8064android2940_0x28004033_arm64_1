package fh2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.vertical.fragment.LiveStreamTabFragment;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import d05.z;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class g extends eh2.b {

    /* renamed from: h */
    public final /* synthetic */ d f229334h;

    /* renamed from: i */
    public final /* synthetic */ j f229335i;

    /* renamed from: m */
    public final /* synthetic */ gh2.c f229336m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, j jVar, gh2.c cVar, MMActivity mMActivity, LinkedList linkedList) {
        super(mMActivity, linkedList);
        this.f229334h = dVar;
        this.f229335i = jVar;
        this.f229336m = cVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        kh2.a aVar;
        j jVar = this.f229335i;
        boolean z16 = jVar.f229343i != i16;
        m2.j(FinderFragmentChangeObserver.TAG, "onPageScrollStateChanged: state=" + i16 + ", isStateChange=" + z16, null);
        jVar.f229343i = i16;
        if (z16 && i16 == 0) {
            LiveStreamTabFragment liveStreamTabFragmentO = jVar.o();
            if (liveStreamTabFragmentO != null) {
                kh2.a aVar2 = (kh2.a) z.f207384a.b(liveStreamTabFragmentO).e(kh2.a.class);
                if (aVar2 != null) {
                    boolean z17 = aVar2.f289503e != null;
                    m2.j(aVar2.f289502d, "checkTabAutoPlay: source=onScrollStateChange, isInit=" + z17, null);
                    if (z17) {
                        hh2.z zVar = aVar2.f289503e;
                        if (zVar == null) {
                            o.o("liveThemeCallback");
                            throw null;
                        }
                        zVar.c("onScrollStateChange");
                    }
                }
            } else {
                liveStreamTabFragmentO = null;
            }
            for (LiveStreamTabFragment liveStreamTabFragment : jVar.f229345n) {
                if (!o.b(liveStreamTabFragment, liveStreamTabFragmentO) && liveStreamTabFragment.f115150q && (aVar = (kh2.a) z.f207384a.b(liveStreamTabFragment).e(kh2.a.class)) != null) {
                    boolean z18 = aVar.f289503e != null;
                    m2.j(aVar.f289502d, "stopTabCurrentView: source=onScrollStateChange, isInit=" + z18, null);
                    if (z18) {
                        hh2.z zVar2 = aVar.f289503e;
                        if (zVar2 == null) {
                            o.o("liveThemeCallback");
                            throw null;
                        }
                        zVar2.j("onScrollStateChange", true);
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}
