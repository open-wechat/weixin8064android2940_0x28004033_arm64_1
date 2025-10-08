package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226314d;

    /* renamed from: e */
    public int f226315e;

    /* renamed from: f */
    public final /* synthetic */ r f226316f;

    /* renamed from: g */
    public final /* synthetic */ long f226317g;

    /* renamed from: h */
    public final /* synthetic */ int f226318h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226316f = rVar;
        this.f226317g = j16;
        this.f226318h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f226316f, this.f226317g, this.f226318h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00cb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
