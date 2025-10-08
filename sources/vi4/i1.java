package vi4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.WebViewTransHelper;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.ed;
import com.tencent.mm.plugin.webview.ui.tools.vc;
import com.tencent.mm.plugin.webview.ui.tools.wc;
import com.tencent.mm.plugin.webview.ui.tools.xc;
import com.tencent.mm.plugin.webview.ui.tools.yc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.xweb.WebView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class i1 implements n {

    /* renamed from: a, reason: collision with root package name */
    public final ed f382852a;

    public i1(ed webViewUIHelper) {
        kotlin.jvm.internal.o.g(webViewUIHelper, "webViewUIHelper");
        this.f382852a = webViewUIHelper;
    }

    @Override // vi4.n
    public void a(q0 q0Var, String str) {
        ed edVar = this.f382852a;
        if (edVar.f174070e == null) {
            return;
        }
        m2.j("MicroMsg.WebViewUIStyleHelper", "trans tips status is %s, brand:%s", q0Var.name(), str);
        View viewFindViewById = edVar.f174070e.findViewById(R.id.qri);
        if (viewFindViewById == null) {
            m2.s("MicroMsg.WebViewUIStyleHelper", "setTransTipsBarText fail, tipsView is null", null);
            return;
        }
        WebViewTransHelper webViewTransHelper = edVar.f174072g;
        if (webViewTransHelper.f171713f) {
            m2.s("MicroMsg.WebViewUIStyleHelper", "setTransTipsBarText not show transView and ignore", null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        WebViewUI webViewUI = edVar.f174070e;
        c3 c3Var = webViewUI.C1;
        if (c3Var instanceof com.tencent.mm.plugin.webview.core.q0) {
            float f16 = c3Var.f171902l.f270535c;
            if (webViewTransHelper.f171720p) {
                if (viewFindViewById.getParent() instanceof ViewGroup) {
                    ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
                }
                FrameLayout frameLayout = (FrameLayout) edVar.f174070e.findViewById(R.id.f43835u62);
                frameLayout.addView(viewFindViewById);
                frameLayout.setPadding(0, Float.valueOf(edVar.f174069d.getMMDensity() * f16).intValue(), 0, 0);
                viewFindViewById.getViewTreeObserver().addOnGlobalLayoutListener(new yc(edVar, viewFindViewById, f16));
            } else {
                FrameLayout frameLayout2 = (FrameLayout) webViewUI.findViewById(R.id.f43836u63);
                if ((viewFindViewById.getParent() instanceof ViewGroup) && viewFindViewById.getParent() != frameLayout2) {
                    ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
                    frameLayout2.addView(viewFindViewById);
                    edVar.s(f16);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setBackgroundColor(edVar.d());
        TextView textView = (TextView) viewFindViewById.findViewById(R.id.qqq);
        ProgressBar progressBar = (ProgressBar) viewFindViewById.findViewById(R.id.qqr);
        TextView textView2 = (TextView) viewFindViewById.findViewById(R.id.qqo);
        WeImageView weImageView = (WeImageView) viewFindViewById.findViewById(R.id.qqp);
        int iB = is4.a.b(edVar.f174070e, 12);
        yi1.e.f437041a.b(textView2.getParent(), textView2, iB, iB);
        textView2.setOnClickListener(new wc(edVar));
        weImageView.setOnClickListener(new xc(edVar, viewFindViewById, c3Var));
        if (q0Var == q0.f382892d) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "setTransTipsBarText", "(Lcom/tencent/mm/plugin/webview/WebTransTipsStatus;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        edVar.f174070e.hideActionbarLine();
        int iOrdinal = q0Var.ordinal();
        if (iOrdinal == 1) {
            textView.setText(R.string.f49403l72);
            progressBar.setVisibility(0);
            weImageView.setVisibility(8);
        } else if (iOrdinal == 2) {
            textView.setText(x8.K0(str) ? edVar.f174070e.getResources().getString(R.string.f49401l70) : str);
            progressBar.setVisibility(8);
            weImageView.setVisibility(0);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            textView.setText(edVar.f174070e.getResources().getString(R.string.f49402l71));
            progressBar.setVisibility(8);
            weImageView.setVisibility(0);
        }
    }

    @Override // vi4.n
    public void b(n0 action, o0 scene) throws UnsupportedEncodingException {
        String strB;
        String url;
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(scene, "scene");
        ed edVar = this.f382852a;
        MMWebView mMWebView = edVar.f174069d;
        if (mMWebView == null || (url = mMWebView.getUrl()) == null) {
            strB = null;
        } else {
            HashMap map = com.tencent.mm.plugin.webview.webcompt.a.f177548a;
            strB = eo.r0.b(url, rv.f32703b);
        }
        boolean zJ = edVar.j();
        String strC = k2.c(a3.f181960a);
        kotlin.jvm.internal.o.f(strC, "getActualTranslateLanguageIso(...)");
        String str = action.ordinal() + ',' + scene.ordinal() + ',' + strB + ',' + (zJ ? 1 : 0) + ',' + strC;
        m2.j("MicroMsg.WebViewTransHelper", "webTrans reportStr:" + str, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(21129, str);
    }

    @Override // vi4.n
    public void c(String str, Map values) {
        c3 c3Var;
        gj4.m mVarG0;
        kotlin.jvm.internal.o.g(values, "values");
        WebViewUI webViewUI = this.f382852a.f174070e;
        if (webViewUI == null || (c3Var = webViewUI.C1) == null || (mVarG0 = c3Var.g0()) == null) {
            return;
        }
        mVarG0.n(str, values);
    }

    @Override // vi4.n
    public Boolean d() {
        c3 c3Var;
        WebViewUI webViewUI = this.f382852a.f174070e;
        if (webViewUI == null || (c3Var = webViewUI.C1) == null) {
            return null;
        }
        return Boolean.valueOf(c3Var.f171931z0.contains(Integer.valueOf(c3Var.f171903l0)));
    }

    @Override // vi4.n
    public void e(c0 c0Var, d0 d0Var) {
        ed edVar = this.f382852a;
        if (edVar.f174070e == null) {
            return;
        }
        if (edVar.f174072g.f171713f) {
            m2.s("MicroMsg.WebViewUIStyleHelper", "switchTransHelpEntry not show title and ignore", null);
            return;
        }
        c0 c0Var2 = c0.f382826f;
        if (c0Var == c0Var2 && d0Var == d0.f382829d) {
            m2.j("MicroMsg.WebViewUIStyleHelper", "change trans help button Status and Action", null);
            d0Var = d0.f382830e;
            c0Var = c0.f382825e;
        }
        m2.j("MicroMsg.WebViewUIStyleHelper", "trans help button Action: %s, Status: %s", c0Var.name(), d0Var.name());
        if (edVar.f174070e == null) {
            m2.s("MicroMsg.WebViewUIStyleHelper", "showTopBar not ready %s", edVar.f174073h);
        } else if (edVar.f174080o == null) {
            m2.j("MicroMsg.WebViewUIStyleHelper", "init transHelpEntryLayout", null);
            View viewInflate = edVar.f174070e.getLayoutInflater().inflate(R.layout.d_5, (ViewGroup) null);
            edVar.f174080o = viewInflate;
            ed.p(viewInflate, edVar.f174070e.getController());
            ((Button) edVar.f174080o.findViewById(R.id.oin)).setOnClickListener(new vc(edVar));
        }
        TextView textView = (TextView) edVar.f174080o.findViewById(R.id.mv8);
        WeImageView weImageView = (WeImageView) edVar.f174080o.findViewById(R.id.mv7);
        if (d0Var == d0.f382829d) {
            textView.setText(R.string.l6u);
            weImageView.setImageResource(R.raw.icons_outlined_translate);
        } else if (d0Var == d0.f382830e) {
            textView.setText(R.string.l6w);
            weImageView.setImageResource(R.raw.icons_outlined_stoptranslate);
        }
        if (c0Var == c0.f382824d) {
            return;
        }
        if (c0Var == c0Var2) {
            edVar.f174081p = true;
            if (edVar.j()) {
                edVar.g();
            }
            edVar.f174070e.getController().E0(8);
            edVar.f174070e.getController().M.setVisibility(8);
            View view = edVar.f174080o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "switchTransHelpEntry", "(Lcom/tencent/mm/plugin/webview/WebTransHelpButtonAction;Lcom/tencent/mm/plugin/webview/WebTransHelpButtonStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "switchTransHelpEntry", "(Lcom/tencent/mm/plugin/webview/WebTransHelpButtonAction;Lcom/tencent/mm/plugin/webview/WebTransHelpButtonStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (c0Var == c0.f382825e) {
            edVar.f174081p = false;
            View view2 = edVar.f174080o;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "switchTransHelpEntry", "(Lcom/tencent/mm/plugin/webview/WebTransHelpButtonAction;Lcom/tencent/mm/plugin/webview/WebTransHelpButtonStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper", "switchTransHelpEntry", "(Lcom/tencent/mm/plugin/webview/WebTransHelpButtonAction;Lcom/tencent/mm/plugin/webview/WebTransHelpButtonStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            edVar.f174070e.getController().E0(0);
            edVar.o();
            if (edVar.j()) {
                edVar.n();
            }
        }
    }

    @Override // vi4.n
    public Boolean f(int i16) {
        WebViewUI webViewUI = this.f382852a.f174070e;
        if (webViewUI != null) {
            return Boolean.valueOf(webViewUI.isOptionMenuShow(i16));
        }
        return null;
    }

    @Override // vi4.n
    public Context getContext() {
        return this.f382852a.f174070e.getContext();
    }

    @Override // vi4.n
    public androidx.lifecycle.y getLifecycleOwner() {
        return this.f382852a.f174070e;
    }

    @Override // vi4.n
    public WebView getWebView() {
        return this.f382852a.f174069d;
    }
}
