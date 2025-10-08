package uj5;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public abstract class w0 extends AbstractMap {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f373533i = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f373534d;

    /* renamed from: e, reason: collision with root package name */
    public List f373535e = Collections.emptyList();

    /* renamed from: f, reason: collision with root package name */
    public Map f373536f = Collections.emptyMap();

    /* renamed from: g, reason: collision with root package name */
    public boolean f373537g;

    /* renamed from: h, reason: collision with root package name */
    public volatile v0 f373538h;

    public w0(int i16, p0 p0Var) {
        this.f373534d = i16;
    }

    public final int a(Comparable comparable) {
        int size = this.f373535e.size() - 1;
        if (size >= 0) {
            int iCompareTo = comparable.compareTo(((t0) this.f373535e.get(size)).f373520d);
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i16 = 0;
        while (i16 <= size) {
            int i17 = (i16 + size) / 2;
            int iCompareTo2 = comparable.compareTo(((t0) this.f373535e.get(i17)).f373520d);
            if (iCompareTo2 < 0) {
                size = i17 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i17;
                }
                i16 = i17 + 1;
            }
        }
        return -(i16 + 1);
    }

    public final void b() {
        if (this.f373537g) {
            throw new UnsupportedOperationException();
        }
    }

    public Iterable c() {
        return this.f373536f.isEmpty() ? s0.f373515b : this.f373536f.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        b();
        if (!this.f373535e.isEmpty()) {
            this.f373535e.clear();
        }
        if (this.f373536f.isEmpty()) {
            return;
        }
        this.f373536f.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f373536f.containsKey(comparable);
    }

    public final SortedMap d() {
        b();
        if (this.f373536f.isEmpty() && !(this.f373536f instanceof TreeMap)) {
            this.f373536f = new TreeMap();
        }
        return (SortedMap) this.f373536f;
    }

    public Object e(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((t0) this.f373535e.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.f373535e.isEmpty();
        int i16 = this.f373534d;
        if (zIsEmpty && !(this.f373535e instanceof ArrayList)) {
            this.f373535e = new ArrayList(i16);
        }
        int i17 = -(iA + 1);
        if (i17 >= i16) {
            return d().put(comparable, obj);
        }
        if (this.f373535e.size() == i16) {
            t0 t0Var = (t0) this.f373535e.remove(i16 - 1);
            d().put(t0Var.f373520d, t0Var.f373521e);
        }
        this.f373535e.add(i17, new t0(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f373538h == null) {
            this.f373538h = new v0(this, null);
        }
        return this.f373538h;
    }

    public final Object f(int i16) {
        b();
        Object obj = ((t0) this.f373535e.remove(i16)).f373521e;
        if (!this.f373536f.isEmpty()) {
            Iterator it = d().entrySet().iterator();
            List list = this.f373535e;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new t0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((t0) this.f373535e.get(iA)).f373521e : this.f373536f.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return f(iA);
        }
        if (this.f373536f.isEmpty()) {
            return null;
        }
        return this.f373536f.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f373535e.size() + this.f373536f.size();
    }
}
