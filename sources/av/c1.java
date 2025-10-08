package av;

import android.content.Context;
import kotlin.coroutines.Continuation;
import yt.f3;
import yt.g3;

/* loaded from: classes11.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f9395d;

    /* renamed from: e, reason: collision with root package name */
    public int f9396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ if5.k f9397f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f9398g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f3 f9399h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g3 f9400i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(if5.k kVar, Context context, f3 f3Var, g3 g3Var, Continuation continuation) {
        super(2, continuation);
        this.f9397f = kVar;
        this.f9398g = context;
        this.f9399h = f3Var;
        this.f9400i = g3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f9397f, this.f9398g, this.f9399h, this.f9400i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            r28 = this;
            r9 = r28
            uh5.a r10 = uh5.a.f373049d
            int r0 = r9.f9396e
            r11 = 0
            r1 = 2
            r12 = 1
            if (r0 == 0) goto L26
            if (r0 == r12) goto L1e
            if (r0 != r1) goto L16
            kotlin.ResultKt.throwOnFailure(r29)
            r0 = r29
            goto Lb1
        L16:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1e:
            java.lang.Object r0 = r9.f9395d
            bd0.p1 r0 = (bd0.p1) r0
            kotlin.ResultKt.throwOnFailure(r29)
            goto L62
        L26:
            kotlin.ResultKt.throwOnFailure(r29)
            java.lang.Class<b10.y> r0 = b10.y.class
            bv4.m r0 = bv4.n0.c(r0)
            b10.y r0 = (b10.y) r0
            a10.s0 r0 = (a10.s0) r0
            bd0.q r0 = r0.ma()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if5.k r3 = r9.f9397f
            byte[] r3 = r3.toByteArray()
            java.lang.String r4 = "toByteArray(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.String r4 = "poiInfo"
            r2.put(r4, r3)
            bd0.p1 r3 = new bd0.p1
            java.lang.String r4 = "biz"
            r3.<init>(r0, r4, r11)
            r9.f9395d = r3
            r9.f9396e = r12
            java.lang.String r0 = "poi_selector"
            java.lang.Object r0 = r3.n(r0, r2, r9)
            if (r0 != r10) goto L61
            return r10
        L61:
            r0 = r3
        L62:
            pv.l3 r2 = new pv.l3
            r2.<init>()
            av.b1 r3 = new av.b1
            yt.g3 r4 = r9.f9400i
            r3.<init>(r4)
            r2.f330919e = r3
            java.util.List r2 = ph5.b0.c(r2)
            r0.a(r2)
            com.tencent.mm.flutter.ui.FlutterPageStyle r2 = new com.tencent.mm.flutter.ui.FlutterPageStyle
            r14 = 1
            r15 = -1
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 3556(0xde4, float:4.983E-42)
            r27 = 0
            r13 = r2
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            android.content.Context r3 = r9.f9398g
            java.lang.Class<com.tencent.mm.plugin.brandservice.ui.flutter.BizPortraitFlutterViewActivity> r4 = com.tencent.mm.plugin.brandservice.ui.flutter.BizPortraitFlutterViewActivity.class
            r5 = 0
            r6 = 0
            r7 = 24
            r8 = 0
            r9.f9395d = r11
            r9.f9396e = r1
            r1 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r28
            java.lang.Object r0 = bd0.p1.m(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r10) goto Lb1
            return r10
        Lb1:
            android.content.Intent r0 = (android.content.Intent) r0
            yt.f3 r1 = r9.f9399h
            if (r1 == 0) goto Lcc
            com.tencent.mm.plugin.appbrand.jsapi.biz.h r1 = (com.tencent.mm.plugin.appbrand.jsapi.biz.h) r1
            if (r0 == 0) goto Lcc
            com.tencent.mm.ipcinvoker.r r1 = r1.f75480a
            if (r1 == 0) goto Lcc
            com.tencent.mm.plugin.appbrand.jsapi.biz.JsApiChooseBizPoi$BizPoiResponse r2 = new com.tencent.mm.plugin.appbrand.jsapi.biz.JsApiChooseBizPoi$BizPoiResponse
            com.tencent.mm.plugin.appbrand.jsapi.biz.JsApiChooseBizPoi$BizPoiLaunchResponse r3 = new com.tencent.mm.plugin.appbrand.jsapi.biz.JsApiChooseBizPoi$BizPoiLaunchResponse
            r3.<init>(r0)
            r2.<init>(r12, r3, r11)
            r1.a(r2)
        Lcc:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: av.c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
