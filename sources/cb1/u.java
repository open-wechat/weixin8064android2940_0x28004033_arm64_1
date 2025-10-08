package cb1;

/* loaded from: classes8.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f21677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(1);
        this.f21677d = vVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        v vVar = this.f21677d;
        lifecycle.b(new r(vVar));
        s sVar = new s(vVar);
        lifecycle.f279559e.put(r11.b.FOREGROUND, sVar);
        lifecycle.c(new t(vVar));
        return oh5.f0.f319900a;
    }
}
