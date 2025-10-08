package v55;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f378931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Long f378932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f378933f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String str, Long l16, String str2, Continuation continuation) {
        super(2, continuation);
        this.f378931d = str;
        this.f378932e = l16;
        this.f378933f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f378931d, this.f378932e, this.f378933f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v55.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
