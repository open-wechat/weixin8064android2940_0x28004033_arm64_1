package qi2;

import kotlin.coroutines.Continuation;
import sf2.q6;

/* loaded from: classes2.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f337299d;

    /* renamed from: e */
    public int f337300e;

    /* renamed from: f */
    public final /* synthetic */ i1 f337301f;

    /* renamed from: g */
    public final /* synthetic */ q6 f337302g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(i1 i1Var, q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f337301f = i1Var;
        this.f337302g = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f337301f, this.f337302g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0149  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.d1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
