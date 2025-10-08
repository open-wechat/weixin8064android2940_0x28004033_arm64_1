package i72;

import kotlin.coroutines.Continuation;
import qb2.h4;

/* loaded from: classes.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267987d;

    /* renamed from: e, reason: collision with root package name */
    public int f267988e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f267989f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xd2.c f267990g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u1 f267991h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f267992i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(h4 h4Var, xd2.c cVar, u1 u1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267989f = h4Var;
        this.f267990g = cVar;
        this.f267991h = u1Var;
        this.f267992i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f267989f, this.f267990g, this.f267991h, this.f267992i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x013c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
