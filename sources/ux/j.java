package ux;

import android.content.Context;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f376586d;

    /* renamed from: e, reason: collision with root package name */
    public int f376587e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376588f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f376589g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f376590h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f376591i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, Map map, Context context, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f376588f = str;
        this.f376589g = map;
        this.f376590h = context;
        this.f376591i = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f376588f, this.f376589g, this.f376590h, this.f376591i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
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
            int r0 = r6.f376587e
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L24
            if (r0 == r3) goto L1c
            if (r0 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r24)
            goto L9a
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            java.lang.Object r0 = r6.f376586d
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
            r6.f376586d = r4
            r6.f376587e = r3
            java.lang.String r0 = r6.f376588f
            java.util.Map r5 = r6.f376589g
            java.lang.Object r0 = r4.n(r0, r5, r6)
            if (r0 != r7) goto L4d
            return r7
        L4d:
            r0 = r4
        L4e:
            ux.p r4 = new ux.p
            r4.<init>()
            java.util.List r4 = ph5.b0.c(r4)
            r0.a(r4)
            com.tencent.mm.flutter.ui.FlutterPageStyle r4 = new com.tencent.mm.flutter.ui.FlutterPageStyle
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
            r8 = r4
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r5 = 0
            r4.f64128o = r5
            r4.f64120d = r3
            r3 = -1
            r4.f64121e = r3
            android.content.Context r3 = r6.f376590h
            if (r3 != 0) goto L83
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
        L83:
            kotlin.jvm.internal.o.d(r3)
            java.lang.Class<com.tencent.mm.feature.ecs.ui.EcsGiftFlutterUI> r5 = com.tencent.mm.feature.ecs.ui.EcsGiftFlutterUI.class
            r8 = 0
            r6.f376586d = r1
            r6.f376587e = r2
            r1 = r3
            r2 = r4
            r3 = r5
            r4 = r8
            r5 = r23
            java.lang.Object r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 != r7) goto L9a
            return r7
        L9a:
            ux.l r0 = ux.l.f376608a
            di5.a r0 = r6.f376591i
            if (r0 == 0) goto La3
            r0.invoke()
        La3:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ux.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
