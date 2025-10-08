package l32;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import sf2.q6;

/* loaded from: classes2.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f295548d;

    /* renamed from: e, reason: collision with root package name */
    public int f295549e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f295550f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q6 f295551g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, q6 q6Var, Continuation continuation) {
        super(2, continuation);
        this.f295550f = i0Var;
        this.f295551g = q6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f295550f, this.f295551g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0110  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l32.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
