package f74;

import gf5.kb0;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226723d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226724e;

    /* renamed from: f, reason: collision with root package name */
    public int f226725f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u7 f226726g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kb0 f226727h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(u7 u7Var, kb0 kb0Var, Continuation continuation) {
        super(2, continuation);
        this.f226726g = u7Var;
        this.f226727h = kb0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h6(this.f226726g, this.f226727h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e1 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.h6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
