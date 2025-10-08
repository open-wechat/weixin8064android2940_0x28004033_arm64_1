package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public final class w1 extends androidx.lifecycle.c1 {

    /* renamed from: n, reason: collision with root package name */
    public static final androidx.lifecycle.f1 f7176n = new v1();

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7180g;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f7177d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f7178e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f7179f = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public boolean f7181h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7182i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7183m = false;

    public w1(boolean z16) {
        this.f7180g = z16;
    }

    public void A3(Fragment fragment) {
        if (this.f7183m) {
            FragmentManager.isLoggingEnabled(2);
            return;
        }
        HashMap map = this.f7177d;
        if (map.containsKey(fragment.mWho)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (FragmentManager.isLoggingEnabled(2)) {
            fragment.toString();
        }
    }

    public t1 B3() {
        HashMap map = this.f7177d;
        boolean zIsEmpty = map.isEmpty();
        HashMap map2 = this.f7178e;
        HashMap map3 = this.f7179f;
        if (zIsEmpty && map2.isEmpty() && map3.isEmpty()) {
            return null;
        }
        HashMap map4 = new HashMap();
        for (Map.Entry entry : map2.entrySet()) {
            t1 t1VarB3 = ((w1) entry.getValue()).B3();
            if (t1VarB3 != null) {
                map4.put(entry.getKey(), t1VarB3);
            }
        }
        this.f7182i = true;
        if (map.isEmpty() && map4.isEmpty() && map3.isEmpty()) {
            return null;
        }
        return new t1(new ArrayList(map.values()), map4, new HashMap(map3));
    }

    public void C3(Fragment fragment) {
        if (this.f7183m) {
            FragmentManager.isLoggingEnabled(2);
            return;
        }
        if ((this.f7177d.remove(fragment.mWho) != null) && FragmentManager.isLoggingEnabled(2)) {
            fragment.toString();
        }
    }

    public void D3(t1 t1Var) {
        HashMap map = this.f7177d;
        map.clear();
        HashMap map2 = this.f7178e;
        map2.clear();
        HashMap map3 = this.f7179f;
        map3.clear();
        if (t1Var != null) {
            Collection<Fragment> collection = t1Var.f7152a;
            if (collection != null) {
                for (Fragment fragment : collection) {
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
            Map map4 = t1Var.f7153b;
            if (map4 != null) {
                for (Map.Entry entry : map4.entrySet()) {
                    w1 w1Var = new w1(this.f7180g);
                    w1Var.D3((t1) entry.getValue());
                    map2.put(entry.getKey(), w1Var);
                }
            }
            Map map5 = t1Var.f7154c;
            if (map5 != null) {
                map3.putAll(map5);
            }
        }
        this.f7182i = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w1.class != obj.getClass()) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return this.f7177d.equals(w1Var.f7177d) && this.f7178e.equals(w1Var.f7178e) && this.f7179f.equals(w1Var.f7179f);
    }

    public int hashCode() {
        return (((this.f7177d.hashCode() * 31) + this.f7178e.hashCode()) * 31) + this.f7179f.hashCode();
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        if (FragmentManager.isLoggingEnabled(3)) {
            toString();
        }
        this.f7181h = true;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("FragmentManagerViewModel{");
        sb6.append(Integer.toHexString(System.identityHashCode(this)));
        sb6.append("} Fragments (");
        Iterator it = this.f7177d.values().iterator();
        while (it.hasNext()) {
            sb6.append(it.next());
            if (it.hasNext()) {
                sb6.append(", ");
            }
        }
        sb6.append(") Child Non Config (");
        Iterator it5 = this.f7178e.keySet().iterator();
        while (it5.hasNext()) {
            sb6.append((String) it5.next());
            if (it5.hasNext()) {
                sb6.append(", ");
            }
        }
        sb6.append(") ViewModelStores (");
        Iterator it6 = this.f7179f.keySet().iterator();
        while (it6.hasNext()) {
            sb6.append((String) it6.next());
            if (it6.hasNext()) {
                sb6.append(", ");
            }
        }
        sb6.append(')');
        return sb6.toString();
    }
}
