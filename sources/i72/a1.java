package i72;

import kotlin.coroutines.Continuation;
import qb2.h4;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267663d;

    /* renamed from: e, reason: collision with root package name */
    public int f267664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h4 f267665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xd2.c f267666g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u1 f267667h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f267668i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f267669m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(h4 h4Var, xd2.c cVar, u1 u1Var, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f267665f = h4Var;
        this.f267666g = cVar;
        this.f267667h = u1Var;
        this.f267668i = z16;
        this.f267669m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f267665f, this.f267666g, this.f267667h, this.f267668i, this.f267669m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x014a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
