package dq;

/* loaded from: classes10.dex */
public final class i extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f215360a;

    public i(o oVar) {
        this.f215360a = oVar;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        o oVar = this.f215360a;
        Object obj = oVar.f215377c.f215386b.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        Object obj2 = oVar.f215378d.f215386b.get(i17);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        return ((r) obj).b((r) obj2);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        o oVar = this.f215360a;
        return kotlin.jvm.internal.o.b(oVar.f215377c.f215386b.get(i16), oVar.f215378d.f215386b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f215360a.f215378d.f215386b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f215360a.f215377c.f215386b.size();
    }
}
