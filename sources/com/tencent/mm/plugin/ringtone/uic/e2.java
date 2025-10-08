package com.tencent.mm.plugin.ringtone.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f149062d;

    /* renamed from: e, reason: collision with root package name */
    public Object f149063e;

    /* renamed from: f, reason: collision with root package name */
    public Object f149064f;

    /* renamed from: g, reason: collision with root package name */
    public Object f149065g;

    /* renamed from: h, reason: collision with root package name */
    public int f149066h;

    /* renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f149067i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g2 f149068m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f149069n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ cm3.i f149070o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(g2 g2Var, boolean z16, cm3.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f149068m = g2Var;
        this.f149069n = z16;
        this.f149070o = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e2 e2Var = new e2(this.f149068m, this.f149069n, this.f149070o, continuation);
        e2Var.f149067i = obj;
        return e2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01af  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ringtone.uic.e2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
