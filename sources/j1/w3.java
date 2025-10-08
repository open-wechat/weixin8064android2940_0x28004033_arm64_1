package j1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f275833d;

    /* renamed from: e, reason: collision with root package name */
    public int f275834e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f275835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a4 f275836g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.q f275837h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q2 f275838i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(a4 a4Var, di5.q qVar, q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f275836g = a4Var;
        this.f275837h = qVar;
        this.f275838i = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w3 w3Var = new w3(this.f275836g, this.f275837h, this.f275838i, continuation);
        w3Var.f275835f = obj;
        return w3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j1.w3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
