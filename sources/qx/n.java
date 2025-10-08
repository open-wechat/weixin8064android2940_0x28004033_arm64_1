package qx;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f340805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f340805d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        o oVar = this.f340805d;
        sb6.append(oVar.f340806a.s());
        sb6.append('_');
        cn4.e eVar = oVar.f340806a;
        sb6.append(eVar.k());
        sb6.append('_');
        sb6.append(eVar.m());
        sb6.append('_');
        sb6.append(oVar.f340809d);
        return sb6.toString();
    }
}
