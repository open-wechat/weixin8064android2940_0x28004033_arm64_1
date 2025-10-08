package aa2;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f2050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(1);
        this.f2050d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            t tVar = this.f2050d;
            com.tencent.mm.plugin.finder.live.widget.d0.h(tVar, false, 1, null);
            tVar.I.invoke(Boolean.TRUE);
            ld2.u.p(tVar.H, null, null, new r(tVar, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
