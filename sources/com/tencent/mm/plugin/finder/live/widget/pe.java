package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f112821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f112822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f112823f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ re f112824g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f112825h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe(qp2.f fVar, oh5.l lVar, Context context, re reVar, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f112821d = fVar;
        this.f112822e = lVar;
        this.f112823f = context;
        this.f112824g = reVar;
        this.f112825h = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pe(this.f112821d, this.f112822e, this.f112823f, this.f112824g, this.f112825h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        pe peVar = (pe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        peVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r8)
            qp2.f r8 = r7.f112821d
            r8.b()
            oh5.l r8 = r7.f112822e
            java.lang.Object r0 = r8.f319907d
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            android.content.Context r2 = r7.f112823f
            if (r0 == 0) goto L34
            android.content.res.Resources r8 = r2.getResources()
            r0 = 2131763581(0x7f10217d, float:1.9158271E38)
            java.lang.String r8 = r8.getString(r0)
            tw4.u7.h(r2, r8)
            com.tencent.mm.plugin.finder.live.widget.re r8 = r7.f112824g
            r8.f113041v = r1
            r8.f113042w = r1
            r8.getClass()
            r8.y()
            goto L9a
        L34:
            java.lang.Object r0 = r8.f319908e
            ch0.j r0 = (ch0.j) r0
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L45
            r5 = -200201(0xfffffffffffcf1f7, float:NaN)
            int r0 = r0.f23798f
            if (r0 != r5) goto L45
            r0 = r4
            goto L46
        L45:
            r0 = r3
        L46:
            r5 = 2131763579(0x7f10217b, float:1.9158267E38)
            if (r0 == 0) goto L8f
            com.tencent.mm.ui.widget.dialog.r1 r0 = new com.tencent.mm.ui.widget.dialog.r1
            r0.<init>(r2)
            java.lang.Object r8 = r8.f319908e
            ch0.j r8 = (ch0.j) r8
            if (r8 == 0) goto L67
            java.lang.String r8 = r8.f23799g
            if (r8 == 0) goto L67
            int r6 = r8.length()
            if (r6 <= 0) goto L61
            r3 = r4
        L61:
            if (r3 == 0) goto L64
            r1 = r8
        L64:
            if (r1 == 0) goto L67
            goto L74
        L67:
            android.content.res.Resources r8 = r2.getResources()
            java.lang.String r1 = r8.getString(r5)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.o.f(r1, r8)
        L74:
            r0.g(r1)
            r0.a(r4)
            android.content.res.Resources r8 = r2.getResources()
            r1 = 2131763580(0x7f10217c, float:1.915827E38)
            java.lang.String r8 = r8.getString(r1)
            r0.n(r8)
            r0.p(r4)
            r0.o()
            goto L9a
        L8f:
            android.content.res.Resources r8 = r2.getResources()
            java.lang.String r8 = r8.getString(r5)
            tw4.u7.g(r2, r8)
        L9a:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.pe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
