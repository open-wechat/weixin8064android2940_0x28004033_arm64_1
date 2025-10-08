package fe2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f228035d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f228036e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f228037f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f228038g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f228039h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(kotlin.jvm.internal.h0 h0Var, l5 l5Var, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f228036e = h0Var;
        this.f228037f = l5Var;
        this.f228038g = str;
        this.f228039h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b5 b5Var = new b5(this.f228036e, this.f228037f, this.f228038g, this.f228039h, continuation);
        b5Var.f228035d = obj;
        return b5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        b5 b5Var = (b5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x01e9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.b5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
