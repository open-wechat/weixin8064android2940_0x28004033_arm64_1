package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public abstract class y1 extends androidx.viewpager.widget.a {

    /* renamed from: d, reason: collision with root package name */
    public final FragmentManager f7190d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7191e;

    /* renamed from: f, reason: collision with root package name */
    public i2 f7192f = null;

    /* renamed from: g, reason: collision with root package name */
    public Fragment f7193g = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f7194h;

    public y1(FragmentManager fragmentManager, int i16) {
        this.f7190d = fragmentManager;
        this.f7191e = i16;
    }

    public long a(int i16) {
        return i16;
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f7192f == null) {
            this.f7192f = this.f7190d.beginTransaction();
        }
        a aVar = (a) this.f7192f;
        aVar.getClass();
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager != null && fragmentManager != aVar.f6925q) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
        }
        aVar.b(new h2(6, fragment));
        if (fragment.equals(this.f7193g)) {
            this.f7193g = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void finishUpdate(ViewGroup viewGroup) {
        i2 i2Var = this.f7192f;
        if (i2Var != null) {
            if (!this.f7194h) {
                try {
                    this.f7194h = true;
                    i2Var.g();
                } finally {
                    this.f7194h = false;
                }
            }
            this.f7192f = null;
        }
    }

    public abstract Fragment getItem(int i16);

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        i2 i2Var = this.f7192f;
        FragmentManager fragmentManager = this.f7190d;
        if (i2Var == null) {
            this.f7192f = fragmentManager.beginTransaction();
        }
        long jA = a(i16);
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("android:switcher:" + viewGroup.getId() + ":" + jA);
        if (fragmentFindFragmentByTag != null) {
            i2 i2Var2 = this.f7192f;
            i2Var2.getClass();
            i2Var2.b(new h2(7, fragmentFindFragmentByTag));
        } else {
            fragmentFindFragmentByTag = getItem(i16);
            this.f7192f.h(viewGroup.getId(), fragmentFindFragmentByTag, "android:switcher:" + viewGroup.getId() + ":" + jA, 1);
        }
        if (fragmentFindFragmentByTag != this.f7193g) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            if (this.f7191e == 1) {
                this.f7192f.m(fragmentFindFragmentByTag, androidx.lifecycle.n.STARTED);
            } else {
                fragmentFindFragmentByTag.setUserVisibleHint(false);
            }
        }
        return fragmentFindFragmentByTag;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void setPrimaryItem(ViewGroup viewGroup, int i16, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f7193g;
        if (fragment != fragment2) {
            FragmentManager fragmentManager = this.f7190d;
            int i17 = this.f7191e;
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (i17 == 1) {
                    if (this.f7192f == null) {
                        this.f7192f = fragmentManager.beginTransaction();
                    }
                    this.f7192f.m(this.f7193g, androidx.lifecycle.n.STARTED);
                } else {
                    this.f7193g.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (i17 == 1) {
                if (this.f7192f == null) {
                    this.f7192f = fragmentManager.beginTransaction();
                }
                this.f7192f.m(fragment, androidx.lifecycle.n.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f7193g = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
