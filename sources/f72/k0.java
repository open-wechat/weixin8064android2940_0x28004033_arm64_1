package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226289d;

    /* renamed from: e */
    public int f226290e;

    /* renamed from: f */
    public final /* synthetic */ Object f226291f;

    /* renamed from: g */
    public final /* synthetic */ l0 f226292g;

    /* renamed from: h */
    public final /* synthetic */ long f226293h;

    /* renamed from: i */
    public final /* synthetic */ int f226294i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Object obj, l0 l0Var, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226291f = obj;
        this.f226292g = l0Var;
        this.f226293h = j16;
        this.f226294i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f226291f, this.f226292g, this.f226293h, this.f226294i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00f5  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
