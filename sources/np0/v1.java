package np0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f313230d;

    /* renamed from: e, reason: collision with root package name */
    public Object f313231e;

    /* renamed from: f, reason: collision with root package name */
    public int f313232f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j2 f313233g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(j2 j2Var, pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f313233g = j2Var;
        this.f313234h = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f313233g, this.f313234h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: np0.v1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
