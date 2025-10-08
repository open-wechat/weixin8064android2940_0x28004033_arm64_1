package g4;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class w1 implements Iterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public int f235963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f235964e;

    public w1(ViewGroup viewGroup) {
        this.f235964e = viewGroup;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f235963d < this.f235964e.getChildCount();
    }

    @Override // java.util.Iterator
    public Object next() {
        int i16 = this.f235963d;
        this.f235963d = i16 + 1;
        View childAt = this.f235964e.getChildAt(i16);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Iterator
    public void remove() {
        int i16 = this.f235963d - 1;
        this.f235963d = i16;
        this.f235964e.removeViewAt(i16);
    }
}
