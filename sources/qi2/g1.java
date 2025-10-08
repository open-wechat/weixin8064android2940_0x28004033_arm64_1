package qi2;

import kotlin.coroutines.Continuation;
import sf2.q6;

/* loaded from: classes2.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f337320d;

    /* renamed from: e, reason: collision with root package name */
    public int f337321e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f337322f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q6 f337323g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(i1 i1Var, q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f337322f = i1Var;
        this.f337323g = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f337322f, this.f337323g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x014f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.g1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
