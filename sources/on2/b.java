package on2;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b extends i {

    /* renamed from: m, reason: collision with root package name */
    public final List f321092m;

    /* renamed from: n, reason: collision with root package name */
    public a f321093n;

    /* renamed from: o, reason: collision with root package name */
    public final List f321094o;

    /* renamed from: p, reason: collision with root package name */
    public final List f321095p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewPager viewPager, FragmentManager manager, List pageFragments) {
        super(manager);
        o.g(viewPager, "viewPager");
        o.g(manager, "manager");
        o.g(pageFragments, "pageFragments");
        this.f321092m = pageFragments;
        this.f321094o = new ArrayList();
        this.f321095p = new ArrayList();
    }

    public final void a(a action, Object obj) {
        o.g(action, "action");
        this.f321093n = action;
        StringBuilder sb6 = new StringBuilder("notifyItemChange actionType:");
        int i16 = action.f321090a;
        sb6.append(i16);
        sb6.append(" position ");
        int i17 = action.f321091b;
        sb6.append(i17);
        m2.j("Finder.DynamicAdapter", sb6.toString(), null);
        List list = this.f321092m;
        if (i16 == 0) {
            if (obj != null) {
                if (i17 < 0 || i17 > list.size()) {
                    m2.e("Finder.DynamicAdapter", "notifyAddItem index out of range", null);
                    return;
                }
                List list2 = list.contains(obj) ^ true ? list : null;
                if (list2 != null) {
                    list2.add(i17, obj);
                }
                notifyDataSetChanged();
                return;
            }
            return;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                return;
            }
            if (i17 < 0 || i17 >= list.size()) {
                m2.e("Finder.DynamicAdapter", "notifyRemoveItem index out of range", null);
                return;
            } else {
                list.remove(i17);
                notifyDataSetChanged();
                return;
            }
        }
        if (obj != null) {
            if (i17 < 0 || i17 > list.size()) {
                m2.e("Finder.DynamicAdapter", "notifyAddItem index out of range", null);
            } else {
                list.set(i17, obj);
                notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(ViewGroup container) {
        o.g(container, "container");
        i2 i2Var = this.f321107f;
        if (i2Var != null) {
            i2Var.g();
            this.f321107f = null;
        }
        m2.j("Finder.DynamicAdapter", "finishUpdate", null);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f321092m.size();
    }

    @Override // on2.i
    public Fragment getItem(int i16) {
        Object obj = this.f321092m.get(i16);
        o.e(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) obj;
        if (fragment instanceof FinderHomeTabFragment) {
            StringBuilder sb6 = new StringBuilder("getItem ");
            sb6.append(i16);
            sb6.append(" fragment:");
            FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) fragment;
            sb6.append(finderHomeTabFragment.f121578n);
            sb6.append(" tabType:");
            sb6.append(finderHomeTabFragment.f121580p);
            m2.j("Finder.DynamicAdapter", sb6.toString(), null);
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.a
    public int getItemPosition(Object object) {
        a aVar;
        o.g(object, "object");
        int itemPosition = super.getItemPosition(object);
        m2.j("Finder.DynamicAdapter", "getItemPosition : position " + itemPosition, null);
        if (!(object instanceof Fragment) || (aVar = this.f321093n) == null) {
            return itemPosition;
        }
        int iIndexOf = this.f321092m.indexOf(object);
        StringBuilder sb6 = new StringBuilder("getItemPosition : newPosition ");
        sb6.append(iIndexOf);
        sb6.append(" changePosition :");
        int i16 = aVar.f321091b;
        sb6.append(i16);
        m2.j("Finder.DynamicAdapter", sb6.toString(), null);
        if (iIndexOf == -1) {
            iIndexOf = -2;
        } else {
            if (iIndexOf < i16) {
                m2.j("Finder.DynamicAdapter", "unchanged", null);
                return -1;
            }
            m2.j("Finder.DynamicAdapter", "use new " + iIndexOf, null);
        }
        return iIndexOf;
    }

    @Override // on2.i, androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup container, int i16) {
        Fragment.SavedState savedState;
        o.g(container, "container");
        Fragment fragment = null;
        m2.j("Finder.DynamicAdapter", "instantiateItem " + i16 + " action:" + this.f321093n, null);
        a aVar = this.f321093n;
        if (aVar == null || aVar.f321090a != 0) {
            return super.instantiateItem(container, i16);
        }
        ArrayList arrayList = this.f321109h;
        if (i16 == arrayList.size()) {
            return super.instantiateItem(container, i16);
        }
        if (i16 < arrayList.size()) {
            if (this.f321107f == null) {
                this.f321107f = this.f321105d.beginTransaction();
            }
            Fragment item = getItem(i16);
            ArrayList arrayList2 = this.f321108g;
            if (arrayList2.size() > i16 && (savedState = (Fragment.SavedState) arrayList2.get(i16)) != null) {
                item.setInitialSavedState(savedState);
            }
            item.setMenuVisibility(false);
            item.setUserVisibleHint(false);
            arrayList.add(i16, item);
            StringBuilder sb6 = new StringBuilder("instantiateItemInner: title:");
            FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) item;
            sb6.append(finderHomeTabFragment.f121578n);
            sb6.append(" tabType:");
            sb6.append(finderHomeTabFragment.f121580p);
            m2.j("Finder.DynamicAdapter", sb6.toString(), null);
            i2 i2Var = this.f321107f;
            if (i2Var != null) {
                i2Var.h(container.getId(), item, null, 1);
            }
            fragment = item;
        }
        return fragment == null ? super.instantiateItem(container, i16) : fragment;
    }

    @Override // androidx.viewpager.widget.a
    public void notifyDataSetChanged() {
        m2.j("Finder.DynamicAdapter", "notifyDataSetChanged", null);
        super.notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(ViewGroup container, int i16, Object object) {
        o.g(container, "container");
        o.g(object, "object");
        StringBuilder sb6 = new StringBuilder("setPrimaryItem ");
        sb6.append(i16);
        sb6.append("  changePosition ");
        a aVar = this.f321093n;
        sb6.append(aVar != null ? Integer.valueOf(aVar.f321091b) : null);
        sb6.append(", obj:");
        sb6.append(object);
        sb6.append(" title:");
        FinderHomeTabFragment finderHomeTabFragment = (FinderHomeTabFragment) object;
        sb6.append(finderHomeTabFragment.f121578n);
        sb6.append(" tabType:");
        sb6.append(finderHomeTabFragment.f121580p);
        m2.j("Finder.DynamicAdapter", sb6.toString(), null);
        Fragment fragment = (Fragment) object;
        Fragment fragment2 = this.f321110i;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                Fragment fragment3 = this.f321110i;
                o.d(fragment3);
                fragment3.setUserVisibleHint(false);
            }
            fragment.setMenuVisibility(true);
            fragment.setUserVisibleHint(true);
            this.f321110i = fragment;
        }
        a aVar2 = this.f321093n;
        if (aVar2 == null || aVar2.f321091b != i16) {
            return;
        }
        m2.j("Finder.DynamicAdapter", "setPrimaryItem action null", null);
        this.f321093n = null;
    }

    @Override // androidx.viewpager.widget.a
    public void startUpdate(ViewGroup container) {
        o.g(container, "container");
        if (container.getId() != -1) {
            m2.j("Finder.DynamicAdapter", "startUpdate", null);
            return;
        }
        throw new IllegalStateException(("ViewPager with adapter " + this + " requires a view id").toString());
    }
}
