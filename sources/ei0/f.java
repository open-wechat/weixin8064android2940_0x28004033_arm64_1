package ei0;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f221395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f221396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v0 f221397f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16, byte[] bArr, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f221395d = i16;
        this.f221396e = bArr;
        this.f221397f = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f221395d, this.f221396e, this.f221397f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x019e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
