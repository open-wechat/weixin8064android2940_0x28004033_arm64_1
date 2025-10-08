package dj2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.n;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import d05.z;
import kotlin.jvm.internal.o;
import wq4.al2;

/* loaded from: classes2.dex */
public final class h extends UIComponent {

    /* renamed from: d */
    public g f211922d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    public final String B3() {
        if (isBelongFragment()) {
            Fragment fragment = getFragment();
            al2 al2VarJ3 = fragment != null ? ((jz) z.f207384a.b(fragment).a(jz.class)).J3() : null;
            StringBuilder sb6 = new StringBuilder("comment:");
            sb6.append(al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            sb6.append(" tabType:");
            Fragment fragment2 = getFragment();
            FinderHomeTabFragment finderHomeTabFragment = fragment2 instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment2 : null;
            sb6.append(finderHomeTabFragment != null ? Integer.valueOf(finderHomeTabFragment.f121580p) : null);
            sb6.append(" contextId:");
            Activity context = getContext();
            o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            sb6.append(jzVar != null ? jzVar.J3().getString(1) : null);
            sb6.append(" fragment:");
            sb6.append(getFragment());
            return sb6.toString();
        }
        Activity context2 = getContext();
        o.g(context2, "context");
        z zVar = z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ32 = ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).J3();
        StringBuilder sb7 = new StringBuilder("comment:");
        sb7.append(al2VarJ32.getInteger(5));
        sb7.append(" contextId:");
        Activity context3 = getContext();
        o.g(context3, "context");
        jz jzVar2 = context3 instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context3).a(jz.class) : null;
        sb7.append(jzVar2 != null ? jzVar2.J3().getString(1) : null);
        sb7.append(" activity:");
        sb7.append(getActivity());
        sb7.append(" this:");
        sb7.append(this);
        return sb7.toString();
    }

    public final boolean C3() {
        androidx.lifecycle.o lifecycle;
        androidx.lifecycle.o lifecycle2;
        n nVarB = null;
        if (!isBelongFragment()) {
            AppCompatActivity activity = getActivity();
            if (!(activity instanceof AppCompatActivity)) {
                activity = null;
            }
            if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
                nVarB = lifecycle.b();
            }
            if (nVarB == n.RESUMED) {
                return true;
            }
        } else if (getIsUserVisibleFocused()) {
            AppCompatActivity activity2 = getActivity();
            if (!(activity2 instanceof AppCompatActivity)) {
                activity2 = null;
            }
            if (activity2 != null && (lifecycle2 = activity2.getLifecycle()) != null) {
                nVarB = lifecycle2.b();
            }
            if (nVarB == n.RESUMED) {
                return true;
            }
        }
        return false;
    }

    public final boolean D3() {
        h hVar;
        Activity context = getContext();
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            hVar = null;
        } else if (appCompatActivity instanceof FinderHomeUI) {
            z zVar = z.f207384a;
            FinderHomeTabFragment fragment = ((FinderHomeUIC) zVar.a(appCompatActivity).a(FinderHomeUIC.class)).getActiveFragment();
            o.g(fragment, "fragment");
            hVar = (h) zVar.b(fragment).a(h.class);
        } else {
            hVar = (h) z.f207384a.a(appCompatActivity).a(h.class);
        }
        Object obj = hVar != null ? hVar.f211922d : null;
        fj2.f fVar = obj instanceof fj2.f ? (fj2.f) obj : null;
        return fVar != null && fVar.f229726s;
    }

    public final void E3() {
        g gVar;
        m2.j("Finder.MediaPreloadCore", "onGridFeedPreloadComplete " + C3() + ' ' + B3(), null);
        if (!C3() || (gVar = this.f211922d) == null) {
            return;
        }
        ((fj2.f) gVar).y0("#onGridFeedPreloadComplete");
    }

    public final void F3() {
        g gVar;
        m2.j("Finder.MediaPreloadCore", "onGridFeedPreloadStart " + C3() + ' ' + B3(), null);
        if (!C3() || (gVar = this.f211922d) == null) {
            return;
        }
        ((fj2.f) gVar).z0("#onGridFeedPreloadStart");
    }

    public final void G3(DataBuffer dataList, int i16, int i17, h42.c cVar) {
        o.g(dataList, "dataList");
        wi2.m mVar = null;
        m2.j("Finder.MediaPreloadCore", "setup commentScene:" + i16 + " tabType:" + i17, null);
        if (getActivity() instanceof FinderHomeUI) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((o32.g) ((oh5.n) a20.f119086jc).getValue()).p()).booleanValue()) {
                AppCompatActivity activity = getActivity();
                o.g(activity, "activity");
                mVar = ((FinderHomeUIC) z.f207384a.a(activity).a(FinderHomeUIC.class)).f125544q;
            }
        }
        fj2.f fVar = new fj2.f(i16, this, mVar);
        this.f211922d = fVar;
        fVar.C0(dataList, i16, i17, cVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m2.j("Finder.MediaPreloadCore", "onDestroy " + B3(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        m2.j("Finder.MediaPreloadCore", "onStart " + B3(), null);
        g gVar = this.f211922d;
        if (gVar != null) {
            ((fj2.f) gVar).y0("#onStart");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        m2.j("Finder.MediaPreloadCore", "onStop " + B3(), null);
        g gVar = this.f211922d;
        if (gVar != null) {
            ((fj2.f) gVar).z0("#onStop");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        m2.j("Finder.MediaPreloadCore", "onUserVisibleFocused " + B3(), null);
        g gVar = this.f211922d;
        if (gVar != null) {
            ((fj2.f) gVar).y0("#onUserVisibleFocused");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        m2.j("Finder.MediaPreloadCore", "onUserVisibleUnFocused " + B3(), null);
        g gVar = this.f211922d;
        if (gVar != null) {
            ((fj2.f) gVar).z0("#onUserVisibleUnFocused");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment) {
        super(fragment);
        o.g(fragment, "fragment");
    }
}
