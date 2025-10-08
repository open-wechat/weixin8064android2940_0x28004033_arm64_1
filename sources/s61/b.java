package s61;

import com.tencent.mm.plugin.appbrand.y;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public int f352134d;

    /* renamed from: e */
    public final /* synthetic */ a f352135e;

    /* renamed from: f */
    public final /* synthetic */ int f352136f;

    /* renamed from: g */
    public final /* synthetic */ int f352137g;

    /* renamed from: h */
    public final /* synthetic */ int f352138h;

    /* renamed from: i */
    public final /* synthetic */ int f352139i;

    /* renamed from: m */
    public final /* synthetic */ int f352140m;

    /* renamed from: n */
    public final /* synthetic */ int f352141n;

    /* renamed from: o */
    public final /* synthetic */ long f352142o;

    /* renamed from: p */
    public final /* synthetic */ y f352143p;

    /* renamed from: q */
    public final /* synthetic */ int f352144q;

    /* renamed from: r */
    public final /* synthetic */ c f352145r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, int i16, int i17, int i18, int i19, int i26, int i27, long j16, y yVar, int i28, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f352135e = aVar;
        this.f352136f = i16;
        this.f352137g = i17;
        this.f352138h = i18;
        this.f352139i = i19;
        this.f352140m = i26;
        this.f352141n = i27;
        this.f352142o = j16;
        this.f352143p = yVar;
        this.f352144q = i28;
        this.f352145r = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f352135e, this.f352136f, this.f352137g, this.f352138h, this.f352139i, this.f352140m, this.f352141n, this.f352142o, this.f352143p, this.f352144q, this.f352145r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x007f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws org.json.JSONException, java.io.IOException {
        /*
            r14 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r14.f352134d
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r15)
            goto L38
        Le:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L16:
            kotlin.ResultKt.throwOnFailure(r15)
            s61.a r15 = r14.f352135e
            if (r15 == 0) goto L3b
            int r5 = r14.f352136f
            int r6 = r14.f352137g
            int r7 = r14.f352138h
            int r8 = r14.f352139i
            int r9 = r14.f352140m
            int r10 = r14.f352141n
            long r11 = r14.f352142o
            r14.f352134d = r2
            r4 = r15
            s61.k r4 = (s61.k) r4
            r13 = r14
            java.lang.Object r15 = r4.b(r5, r6, r7, r8, r9, r10, r11, r13)
            if (r15 != r0) goto L38
            return r0
        L38:
            android.graphics.Bitmap r15 = (android.graphics.Bitmap) r15
            goto L3c
        L3b:
            r15 = r3
        L3c:
            oh5.f0 r0 = oh5.f0.f319900a
            s61.c r1 = r14.f352145r
            int r2 = r14.f352144q
            com.tencent.mm.plugin.appbrand.y r4 = r14.f352143p
            java.lang.String r5 = "Luggage.JsApiOperateSnapshotWebView"
            if (r15 != 0) goto L7f
            java.lang.String r15 = "takeSnapshot fail, bitmap is null"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r15, r3)
            r1.getClass()
            boolean r15 = android.text.TextUtils.isEmpty(r3)
            if (r15 == 0) goto L59
            java.lang.String r3 = "fail:internal error"
        L59:
            if (r3 != 0) goto L5d
            java.lang.String r3 = ""
        L5d:
            java.lang.String r15 = com.tencent.mm.sdk.platformtools.z.f182616a
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>()
            java.lang.String r5 = "errno"
            r6 = 4
            r15.put(r5, r6)     // Catch: java.lang.Exception -> L6b
            goto L77
        L6b:
            r5 = move-exception
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r6 = "MicroMsg.AppBrandJsApi"
            java.lang.String r7 = "makeReturnJson with JSONObject, put errno, e=%s"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r7, r5)
        L77:
            java.lang.String r15 = r1.u(r3, r15)
            r4.a(r2, r15)
            return r0
        L7f:
            int r6 = r15.getByteCount()
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocateDirect(r6)
            r7 = 0
            r6.position(r7)
            r15.copyPixelsToBuffer(r6)
            r6.position(r7)
            ne.j0 r7 = ne.j0.f310591a
            r7.c(r15)
            int r7 = r15.getWidth()
            int r8 = r15.getHeight()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "takeSnapshot ok, bitmap is width: "
            r9.<init>(r10)
            int r10 = r15.getWidth()
            r9.append(r10)
            java.lang.String r10 = ", height:"
            r9.append(r10)
            int r15 = r15.getHeight()
            r9.append(r15)
            java.lang.String r15 = r9.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r15, r3)
            f51.d r15 = f51.f.f225946a
            oh5.l r3 = new oh5.l
            java.lang.String r5 = "data"
            r3.<init>(r5, r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            oh5.l r6 = new oh5.l
            java.lang.String r7 = "width"
            r6.<init>(r7, r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            oh5.l r7 = new oh5.l
            java.lang.String r8 = "height"
            r7.<init>(r8, r5)
            oh5.l[] r3 = new oh5.l[]{r3, r6, r7}
            java.util.Map r3 = ph5.c1.j(r3)
            java.lang.String r15 = r1.w(r4, r15, r3)
            r4.a(r2, r15)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s61.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
