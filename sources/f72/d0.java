package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226242d;

    /* renamed from: e */
    public int f226243e;

    /* renamed from: f */
    public final /* synthetic */ Object f226244f;

    /* renamed from: g */
    public final /* synthetic */ e0 f226245g;

    /* renamed from: h */
    public final /* synthetic */ long f226246h;

    /* renamed from: i */
    public final /* synthetic */ int f226247i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Object obj, e0 e0Var, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226244f = obj;
        this.f226245g = e0Var;
        this.f226246h = j16;
        this.f226247i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f226244f, this.f226245g, this.f226246h, this.f226247i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x00d9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
