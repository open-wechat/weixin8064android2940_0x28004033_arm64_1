package hu0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f265089d;

    /* renamed from: e, reason: collision with root package name */
    public Object f265090e;

    /* renamed from: f, reason: collision with root package name */
    public Object f265091f;

    /* renamed from: g, reason: collision with root package name */
    public int f265092g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f265093h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c1 f265094i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(c1 c1Var, Continuation continuation) {
        super(2, continuation);
        this.f265094i = c1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t0 t0Var = new t0(this.f265094i, continuation);
        t0Var.f265093h = obj;
        return t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ea  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00e8 -> B:24:0x00bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x015a -> B:24:0x00bf). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
