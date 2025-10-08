package v53;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f378792d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f378793e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f378793e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f378793e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0183 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v53.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
