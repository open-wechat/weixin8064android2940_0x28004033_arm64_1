package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f74969d;

    /* renamed from: e */
    public final /* synthetic */ j4 f74970e;

    /* renamed from: f */
    public final /* synthetic */ oe f74971f;

    /* renamed from: g */
    public final /* synthetic */ o0 f74972g;

    /* renamed from: h */
    public final /* synthetic */ o f74973h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(j4 j4Var, oe oeVar, o0 o0Var, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f74970e = j4Var;
        this.f74971f = oeVar;
        this.f74972g = o0Var;
        this.f74973h = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f74970e, this.f74971f, this.f74972g, this.f74973h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0044  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0037 -> B:31:0x003a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f74969d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
            goto L3a
        Le:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L16:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.mm.plugin.appbrand.jsapi.auth.t3 r7 = new com.tencent.mm.plugin.appbrand.jsapi.auth.t3
            com.tencent.mm.plugin.appbrand.jsapi.auth.h4 r1 = new com.tencent.mm.plugin.appbrand.jsapi.auth.h4
            com.tencent.mm.plugin.appbrand.jsapi.oe r3 = r6.f74971f
            com.tencent.mm.plugin.appbrand.jsapi.auth.o0 r4 = r6.f74972g
            com.tencent.mm.plugin.appbrand.jsapi.auth.j4 r5 = r6.f74970e
            r1.<init>(r5, r3, r4)
            r7.<init>(r1)
            r1 = r6
        L2a:
            java.lang.String r3 = "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.auth.JsApiOperateWXData2.InvokeAction"
            kotlin.jvm.internal.o.e(r7, r3)
            com.tencent.mm.plugin.appbrand.jsapi.auth.f4 r7 = (com.tencent.mm.plugin.appbrand.jsapi.auth.f4) r7
            r1.f74969d = r2
            java.lang.Object r7 = r7.a(r1)
            if (r7 != r0) goto L3a
            return r0
        L3a:
            com.tencent.mm.plugin.appbrand.jsapi.auth.g4 r7 = (com.tencent.mm.plugin.appbrand.jsapi.auth.g4) r7
            com.tencent.mm.plugin.appbrand.jsapi.auth.e4 r3 = com.tencent.mm.plugin.appbrand.jsapi.auth.e4.f74984d
            boolean r3 = kotlin.jvm.internal.o.b(r7, r3)
            if (r3 == 0) goto L2a
            com.tencent.mm.plugin.appbrand.jsapi.auth.o r7 = r1.f74973h
            if (r7 == 0) goto L4b
            r7.a()
        L4b:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.d4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
