package u75;

import android.content.Context;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f370961e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f370962f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f370963g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlutterPageStyle f370964h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f370965i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(boolean z16, boolean z17, Context context, FlutterPageStyle flutterPageStyle, boolean z18, Continuation continuation) {
        super(2, continuation);
        this.f370961e = z16;
        this.f370962f = z17;
        this.f370963g = context;
        this.f370964h = flutterPageStyle;
        this.f370965i = z18;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f370961e, this.f370962f, this.f370963g, this.f370964h, this.f370965i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f370960d
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r14)
            goto Ld4
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lb7
        L22:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L38
        L26:
            kotlin.ResultKt.throwOnFailure(r14)
            u75.t2 r14 = u75.t2.f371180d
            u75.t2.f371194u = r5
            u75.t2 r14 = u75.t2.f371180d
            r13.f370960d = r5
            java.lang.Object r14 = u75.t2.l(r14, r13)
            if (r14 != r0) goto L38
            return r0
        L38:
            bd0.p1 r14 = u75.t2.f371181e
            if (r14 == 0) goto Lb7
            boolean r1 = r13.f370961e
            if (r1 == 0) goto L43
            java.lang.String r1 = "mt_talking_page"
            goto L46
        L43:
            java.lang.String r1 = "talking_page"
        L46:
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>()
            boolean r7 = r13.f370965i
            u75.t2 r8 = u75.t2.f371180d
            android.util.Size r8 = r8.s()
            int r9 = r8.getWidth()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            java.lang.String r9 = "width"
            r6.put(r9, r10)
            int r8 = r8.getHeight()
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
            java.lang.String r8 = "height"
            r6.put(r8, r9)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            java.lang.String r8 = "newInComing"
            r6.put(r8, r7)
            rj.v r7 = new rj.v
            rg0.m r8 = rg0.j1.b()
            int r8 = r8.h()
            r7.<init>(r8)
            long r7 = r7.longValue()
            java.lang.Long r9 = new java.lang.Long
            r9.<init>(r7)
            java.lang.String r7 = "selfUin"
            r6.put(r7, r9)
            v55.c1 r7 = v55.c1.f378898a
            com.tencent.mm.repairer.config.ilink_voip.RepairerConfigILinkVoIPShowDebugInfo r8 = new com.tencent.mm.repairer.config.ilink_voip.RepairerConfigILinkVoIPShowDebugInfo
            r8.<init>()
            int r7 = r7.g(r8)
            if (r7 != r5) goto La3
            goto La4
        La3:
            r5 = r2
        La4:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.String r7 = "showDebugInfo"
            r6.put(r7, r5)
            r13.f370960d = r4
            java.lang.Object r14 = r14.n(r1, r6, r13)
            if (r14 != r0) goto Lb7
            return r0
        Lb7:
            boolean r14 = r13.f370962f
            if (r14 == 0) goto Ld4
            bd0.p1 r4 = u75.t2.f371181e
            if (r4 == 0) goto Ld4
            android.content.Context r5 = r13.f370963g
            com.tencent.mm.flutter.ui.FlutterPageStyle r6 = r13.f370964h
            java.lang.Class<com.tencent.mm.plugin.voip.ui.VideoActivity> r7 = com.tencent.mm.plugin.voip.ui.VideoActivity.class
            r8 = 0
            r9 = 0
            r11 = 24
            r12 = 0
            r13.f370960d = r3
            r10 = r13
            java.lang.Object r14 = bd0.p1.u(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto Ld4
            return r0
        Ld4:
            u75.t2 r14 = u75.t2.f371180d
            u75.t2.f371194u = r2
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.g2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
