package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f335041d;

    /* renamed from: e, reason: collision with root package name */
    public int f335042e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f335043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f335044g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e4 f335045h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.s f335046i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(boolean z16, e4 e4Var, di5.s sVar, Continuation continuation) {
        super(2, continuation);
        this.f335044g = z16;
        this.f335045h = e4Var;
        this.f335046i = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w0 w0Var = new w0(this.f335044g, this.f335045h, this.f335046i, continuation);
        w0Var.f335043f = obj;
        return w0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.w0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
