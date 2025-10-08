package com.tencent.mm.plugin.fav.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f95547d;

    /* renamed from: e, reason: collision with root package name */
    public Object f95548e;

    /* renamed from: f, reason: collision with root package name */
    public int f95549f;

    /* renamed from: g, reason: collision with root package name */
    public int f95550g;

    /* renamed from: h, reason: collision with root package name */
    public int f95551h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p8 f95552i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f95553m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(p8 p8Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f95552i = p8Var;
        this.f95553m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k8(this.f95552i, this.f95553m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f6 A[LOOP:0: B:33:0x00f0->B:35:0x00f6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0095 -> B:31:0x00e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00e7 -> B:31:0x00e9). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.k8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
