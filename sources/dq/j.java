package dq;

/* loaded from: classes10.dex */
public final class j extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f215367a;

    public j(o oVar) {
        this.f215367a = oVar;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        o oVar = this.f215367a;
        Object obj = oVar.f215377c.f215387c.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        y0 y0Var = (y0) obj;
        Object obj2 = oVar.f215378d.f215387c.get(i17);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        return b(i16, i17) && y0Var.f215414a.b(((y0) obj2).f215414a);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        o oVar = this.f215367a;
        Object obj = oVar.f215377c.f215387c.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        Object obj2 = oVar.f215378d.f215387c.get(i17);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        r rVar = ((y0) obj).f215414a;
        int i18 = rVar.f215390a;
        r rVar2 = ((y0) obj2).f215414a;
        return i18 == rVar2.f215390a && kotlin.jvm.internal.o.b(rVar, rVar2);
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f215367a.f215378d.f215387c.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f215367a.f215377c.f215387c.size();
    }
}
