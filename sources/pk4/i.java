package pk4;

import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f328018d;

    /* renamed from: e, reason: collision with root package name */
    public int f328019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WebViewUI f328020f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f328021g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f328022h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f328023i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(WebViewUI webViewUI, d0 d0Var, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f328020f = webViewUI;
        this.f328021g = d0Var;
        this.f328022h = z16;
        this.f328023i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f328020f, this.f328021g, this.f328022h, this.f328023i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f328019e
            r2 = 3
            r3 = 2
            boolean r4 = r8.f328022h
            pk4.d0 r5 = r8.f328021g
            r6 = 1
            if (r1 == 0) goto L2c
            if (r1 == r6) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            kotlin.ResultKt.throwOnFailure(r9)
            goto L89
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L24:
            java.lang.Object r1 = r8.f328018d
            com.tencent.mm.ui.widget.MMWebView r1 = (com.tencent.mm.ui.widget.MMWebView) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5d
        L2c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.tencent.mm.plugin.webview.ui.tools.WebViewUI r9 = r8.f328020f
            com.tencent.mm.ui.widget.MMWebView r1 = r9.f173760g
            qy1.d r9 = qy1.d.g()
            com.tencent.mm.repairer.config.webview.RepairerConfigWebViewScreenshotUseXWeb r7 = new com.tencent.mm.repairer.config.webview.RepairerConfigWebViewScreenshotUseXWeb
            r7.<init>()
            int r9 = r9.c(r7)
            if (r9 != r6) goto L44
            r9 = r6
            goto L45
        L44:
            r9 = 0
        L45:
            if (r9 == 0) goto L7d
            r9 = 2022(0x7e6, float:2.833E-42)
            boolean r9 = com.tencent.xweb.z2.k(r9)
            if (r9 == 0) goto L7d
            kotlin.jvm.internal.o.d(r1)
            r8.f328018d = r1
            r8.f328019e = r6
            java.lang.Object r9 = pk4.d0.b(r5, r1, r4, r8)
            if (r9 != r0) goto L5d
            return r0
        L5d:
            pk4.g r9 = (pk4.g) r9
            boolean r2 = r9 instanceof pk4.f
            if (r2 == 0) goto L64
            goto L8b
        L64:
            java.lang.String r9 = "WebviewScreenShotHelper"
            java.lang.String r2 = "genLongScreenShotByXWeb failed, fallback to genLongScreenShot"
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r9, r2, r6)
            kotlin.jvm.internal.o.d(r1)
            r8.f328018d = r6
            r8.f328019e = r3
            java.lang.Object r9 = pk4.d0.a(r5, r1, r4, r8)
            if (r9 != r0) goto L7a
            return r0
        L7a:
            pk4.g r9 = (pk4.g) r9
            goto L8b
        L7d:
            kotlin.jvm.internal.o.d(r1)
            r8.f328019e = r2
            java.lang.Object r9 = pk4.d0.a(r5, r1, r4, r8)
            if (r9 != r0) goto L89
            return r0
        L89:
            pk4.g r9 = (pk4.g) r9
        L8b:
            di5.l r0 = r8.f328023i
            r0.invoke(r9)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: pk4.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
