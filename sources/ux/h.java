package ux;

import android.content.Context;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f376567d;

    /* renamed from: e, reason: collision with root package name */
    public int f376568e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376569f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f376570g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f376571h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f376572i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, Map map, Context context, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f376569f = str;
        this.f376570g = map;
        this.f376571h = context;
        this.f376572i = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f376569f, this.f376570g, this.f376571h, this.f376572i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r6 = r23
            uh5.a r7 = uh5.a.f373049d
            int r0 = r6.f376568e
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L24
            if (r0 == r3) goto L1c
            if (r0 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r24)
            goto L92
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            java.lang.Object r0 = r6.f376567d
            bd0.p1 r0 = (bd0.p1) r0
            kotlin.ResultKt.throwOnFailure(r24)
            goto L4e
        L24:
            kotlin.ResultKt.throwOnFailure(r24)
            java.lang.Class<b10.y> r0 = b10.y.class
            bv4.m r0 = bv4.n0.c(r0)
            b10.y r0 = (b10.y) r0
            a10.s0 r0 = (a10.s0) r0
            bd0.q r0 = r0.ma()
            bd0.p1 r4 = new bd0.p1
            java.lang.String r5 = "ecs"
            r4.<init>(r0, r5, r1)
            r4.f14380f = r3
            r6.f376567d = r4
            r6.f376568e = r3
            java.lang.String r0 = r6.f376569f
            java.util.Map r3 = r6.f376570g
            java.lang.Object r0 = r4.n(r0, r3, r6)
            if (r0 != r7) goto L4d
            return r7
        L4d:
            r0 = r4
        L4e:
            ux.p r3 = new ux.p
            r3.<init>()
            java.util.List r3 = ph5.b0.c(r3)
            r0.a(r3)
            com.tencent.mm.flutter.ui.FlutterPageStyle r3 = new com.tencent.mm.flutter.ui.FlutterPageStyle
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 4095(0xfff, float:5.738E-42)
            r22 = 0
            r8 = r3
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            android.content.Context r4 = r6.f376571h
            if (r4 != 0) goto L7b
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L7b:
            kotlin.jvm.internal.o.d(r4)
            java.lang.Class<com.tencent.mm.feature.ecs.ui.EcsGiftFlutterUI> r5 = com.tencent.mm.feature.ecs.ui.EcsGiftFlutterUI.class
            r8 = 0
            r6.f376567d = r1
            r6.f376568e = r2
            r1 = r4
            r2 = r3
            r3 = r5
            r4 = r8
            r5 = r23
            java.lang.Object r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 != r7) goto L92
            return r7
        L92:
            ux.l r0 = ux.l.f376608a
            di5.a r0 = r6.f376572i
            if (r0 == 0) goto L9b
            r0.invoke()
        L9b:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ux.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
