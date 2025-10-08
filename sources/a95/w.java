package a95;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f1959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f1960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c95.a f1961f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a1 a1Var, c95.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f1960e = a1Var;
        this.f1961f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f1960e, this.f1961f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a95.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
