package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import wq4.l8;
import wq4.m8;
import wq4.r8;
import wq4.s8;

/* loaded from: classes13.dex */
public final class y5 extends WebViewKeyboardLinearLayout {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f177441p1 = 0;
    public final MMEditText A;
    public final ListView B;
    public final View C;
    public final View D;
    public final TextView E;
    public final TextView F;
    public final TextView G;
    public k5 H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f177442J;
    public int K;
    public int L;
    public int M;
    public String N;
    public String P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public long U;
    public int V;
    public WeakReference W;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f177443l1;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f177444p0;

    /* renamed from: u, reason: collision with root package name */
    public final WebViewUI f177445u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f177446v;

    /* renamed from: w, reason: collision with root package name */
    public final WebViewKeyboardLinearLayout f177447w;

    /* renamed from: x, reason: collision with root package name */
    public final View f177448x;

    /* renamed from: x0, reason: collision with root package name */
    public int f177449x0;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f177450y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f177451y0;

    /* renamed from: z, reason: collision with root package name */
    public final Button f177452z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(WebViewUI webView, boolean z16, Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(webView, "webView");
        kotlin.jvm.internal.o.g(context, "context");
        this.f177445u = webView;
        this.f177446v = z16;
        View viewInflate = View.inflate(context, R.layout.c2o, this);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout");
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = (WebViewKeyboardLinearLayout) viewInflate;
        this.f177447w = webViewKeyboardLinearLayout;
        View viewFindViewById = findViewById(R.id.jsf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f177448x = viewFindViewById;
        this.f177450y = oh5.h.a(new x5(this));
        View viewFindViewById2 = findViewById(R.id.jsg);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.jsi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        Button button = (Button) viewFindViewById3;
        this.f177452z = button;
        View viewFindViewById4 = findViewById(R.id.jsh);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMEditText mMEditText = (MMEditText) viewFindViewById4;
        this.A = mMEditText;
        View viewFindViewById5 = findViewById(R.id.ash);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.B = (ListView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.jst);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.C = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.jss);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.D = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.asi);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.E = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.jsk);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.F = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.asj);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById10;
        this.G = textView;
        this.I = -1;
        this.N = "";
        this.P = "";
        this.W = new WeakReference(this);
        getSayFooter().setMMEditText(mMEditText);
        getSayFooter().setVisibility(8);
        mMEditText.setOnClickListener(new t4(this));
        mMEditText.setOnLongClickListener(new u4(this));
        webViewKeyboardLinearLayout.setOnTouchListener(new v4(this));
        viewFindViewById6.setOnClickListener(w4.f177420d);
        int rootHeight = getRootHeight();
        if (rootHeight > 0) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById6.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams.height = rootHeight;
            viewFindViewById6.setLayoutParams(layoutParams);
        }
        if (!com.tencent.mm.sdk.platformtools.d2.j(context)) {
            q(2);
        }
        weImageView.setOnClickListener(new x4(this));
        button.setOnClickListener(new y4(this));
        mMEditText.addTextChangedListener(new z4(this));
        Editable text = mMEditText.getText();
        kotlin.jvm.internal.o.f(text, "getText(...)");
        button.setEnabled(text.length() > 0);
        mMEditText.setOnTouchListener(new a5(this));
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getNavHeightByDisplay() {
        Point pointB = nk.b(getContext());
        Window window = this.f177445u.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        Rect rect = new Rect();
        if (decorView != null) {
            decorView.getWindowVisibleDisplayFrame(rect);
        }
        int keyBoardHeight = (pointB.y - rect.bottom) - this.f177447w.getKeyBoardHeight();
        return keyBoardHeight < 0 ? nk.c(getContext()) : keyBoardHeight;
    }

    private final int getReplyHeight() {
        if (this.L != 0) {
            return is4.a.b(getContext(), 38);
        }
        return 0;
    }

    private final int getRootHeight() {
        return is4.a.b(getContext(), g61.c.CTRL_INDEX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MPSmileyFooter getSayFooter() {
        Object value = ((oh5.n) this.f177450y).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MPSmileyFooter) value;
    }

    public static final void j(y5 y5Var) {
        y5Var.A.requestFocus();
        if (y5Var.getSayFooter().d()) {
            MPSmileyFooter sayFooter = y5Var.getSayFooter();
            sayFooter.f176877g.h();
            sayFooter.f176877g.setVisibility(8);
            sayFooter.setVisibility(8);
        }
        if (!com.tencent.mm.sdk.platformtools.d2.j(y5Var.getContext())) {
            MPSmileyFooter sayFooter2 = y5Var.getSayFooter();
            if (!sayFooter2.d()) {
                sayFooter2.setVisibility(8);
            }
        }
        y5Var.C.postInvalidate();
    }

    public static final void k(y5 y5Var, int i16) {
        if (i16 <= 0) {
            y5Var.getClass();
        } else if (com.tencent.mm.sdk.platformtools.d2.e(y5Var.getContext()) != 2) {
            y5Var.n(i16);
        }
    }

    private final void setRootHeight(int i16) {
        View view = this.C;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = o(i16);
        view.setLayoutParams(layoutParams);
        int i17 = layoutParams.height;
        if (com.tencent.mm.sdk.platformtools.d2.j(getContext())) {
            this.K = i17;
        }
        com.tencent.mm.sdk.platformtools.r4.M("MPWriteCommentLayout").x("MPWriteCommentRootHeight", i17);
    }

    public final void getAppMsgCommentList() {
        l8 l8Var = new l8();
        l8Var.f403830d = this.N;
        if (this.f177444p0) {
            return;
        }
        int i16 = this.f177449x0;
        l8Var.f403831e = i16;
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MPWriteCommentLayout", "no more my comment", null);
            return;
        }
        this.f177444p0 = true;
        l8Var.f403832f = 2;
        l8Var.f403833g = this.Q;
        l8Var.f403834h = this.R;
        l8Var.f403836m = this.S;
        l8Var.f403837n = "" + this.V;
        l8Var.f403835i = this.T;
        l8Var.f403838o = this.U;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = l8Var;
        lVar.f66575b = new m8();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/appmsg/appmsg_comment_list";
        lVar.f66577d = 2866;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new r5(this));
        vj4.a.c(7);
    }

    public final l5 getCallback() {
        return null;
    }

    public final long getCommentTopicId() {
        return this.U;
    }

    public final int getEnterId() {
        return this.T;
    }

    public final int getItemShowType() {
        return this.S;
    }

    public final int getMinHeaderHeight() {
        return this.M;
    }

    public final int getMyCommentOffset() {
        return this.f177449x0;
    }

    public final int getScene() {
        return this.Q;
    }

    public final int getSubScene() {
        return this.R;
    }

    public final int getTimeLineSessionId() {
        return this.V;
    }

    public final String getTitle() {
        return this.P;
    }

    public final String getUrl() {
        return this.N;
    }

    public final WeakReference<y5> getWeakThis$plugin_webview_release() {
        return this.W;
    }

    public final WebViewUI getWebView() {
        return this.f177445u;
    }

    public final void n(int i16) {
        View view = this.C;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        int height = i16 + this.A.getHeight() + this.f177448x.getHeight() + getNavHeightByDisplay() + is4.a.b(getContext(), is4.a.c(getContext(), 60) + 16) + getReplyHeight();
        layoutParams.height = height;
        layoutParams.height = o(height);
        view.setLayoutParams(layoutParams);
        int i17 = layoutParams.height;
        if (com.tencent.mm.sdk.platformtools.d2.j(getContext())) {
            this.K = i17;
        }
        com.tencent.mm.sdk.platformtools.r4.M("MPWriteCommentLayout").x("MPWriteCommentRootHeight", i17);
    }

    public final int o(int i16) {
        int iH = nk.h(getContext());
        int i17 = nk.b(getContext()).y;
        int i18 = i17 - iH;
        if (i16 > i18) {
            return i18;
        }
        if (this.M <= 0) {
            return i16;
        }
        int iB = is4.a.b(getContext(), 20);
        int i19 = this.M;
        return i16 < ((i17 - i19) - iH) + iB ? (i18 - i19) + iB : i16;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        q(newConfig.orientation);
        if (getSayFooter().d()) {
            MPSmileyFooter sayFooter = getSayFooter();
            sayFooter.f176877g.h();
            sayFooter.f176877g.setVisibility(8);
            sayFooter.setVisibility(8);
        }
    }

    public final void p(boolean z16) {
        if (this.L != 0) {
            this.L = 0;
            if (z16) {
                q(com.tencent.mm.sdk.platformtools.d2.e(getContext()));
            }
        }
        TextView textView = this.G;
        textView.setText("");
        textView.setVisibility(8);
        this.A.setHint(getContext().getString(R.string.anu));
        this.F.setText(getContext().getString(R.string.ans));
    }

    public final void q(int i16) {
        MMEditText mMEditText = this.A;
        if (i16 == 2) {
            setRootHeight(nk.b(getContext()).y - nk.h(getContext()));
            mMEditText.setMinLines(3);
            return;
        }
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = this.f177447w;
        if (webViewKeyboardLinearLayout.f173717n) {
            n(webViewKeyboardLinearLayout.getKeyBoardHeight());
        } else {
            int i17 = this.K;
            if (i17 != 0) {
                setRootHeight(i17);
            } else {
                n(0);
            }
        }
        mMEditText.setMinLines(5);
    }

    public final void r(r8 req) {
        kotlin.jvm.internal.o.g(req, "req");
        req.f408843m = this.Q;
        req.f408844n = this.R;
        req.f408837d = this.N;
        req.f408842i = this.P;
        req.f408839f = System.currentTimeMillis();
        req.f408846p = this.S;
        req.f408847q = "" + this.V;
        req.f408845o = this.T;
        req.f408848r = this.U;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = req;
        lVar.f66575b = new s8();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/appmsg/appmsg_operate_comment";
        lVar.f66577d = 2617;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new p5(this));
        vk4.h hVar = vk4.h.f384002a;
        String string = getContext().getString(R.string.f46576zq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        WebViewUI webViewUI = this.f177445u;
        webViewUI.I2 = hVar.a(string, context, webViewUI.I2);
    }

    public final void s(int i16) {
        String queryParameter = Uri.parse(this.N).getQueryParameter("clicktime");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.N);
        sb6.append(",");
        sb6.append(this.Q);
        sb6.append(",");
        if (x8.K0(queryParameter)) {
            queryParameter = "";
        }
        sb6.append(queryParameter);
        sb6.append(",");
        sb6.append(i16);
        sb6.append(",");
        sb6.append(System.currentTimeMillis());
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(19265, sb6.toString());
    }

    public final void setCallback(l5 l5Var) {
    }

    public final void setCommentTopicId(long j16) {
        this.U = j16;
    }

    public final void setEnterId(int i16) {
        this.T = i16;
    }

    public final void setItemShowType(int i16) {
        this.S = i16;
    }

    public final void setMinHeaderHeight(int i16) {
        this.M = i16;
    }

    public final void setMyCommentOffset(int i16) {
        this.f177449x0 = i16;
    }

    public final void setScene(int i16) {
        this.Q = i16;
    }

    public final void setSubScene(int i16) {
        this.R = i16;
    }

    public final void setTimeLineSessionId(int i16) {
        this.V = i16;
    }

    public final void setTitle(String str) {
        this.P = str;
    }

    public final void setUrl(String str) {
        this.N = str;
    }

    public final void setWeakThis$plugin_webview_release(WeakReference<y5> weakReference) {
        kotlin.jvm.internal.o.g(weakReference, "<set-?>");
        this.W = weakReference;
    }

    public final void t() {
        if (getVisibility() == 0) {
            if (getSayFooter().d()) {
                MPSmileyFooter sayFooter = getSayFooter();
                sayFooter.f176877g.h();
                sayFooter.f176877g.setVisibility(8);
                sayFooter.setVisibility(8);
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
            translateAnimation.setDuration(150L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new s5(this));
            View view = this.C;
            view.clearAnimation();
            view.startAnimation(translateAnimation);
            this.f177445u.hideVKB();
            this.f177449x0 = 0;
            k5 k5Var = this.H;
            if (k5Var != null) {
                k5Var.f177205e.clear();
                k5Var.notifyDataSetChanged();
            }
        }
    }

    public final void u() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.f35030d0, typedValue, true);
        int i16 = typedValue.resourceId;
        Object obj = u3.j.f369215a;
        this.D.setBackgroundColor(u3.f.a(context, i16));
        this.E.setVisibility(8);
    }

    public final void v() {
        if (this.I == -3) {
            this.f177445u.hideVKB();
            return;
        }
        MPSmileyFooter sayFooter = getSayFooter();
        if (sayFooter.d() || sayFooter.getVisibility() == 0) {
            if (getVisibility() == 0) {
                MPSmileyFooter sayFooter2 = getSayFooter();
                sayFooter2.f176877g.h();
                sayFooter2.f176877g.setVisibility(8);
                sayFooter2.setVisibility(8);
                return;
            }
        }
        t();
    }

    public final void w(String replyContent, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(replyContent, "replyContent");
        this.L = i16;
        this.F.setText(getContext().getString(R.string.ajb));
        TextView textView = this.G;
        textView.setVisibility(0);
        Context context = getContext();
        Object[] objArr = new Object[1];
        if (x8.K0(replyContent)) {
            replyContent = "";
        }
        objArr[0] = replyContent;
        textView.setText(context.getString(R.string.aja, objArr));
        String string = getContext().getString(R.string.aj_);
        MMEditText mMEditText = this.A;
        mMEditText.setHint(string);
        if (z16) {
            this.D.scrollTo(0, 0);
            mMEditText.requestFocus();
            Object systemService = getContext().getSystemService("input_method");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).showSoftInput(mMEditText, 0);
        }
    }

    public final void x(boolean z16) {
        this.f177442J = z16;
        View view = this.C;
        view.clearAnimation();
        setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(250L);
        translateAnimation.setFillAfter(false);
        view.clearAnimation();
        view.startAnimation(translateAnimation);
        Button button = this.f177452z;
        if (z16) {
            this.E.setVisibility(8);
            this.F.setText(getContext().getString(R.string.ano));
            MMEditText mMEditText = this.A;
            mMEditText.setHint(R.string.anp);
            button.setText(R.string.f46523ya);
            button.setBackground(getContext().getResources().getDrawable(R.drawable.f37816io));
            mMEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200)});
            return;
        }
        getAppMsgCommentList();
        button.setText(R.string.ank);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.f35029cz, typedValue, true);
        int i16 = typedValue.resourceId;
        Object obj = u3.j.f369215a;
        button.setBackground(u3.e.b(context, i16));
    }
}
