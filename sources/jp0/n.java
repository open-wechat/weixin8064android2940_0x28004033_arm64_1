package jp0;

import android.graphics.Rect;
import androidx.recyclerview.widget.b0;
import java.util.List;

/* loaded from: classes12.dex */
public final class n extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f281672a;

    /* renamed from: b, reason: collision with root package name */
    public final List f281673b;

    public n(List oldList, List newList) {
        kotlin.jvm.internal.o.g(oldList, "oldList");
        kotlin.jvm.internal.o.g(newList, "newList");
        this.f281672a = oldList;
        this.f281673b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        p pVar = (p) this.f281673b.get(i17);
        p pVar2 = (p) this.f281672a.get(i16);
        return kotlin.jvm.internal.o.b(pVar.f281677a, pVar2.f281677a) && pVar.f281678b == pVar2.f281678b && kotlin.jvm.internal.o.b(pVar.f281681e, pVar2.f281681e);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return kotlin.jvm.internal.o.b(((p) this.f281673b.get(i17)).f281677a, ((p) this.f281672a.get(i16)).f281677a);
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        p pVar = (p) this.f281673b.get(i17);
        p pVar2 = (p) this.f281672a.get(i16);
        int iWidth = pVar.f281681e.width();
        int iWidth2 = pVar2.f281681e.width();
        Rect rect = pVar.f281681e;
        Rect rect2 = pVar2.f281681e;
        if (iWidth != iWidth2 && rect.height() != rect2.height()) {
            return o.f281674d;
        }
        if (rect.left == rect2.left && rect.top == rect2.top) {
            return null;
        }
        return o.f281675e;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f281673b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f281672a.size();
    }
}
