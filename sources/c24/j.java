package c24;

import java.util.List;

/* loaded from: classes4.dex */
public final class j extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f19168a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f19169b;

    public j(List list, List list2) {
        this.f19168a = list;
        this.f19169b = list2;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return kotlin.jvm.internal.o.b(this.f19168a.get(i16), this.f19169b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return ((z14.f) this.f19168a.get(i16)).f441068d == ((z14.f) this.f19169b.get(i17)).f441068d;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f19169b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f19168a.size();
    }
}
