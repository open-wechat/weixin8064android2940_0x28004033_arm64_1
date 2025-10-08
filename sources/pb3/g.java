package pb3;

import java.util.List;

/* loaded from: classes4.dex */
public final class g extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f326417a;

    /* renamed from: b, reason: collision with root package name */
    public final List f326418b;

    public g(List oldList, List newList) {
        kotlin.jvm.internal.o.g(oldList, "oldList");
        kotlin.jvm.internal.o.g(newList, "newList");
        this.f326417a = oldList;
        this.f326418b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        Object objY = ph5.n0.Y(this.f326417a, i16);
        Object objY2 = ph5.n0.Y(this.f326418b, i17);
        if (objY == null || objY2 == null) {
            return false;
        }
        return ((d) objY).N((d) objY2);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        Object objY = ph5.n0.Y(this.f326417a, i16);
        Object objY2 = ph5.n0.Y(this.f326418b, i17);
        if (objY == null || objY2 == null) {
            return false;
        }
        return ((d) objY).q0((d) objY2);
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        return null;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f326418b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f326417a.size();
    }
}
