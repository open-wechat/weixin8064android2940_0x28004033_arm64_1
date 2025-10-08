package pk4;

import a15.a1;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MPScreenShotOperationStruct;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.v0;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.xweb.WebView;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import org.json.JSONObject;
import rg0.j1;
import rj1.f0;
import tw4.e1;
import tw4.u7;
import vj.v6;
import vr.b2;
import vr.c2;

/* loaded from: classes6.dex */
public class d0 {

    /* renamed from: a */
    public i7 f328009a;

    /* renamed from: b */
    public final d f328010b = new d(new k());

    /* JADX WARN: Code restructure failed: missing block: B:425:0x032e, code lost:
    
        if (kotlinx.coroutines.j1.b(200, r12) != r15) goto L427;
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x039b: MOVE (r13 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:442:0x0397 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x03a5: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:445:0x03a5 */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0166 A[Catch: all -> 0x01e6, Exception -> 0x01eb, OutOfMemoryError -> 0x01f3, TryCatch #22 {Exception -> 0x01eb, OutOfMemoryError -> 0x01f3, all -> 0x01e6, blocks: (B:332:0x015e, B:334:0x0166, B:339:0x0175), top: B:528:0x015e }] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x01b8 A[Catch: all -> 0x01d4, Exception -> 0x01d8, OutOfMemoryError -> 0x01dc, TRY_LEAVE, TryCatch #18 {Exception -> 0x01d8, OutOfMemoryError -> 0x01dc, all -> 0x01d4, blocks: (B:346:0x01a9, B:349:0x01b8), top: B:536:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0206 A[Catch: all -> 0x03b1, Exception -> 0x03b9, OutOfMemoryError -> 0x03c0, TryCatch #20 {Exception -> 0x03b9, OutOfMemoryError -> 0x03c0, all -> 0x03b1, blocks: (B:377:0x01fe, B:379:0x0206, B:381:0x020c, B:433:0x0346), top: B:532:0x01fe }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x022f A[Catch: all -> 0x02ed, OutOfMemoryError -> 0x02f0, Exception -> 0x0338, TryCatch #4 {Exception -> 0x0338, blocks: (B:385:0x0220, B:386:0x0229, B:388:0x022f, B:390:0x0239, B:394:0x024b, B:395:0x02c4, B:397:0x02ca, B:401:0x02dc, B:403:0x02e0, B:414:0x02f6, B:416:0x02fa, B:420:0x0306, B:421:0x0307, B:422:0x0310), top: B:511:0x0220 }] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0310 A[Catch: all -> 0x02ed, OutOfMemoryError -> 0x02f0, Exception -> 0x0338, TRY_LEAVE, TryCatch #4 {Exception -> 0x0338, blocks: (B:385:0x0220, B:386:0x0229, B:388:0x022f, B:390:0x0239, B:394:0x024b, B:395:0x02c4, B:397:0x02ca, B:401:0x02dc, B:403:0x02e0, B:414:0x02f6, B:416:0x02fa, B:420:0x0306, B:421:0x0307, B:422:0x0310), top: B:511:0x0220 }] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:549:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:551:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:552:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:554:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:555:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:556:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:557:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:352:0x01d1 -> B:528:0x015e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:440:0x038f -> B:441:0x0393). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(pk4.d0 r30, com.tencent.mm.ui.widget.MMWebView r31, boolean r32, kotlin.coroutines.Continuation r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pk4.d0.a(pk4.d0, com.tencent.mm.ui.widget.MMWebView, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b3: MOVE (r8 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:223:0x00b2 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00bc: MOVE (r8 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:226:0x00bb */
    public static final java.lang.Object b(pk4.d0 r26, com.tencent.mm.ui.widget.MMWebView r27, boolean r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pk4.d0.b(pk4.d0, com.tencent.mm.ui.widget.MMWebView, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void c(d0 d0Var, WebViewUI webViewUI, boolean z16, r3 r3Var) {
        d0Var.getClass();
        u7.i(webViewUI, webViewUI.getResources().getString(R.string.n3e), R.raw.icons_filled_error);
        if (z16) {
            webViewUI.f173806x0.o("endCapture", new JSONObject());
        }
        webViewUI.f173815z2 = false;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        webViewUI.H7();
    }

    public static Object i(d0 d0Var, MMWebView mMWebView, int i16, int i17, Continuation continuation, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollContentBy");
        }
        if ((i18 & 1) != 0) {
            i16 = 0;
        }
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        d0Var.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        c0 c0Var = new c0(rVar, mMWebView);
        mMWebView.O0(new b0(rVar, mMWebView, c0Var));
        mMWebView.getView().scrollBy(i16, i17);
        x3.i(c0Var, 200L);
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public static void j(d0 d0Var, MMWebView mMWebView, int i16, int i17, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scrollContentTo");
        }
        if ((i18 & 1) != 0) {
            i16 = mMWebView.getScrollX();
        }
        if ((i18 & 2) != 0) {
            i17 = mMWebView.getScrollY();
        }
        d0Var.getClass();
        mMWebView.getView().scrollTo(i16, i17);
    }

    public final Object d(WebView webView, String str, Rect rect, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        webView.captureLongScreenshot(rect, new j(nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void e(WebViewUI ui6, boolean z16) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        c2 c2Var = (c2) n0.c(c2.class);
        p pVar = new p(ui6, z16, this);
        a1 a1Var = (a1) c2Var;
        a1Var.getClass();
        m2.j(a1.f577r, "setScreenShotShareContentProvider", null);
        a1Var.f587o = pVar;
        if (this.f328009a == null) {
            this.f328009a = new q(this, ui6);
        }
        ((a15.c0) ((b2) n0.c(b2.class))).da(ui6, this.f328009a, Boolean.TRUE);
    }

    public final void f(WebViewUI webViewUI, long j16) {
        kotlin.jvm.internal.o.g(webViewUI, "webViewUI");
        if (!((f0) ((sj1.u) j1.s(sj1.u.class))).n(webViewUI.l7())) {
            m2.j("WebviewScreenShotHelper", "not mp article, dismiss.", null);
            return;
        }
        xi1.b0 b0VarA = xi1.a.f423967a.a(webViewUI.l7());
        MPScreenShotOperationStruct mPScreenShotOperationStruct = new MPScreenShotOperationStruct();
        String strL0 = webViewUI.C1.l0();
        if (strL0 == null) {
            strL0 = webViewUI.t7();
        }
        mPScreenShotOperationStruct.f56038d = mPScreenShotOperationStruct.b("url", strL0, true);
        mPScreenShotOperationStruct.f56039e = b0VarA != null ? b0VarA.f423980c : 0L;
        mPScreenShotOperationStruct.f56040f = b0VarA != null ? b0VarA.f423978a : 0L;
        mPScreenShotOperationStruct.f56041g = b0VarA != null ? b0VarA.f423979b : 0L;
        mPScreenShotOperationStruct.f56042h = j16;
        mPScreenShotOperationStruct.k();
    }

    public void g(WebViewUI webViewUI, boolean z16, boolean z17, di5.l lVar) {
        kotlin.jvm.internal.o.g(webViewUI, "webViewUI");
        f(webViewUI, 1L);
        boolean zN = ((f0) ((sj1.u) j1.s(sj1.u.class))).n(webViewUI.l7());
        d0 d0Var = new d0();
        Bitmap bitmap = webViewUI.f173760g.getBitmap();
        if (bitmap == null) {
            webViewUI.H7();
        } else {
            if (webViewUI.f173809y != null && webViewUI.f173785q1 == null) {
                View view = new View(webViewUI.getContext());
                webViewUI.f173785q1 = view;
                webViewUI.f173809y.addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            webViewUI.f173785q1.bringToFront();
            webViewUI.f173785q1.setBackground(new BitmapDrawable(webViewUI.getResources(), bitmap));
        }
        webViewUI.f173815z2 = true;
        if (zN) {
            webViewUI.f173806x0.o("startCapture", new JSONObject());
        }
        r3 r3VarP = e1.P(webViewUI, webViewUI.getString(R.string.yv), webViewUI.getString(R.string.n3f), true, false, a0.f327996d);
        boolean z18 = zN || z17;
        z zVar = new z(webViewUI, this, zN, r3VarP, lVar, z16, d0Var);
        x0 x0VarB = us4.m.b(webViewUI);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new i(webViewUI, d0Var, z18, zVar, null), 2, null);
    }

    public final void h(WebViewUI webViewUI, String path) {
        kotlin.jvm.internal.o.g(webViewUI, "webViewUI");
        kotlin.jvm.internal.o.g(path, "path");
        if (!((f0) ((sj1.u) j1.s(sj1.u.class))).n(webViewUI.l7())) {
            m2.j("WebviewScreenShotHelper", "not mp article, dismiss.", null);
            return;
        }
        JsapiPermissionWrapper jsapiPermissionWrapperQ7 = webViewUI.q7();
        if (jsapiPermissionWrapperQ7 != null && jsapiPermissionWrapperQ7.d(21) == 10) {
            m2.j("WebviewScreenShotHelper", "permission denied.", null);
            return;
        }
        v6 v6Var = (v6) n0.c(v6.class);
        if (!(v6Var != null && ((xt.s) v6Var).aa())) {
            m2.j("WebviewScreenShotHelper", "saveScreenShotInfoIfMpArticle, switch closed.", null);
            return;
        }
        xi1.b0 b0VarA = xi1.a.f423967a.a(webViewUI.l7());
        char[] cArr = z2.f182641a;
        String strB = z2.b(path.getBytes());
        String strL0 = webViewUI.C1.l0();
        if (strL0 == null) {
            strL0 = webViewUI.t7();
            kotlin.jvm.internal.o.f(strL0, "<get-rawUrl>(...)");
        }
        v0 v0Var = new v0();
        v0Var.field_screenshotPath = path;
        v0Var.field_screenshotMd5 = strB;
        v0Var.field_url = strL0 + "?snipping_id=" + strB;
        v0Var.field_screenshotTime = x8.i1();
        v0Var.field_biz = b0VarA != null ? b0VarA.f423980c : 0L;
        v0Var.field_mid = b0VarA != null ? b0VarA.f423978a : 0L;
        v0Var.field_idx = b0VarA != null ? b0VarA.f423979b : 0L;
        v0Var.field_itemShowType = webViewUI.R;
        com.tencent.mm.storage.x0 x0VarPa = x2.Pa();
        if (x0VarPa == null) {
            return;
        }
        v0 v0Var2 = x0VarPa.get(v0Var, new String[0]) ? v0Var : null;
        if (v0Var2 != null) {
            x0VarPa.update(v0Var2, new String[0]);
        } else {
            x0VarPa.insert(v0Var);
        }
    }
}
