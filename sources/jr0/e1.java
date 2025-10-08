package jr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282536d;

    /* renamed from: e, reason: collision with root package name */
    public int f282537e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282538f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f282539g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(z7 z7Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f282538f = z7Var;
        this.f282539g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f282538f, this.f282539g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:7:0x0015, B:22:0x0058, B:24:0x005c, B:25:0x005f, B:12:0x0025, B:18:0x0045, B:15:0x002f), top: B:66:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0126  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.e1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
