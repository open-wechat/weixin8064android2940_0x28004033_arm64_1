package am1;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class s0 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4422a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4423b;

    public s0(ArrayList oldList, ArrayList newList) {
        kotlin.jvm.internal.o.g(oldList, "oldList");
        kotlin.jvm.internal.o.g(newList, "newList");
        this.f4422a = oldList;
        this.f4423b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        String str = (String) ph5.n0.Y(this.f4422a, i16);
        return str != null && kotlin.jvm.internal.o.b(str, (String) ph5.n0.Y(this.f4423b, i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return a(i16, i17);
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f4423b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f4422a.size();
    }
}
