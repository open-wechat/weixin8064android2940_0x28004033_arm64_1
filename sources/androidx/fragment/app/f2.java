package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes12.dex */
public class f2 {

    /* renamed from: a */
    public final ArrayList f6988a = new ArrayList();

    /* renamed from: b */
    public final HashMap f6989b = new HashMap();

    /* renamed from: c */
    public w1 f6990c;

    public void a(Fragment fragment) {
        if (this.f6988a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f6988a) {
            this.f6988a.add(fragment);
        }
        fragment.mAdded = true;
    }

    public Fragment b(String str) {
        d2 d2Var = (d2) this.f6989b.get(str);
        if (d2Var != null) {
            return d2Var.f6980c;
        }
        return null;
    }

    public Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (d2 d2Var : this.f6989b.values()) {
            if (d2Var != null && (fragmentFindFragmentByWho = d2Var.f6980c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        for (d2 d2Var : this.f6989b.values()) {
            if (d2Var != null) {
                arrayList.add(d2Var);
            }
        }
        return arrayList;
    }

    public List e() {
        ArrayList arrayList = new ArrayList();
        for (d2 d2Var : this.f6989b.values()) {
            if (d2Var != null) {
                arrayList.add(d2Var.f6980c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        if (this.f6988a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f6988a) {
            arrayList = new ArrayList(this.f6988a);
        }
        return arrayList;
    }

    public void g(d2 d2Var) {
        Fragment fragment = d2Var.f6980c;
        String str = fragment.mWho;
        HashMap map = this.f6989b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, d2Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                this.f6990c.A3(fragment);
            } else {
                this.f6990c.C3(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            fragment.toString();
        }
    }

    public void h(d2 d2Var) {
        Fragment fragment = d2Var.f6980c;
        if (fragment.mRetainInstance) {
            this.f6990c.C3(fragment);
        }
        if (((d2) this.f6989b.put(fragment.mWho, null)) != null && FragmentManager.isLoggingEnabled(2)) {
            fragment.toString();
        }
    }
}
