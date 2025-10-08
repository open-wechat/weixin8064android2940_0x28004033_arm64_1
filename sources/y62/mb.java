package y62;

import kotlin.coroutines.Continuation;
import wq4.rg1;

/* loaded from: classes3.dex */
public final class mb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431247d;

    /* renamed from: e, reason: collision with root package name */
    public Object f431248e;

    /* renamed from: f, reason: collision with root package name */
    public int f431249f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rg1 f431250g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ub f431251h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb(rg1 rg1Var, ub ubVar, Continuation continuation) {
        super(2, continuation);
        this.f431250g = rg1Var;
        this.f431251h = ubVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mb(this.f431250g, this.f431251h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01f0 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.mb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
