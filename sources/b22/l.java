package b22;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class l extends FinderTabUIC implements p {

    /* renamed from: v */
    public com.tencent.mm.protobuf.f f11279v;

    /* renamed from: w */
    public com.tencent.mm.protobuf.f f11280w;

    /* renamed from: x */
    public boolean f11281x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f11281x = true;
    }

    public static /* synthetic */ void u4(l lVar, String str, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportTab");
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        lVar.t4(str, i16, i17);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new a22.c(k4());
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void Y3(int i16) {
        if (this.f11281x) {
            this.f11281x = false;
            return;
        }
        if (i16 < 0 || i16 >= T3().size()) {
            return;
        }
        po2.i iVar = (po2.i) T3().get(i16);
        if (iVar instanceof a22.a) {
            a22.a aVar = (a22.a) iVar;
            t4(aVar.i(getContext()).toString(), aVar.f797l, 1);
        }
    }

    public abstract int k4();

    public final Set l4() {
        AppCompatActivity activity = getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null) {
            return mMFinderUI.getUiComponents();
        }
        return null;
    }

    public boolean m4() {
        return this.f11279v != null;
    }

    public void n4() {
    }

    public boolean o4(int i16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        ViewPager viewPager = this.f125650h;
        if (viewPager instanceof FinderViewPager) {
            ((FinderViewPager) viewPager).setEnableViewPagerScroll(true);
        }
        n4();
        a3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        this.f11279v = p4();
        if (m4()) {
            m2.j("Finder.FinderTabUIC", "[onCreateAfter] hit cache", null);
            r4();
        } else {
            m2.j("Finder.FinderTabUIC", "[onCreateAfter] request", null);
            v4();
        }
    }

    @Override // b22.p
    public void p1() {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.setSelectedTabIndicatorColor(getResources().getColor(R.color.ml));
        }
        w4(true);
    }

    public com.tencent.mm.protobuf.f p4() {
        return null;
    }

    public void q4(int i16, String str) {
        if (o4(i16)) {
            Set<UIComponent> setL4 = l4();
            if (setL4 != null) {
                for (UIComponent uIComponent : setL4) {
                    q qVar = uIComponent instanceof q ? (q) uIComponent : null;
                    if (qVar != null) {
                        qVar.B3(i16, str);
                    }
                }
                return;
            }
            return;
        }
        Set<UIComponent> setL42 = l4();
        if (setL42 != null) {
            for (UIComponent uIComponent2 : setL42) {
                q qVar2 = uIComponent2 instanceof q ? (q) uIComponent2 : null;
                if (qVar2 != null) {
                    qVar2.C3(i16, str);
                }
            }
        }
    }

    @Override // b22.p
    public String r1() {
        e f96047r;
        String strA;
        LayoutInflater.Factory activity = getActivity();
        x12.a aVar = activity instanceof x12.a ? (x12.a) activity : null;
        return (aVar == null || (f96047r = aVar.getF96047r()) == null || (strA = f96047r.a()) == null) ? "" : strA;
    }

    public void r4() {
    }

    public void s4(com.tencent.mm.protobuf.f fVar) {
        Set<UIComponent> setL4 = l4();
        if (setL4 != null) {
            for (UIComponent uIComponent : setL4) {
                q qVar = uIComponent instanceof q ? (q) uIComponent : null;
                if (qVar != null) {
                    qVar.F3(fVar);
                }
            }
        }
    }

    @Override // b22.p
    public void setNormalStyle() {
        TabLayout tabLayout = this.f125649g;
        if (tabLayout != null) {
            tabLayout.setSelectedTabIndicatorColor(getResources().getColor(R.color.FG_0));
        }
        w4(false);
    }

    public void t4(String tabName, int i16, int i17) {
        kotlin.jvm.internal.o.g(tabName, "tabName");
    }

    public void v4() {
    }

    public final void w4(boolean z16) {
        int iL3 = L3();
        int i16 = 0;
        for (po2.i iVar : T3()) {
            int i17 = i16 + 1;
            if (iVar instanceof a22.a) {
                if (z16) {
                    a22.a aVar = (a22.a) iVar;
                    boolean z17 = i16 == iL3;
                    aVar.f796k = true;
                    aVar.k(z17);
                } else {
                    a22.a aVar2 = (a22.a) iVar;
                    boolean z18 = i16 == iL3;
                    aVar2.f796k = false;
                    aVar2.k(z18);
                }
            }
            i16 = i17;
        }
    }
}
