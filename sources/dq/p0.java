package dq;

import java.util.List;

/* loaded from: classes10.dex */
public final class p0 extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f215383a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f215384b;

    public p0(List list, List list2) {
        this.f215383a = list;
        this.f215384b = list2;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return ((u0) this.f215383a.get(i16)).a(this.f215384b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return kotlin.jvm.internal.o.b(this.f215383a.get(i16), this.f215384b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f215384b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f215383a.size();
    }
}
