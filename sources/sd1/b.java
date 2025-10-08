package sd1;

import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class b implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f354814d;

    /* renamed from: e, reason: collision with root package name */
    public int f354815e = 0;

    public b(ViewGroup viewGroup) {
        this.f354814d = viewGroup;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f354815e < this.f354814d.getChildCount();
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f354815e;
        this.f354815e = i16 + 1;
        return this.f354814d.getChildAt(i16);
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f354814d.removeViewAt(this.f354815e - 1);
    }
}
