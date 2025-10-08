package xs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f427388d;

    /* renamed from: e */
    public Object f427389e;

    /* renamed from: f */
    public int f427390f;

    /* renamed from: g */
    public /* synthetic */ Object f427391g;

    /* renamed from: h */
    public final /* synthetic */ b2 f427392h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(b2 b2Var, Continuation continuation) {
        super(2, continuation);
        this.f427392h = b2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j1 j1Var = new j1(this.f427392h, continuation);
        j1Var.f427391g = obj;
        return j1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0174  */
    /* JADX WARN: Type inference failed for: r1v10, types: [di5.a] */
    /* JADX WARN: Type inference failed for: r6v6, types: [di5.a] */
    /* JADX WARN: Type inference failed for: r7v6, types: [di5.a] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xs0.j1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
