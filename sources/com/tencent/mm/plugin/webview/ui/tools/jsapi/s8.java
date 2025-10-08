package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f175288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b9 f175290f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175291g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f175292h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(String str, b9 b9Var, gj4.y2 y2Var, String str2, Continuation continuation) {
        super(2, continuation);
        this.f175289e = str;
        this.f175290f = b9Var;
        this.f175291g = y2Var;
        this.f175292h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s8(this.f175289e, this.f175290f, this.f175291g, this.f175292h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.tencent.mm.plugin.webview.ui.tools.jsapi.b9] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.tencent.mm.modelsimple.j] */
    /* JADX WARN: Type inference failed for: r9v2, types: [wq4.nh5] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.jsapi.s8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
