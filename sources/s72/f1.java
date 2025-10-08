package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f352936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f352937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f352938f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(long j16, g1 g1Var, Continuation continuation) {
        super(2, continuation);
        this.f352937e = j16;
        this.f352938f = g1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f352937e, this.f352938f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
