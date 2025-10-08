package cz4;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f207200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f207201e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(z zVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f207200d = zVar;
        this.f207201e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f207200d, this.f207201e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cz4.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
