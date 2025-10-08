package s1;

import j1.u2;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f351386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f351387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f351388f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(u2 u2Var, Object obj, s sVar) {
        super(0);
        this.f351386d = u2Var;
        this.f351387e = obj;
        this.f351388f = sVar;
    }

    @Override // di5.a
    public final Object invoke() {
        x xVar = (x) this.f351386d.getValue();
        d dVar = new d(this.f351388f);
        a0 a0Var = (a0) xVar;
        a0Var.getClass();
        return a0Var.f351381a.invoke(dVar, this.f351387e);
    }
}
