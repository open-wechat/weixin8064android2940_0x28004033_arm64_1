package ci4;

import androidx.recyclerview.widget.b0;
import java.util.List;

/* loaded from: classes9.dex */
public final class o extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f23938a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f23939b;

    public o(List list, List list2) {
        this.f23938a = list;
        this.f23939b = list2;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return kotlin.jvm.internal.o.b(((fi4.g) this.f23938a.get(i16)).f229607a, ((n) this.f23939b.get(i17)).v());
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return ((fi4.g) this.f23938a.get(i16)).f229608b == ((n) this.f23939b.get(i17)).getType();
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f23939b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f23938a.size();
    }
}
