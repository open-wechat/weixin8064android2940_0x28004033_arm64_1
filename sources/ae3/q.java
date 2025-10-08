package ae3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ boolean f2733d;

    /* renamed from: e */
    public final /* synthetic */ String f2734e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z16, String str, Continuation continuation) {
        super(2, continuation);
        this.f2733d = z16;
        this.f2734e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f2733d, this.f2734e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ae3.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
