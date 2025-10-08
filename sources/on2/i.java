package on2;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes12.dex */
public abstract class i extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final FragmentManager f321105d;

    /* renamed from: e, reason: collision with root package name */
    public final FragmentManager f321106e;

    /* renamed from: f, reason: collision with root package name */
    public i2 f321107f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f321108g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f321109h;

    /* renamed from: i, reason: collision with root package name */
    public Fragment f321110i;

    public i(FragmentManager fm6) {
        o.g(fm6, "fm");
        this.f321105d = fm6;
        this.f321108g = new ArrayList();
        this.f321109h = new ArrayList();
        this.f321106e = fm6;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup container, int i16, Object object) {
        ArrayList arrayList;
        Fragment.SavedState savedStateSaveFragmentInstanceState;
        o.g(container, "container");
        o.g(object, "object");
        Fragment fragment = (Fragment) object;
        i2 i2Var = this.f321107f;
        FragmentManager fragmentManager = this.f321106e;
        if (i2Var == null) {
            o.d(fragmentManager);
            this.f321107f = fragmentManager.beginTransaction();
        }
        while (true) {
            arrayList = this.f321108g;
            if (arrayList.size() > i16) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        if (fragment.isAdded()) {
            o.d(fragmentManager);
            savedStateSaveFragmentInstanceState = fragmentManager.saveFragmentInstanceState(fragment);
        } else {
            savedStateSaveFragmentInstanceState = null;
        }
        arrayList.set(i16, savedStateSaveFragmentInstanceState);
        this.f321109h.set(i16, null);
        i2 i2Var2 = this.f321107f;
        o.d(i2Var2);
        i2Var2.j(fragment);
    }

    public abstract Fragment getItem(int i16);

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        Fragment.SavedState savedState;
        Fragment fragment;
        o.g(container, "container");
        ArrayList arrayList = this.f321109h;
        if (arrayList.size() > i16 && (fragment = (Fragment) arrayList.get(i16)) != null) {
            return fragment;
        }
        if (this.f321107f == null) {
            FragmentManager fragmentManager = this.f321106e;
            o.d(fragmentManager);
            this.f321107f = fragmentManager.beginTransaction();
        }
        Fragment item = getItem(i16);
        ArrayList arrayList2 = this.f321108g;
        if (arrayList2.size() > i16 && (savedState = (Fragment.SavedState) arrayList2.get(i16)) != null) {
            item.setInitialSavedState(savedState);
        }
        while (arrayList.size() <= i16) {
            arrayList.add(null);
        }
        item.setMenuVisibility(false);
        item.setUserVisibleHint(false);
        arrayList.set(i16, item);
        i2 i2Var = this.f321107f;
        o.d(i2Var);
        i2Var.h(container.getId(), item, null, 1);
        StringBuilder sb6 = new StringBuilder("instantiateItem: title:");
        FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) item;
        sb6.append(finderHomeTabFragment.f121578n);
        sb6.append(" tabType:");
        sb6.append(finderHomeTabFragment.f121580p);
        m2.j("Finder.DynamicAdapter", sb6.toString(), null);
        return item;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object object) {
        o.g(view, "view");
        o.g(object, "object");
        return ((Fragment) object).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) throws NumberFormatException {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList arrayList = this.f321108g;
            arrayList.clear();
            ArrayList arrayList2 = this.f321109h;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    o.e(parcelable2, "null cannot be cast to non-null type androidx.fragment.app.Fragment.SavedState");
                    arrayList.add((Fragment.SavedState) parcelable2);
                }
            }
            Set<String> setKeySet = bundle.keySet();
            o.f(setKeySet, "keySet(...)");
            for (Object obj : setKeySet) {
                o.e(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                if (i0.w(str, "f", false)) {
                    String strSubstring = str.substring(1);
                    o.f(strSubstring, "substring(...)");
                    int i16 = Integer.parseInt(strSubstring);
                    FragmentManager fragmentManager = this.f321106e;
                    o.d(fragmentManager);
                    Fragment fragment = fragmentManager.getFragment(bundle, str);
                    if (fragment != null) {
                        while (arrayList2.size() <= i16) {
                            arrayList2.add(null);
                        }
                        fragment.setMenuVisibility(false);
                        arrayList2.set(i16, fragment);
                    } else {
                        m2.s("FragmentStatePagerAdapt", "Bad fragment at key ".concat(str), null);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable saveState() {
        Bundle bundle;
        ArrayList arrayList = this.f321108g;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[arrayList.size()];
            arrayList.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        ArrayList arrayList2 = this.f321109h;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            Fragment fragment = (Fragment) arrayList2.get(i16);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                FragmentManager fragmentManager = this.f321106e;
                o.d(fragmentManager);
                fragmentManager.putFragment(bundle, "f" + i16, fragment);
            }
        }
        return bundle;
    }
}
