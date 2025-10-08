package w0;

import j1.d5;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f387842d;

    /* renamed from: e, reason: collision with root package name */
    public int f387843e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f387844f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x0.f2 f387845g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f387846h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0.o f387847i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f387848m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ d5 f387849n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(x0.f2 f2Var, long j16, y0.o oVar, j1.u2 u2Var, d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f387845g = f2Var;
        this.f387846h = j16;
        this.f387847i = oVar;
        this.f387848m = u2Var;
        this.f387849n = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c0 c0Var = new c0(this.f387845g, this.f387846h, this.f387847i, this.f387848m, this.f387849n, continuation);
        c0Var.f387844f = obj;
        return c0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
