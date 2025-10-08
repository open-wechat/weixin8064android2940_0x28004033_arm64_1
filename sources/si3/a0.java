package si3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f356518d;

    /* renamed from: e */
    public int f356519e;

    /* renamed from: f */
    public final /* synthetic */ n0 f356520f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356520f = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f356520f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00da  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.a0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
