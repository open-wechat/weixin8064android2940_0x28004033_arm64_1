package com.tencent.mm.plugin.webview.ui.tools.widget.input;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.plugin.webview.luggage.i0;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import uk4.a;
import uk4.b;
import uk4.c;
import uk4.c0;
import uk4.e;
import uk4.f;
import uk4.g;
import uk4.h;
import uk4.i;

/* loaded from: classes6.dex */
public final class WebViewInputFooter extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public i f177119d;

    /* renamed from: e, reason: collision with root package name */
    public g f177120e;

    /* renamed from: f, reason: collision with root package name */
    public h f177121f;

    /* renamed from: g, reason: collision with root package name */
    public int f177122g;

    /* renamed from: h, reason: collision with root package name */
    public WebViewSmileyPanel f177123h;

    /* renamed from: i, reason: collision with root package name */
    public View f177124i;

    /* renamed from: m, reason: collision with root package name */
    public View f177125m;

    /* renamed from: n, reason: collision with root package name */
    public View f177126n;

    /* renamed from: o, reason: collision with root package name */
    public MMEditText f177127o;

    /* renamed from: p, reason: collision with root package name */
    public ImageButton f177128p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f177129q;

    /* renamed from: r, reason: collision with root package name */
    public MMActivity f177130r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f177131s;

    /* renamed from: t, reason: collision with root package name */
    public int f177132t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f177133u;

    public WebViewInputFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f177122g = 0;
        this.f177132t = Integer.MAX_VALUE;
        this.f177133u = true;
        MMActivity mMActivity = (MMActivity) context;
        this.f177130r = mMActivity;
        ViewGroup viewGroup = (ViewGroup) View.inflate(mMActivity, R.layout.d9v, this);
        this.f177129q = (LinearLayout) viewGroup.findViewById(R.id.pi_);
        this.f177125m = viewGroup.findViewById(R.id.pih);
        this.f177126n = viewGroup.findViewById(R.id.pid);
        this.f177124i = viewGroup.findViewById(R.id.pii);
        this.f177127o = (MMEditText) viewGroup.findViewById(R.id.pia);
        ImageButton imageButton = (ImageButton) viewGroup.findViewById(R.id.pik);
        this.f177128p = imageButton;
        imageButton.setOnClickListener(new a(this));
        this.f177127o.setOnTouchListener(new b(this));
        WebViewSmileyPanel webViewSmileyPanel = new WebViewSmileyPanel(getContext());
        this.f177123h = webViewSmileyPanel;
        webViewSmileyPanel.setVisibility(8);
        this.f177123h.setBackgroundResource(R.drawable.bcd);
        this.f177123h.setOnTextOperationListener(new c(this));
        ((LinearLayout) findViewById(R.id.m7g)).addView(this.f177123h, -1, 0);
        this.f177126n.setOnClickListener(new e(this));
        this.f177127o.addTextChangedListener(new f(this));
    }

    public void a() {
        setVisibility(8);
        MMActivity mMActivity = this.f177130r;
        if (mMActivity != null) {
            MMEditText mMEditText = this.f177127o;
            if (mMEditText != null) {
                mMActivity.hideVKB(mMEditText);
            }
            this.f177130r.hideVKB();
        }
        this.f177122g = 0;
        b();
        MMEditText mMEditText2 = this.f177127o;
        if (mMEditText2 != null) {
            mMEditText2.clearFocus();
            this.f177127o.setFocusable(false);
            this.f177127o.setFocusableInTouchMode(false);
        }
    }

    public final void b() {
        e0 e0Var;
        WebViewKeyboardLinearLayout webViewKeyboardLinearLayout;
        h hVar = this.f177121f;
        if (hVar != null && (webViewKeyboardLinearLayout = (e0Var = ((i0) hVar).f172188a).f172157u) != null && webViewKeyboardLinearLayout.getKeyBoardHeight() > 0) {
            int keyBoardHeight = e0Var.f172157u.getKeyBoardHeight();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) e0Var.f172159v.getLayoutParams();
            if (marginLayoutParams.bottomMargin != keyBoardHeight) {
                marginLayoutParams.bottomMargin = keyBoardHeight;
                e0Var.f172159v.setLayoutParams(marginLayoutParams);
            }
        }
        this.f177123h.getClass();
        this.f177123h.setVisibility(8);
        this.f177128p.setImageResource(R.raw.icons_outlined_emoji);
        this.f177122g = 0;
    }

    public final int c() {
        h hVar = this.f177121f;
        if (hVar != null) {
            e0 e0Var = ((i0) hVar).f172188a;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) e0Var.f172159v.getLayoutParams();
            if (marginLayoutParams.bottomMargin != 0) {
                marginLayoutParams.bottomMargin = 0;
                e0Var.f172159v.setLayoutParams(marginLayoutParams);
            }
        }
        MMEditText mMEditText = this.f177127o;
        if (mMEditText != null) {
            this.f177130r.hideVKB(mMEditText);
        }
        this.f177123h.getClass();
        this.f177123h.setVisibility(0);
        View view = this.f177123h.f177166h;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyPanel", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewSmileyPanel", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup.LayoutParams layoutParams = this.f177123h.getLayoutParams();
        if (layoutParams != null && this.f177133u) {
            layoutParams.height = d2.g(getContext());
            this.f177123h.setLayoutParams(layoutParams);
        }
        if (layoutParams != null) {
            return layoutParams.height;
        }
        return 0;
    }

    @Override // android.view.View
    public boolean isShown() {
        return getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        MMActivity mMActivity;
        super.onDetachedFromWindow();
        MMEditText mMEditText = this.f177127o;
        if (mMEditText != null) {
            mMEditText.clearFocus();
            this.f177127o.setFocusable(false);
            this.f177127o.setFocusableInTouchMode(false);
        }
        MMEditText mMEditText2 = this.f177127o;
        if (mMEditText2 != null && (mMActivity = this.f177130r) != null) {
            mMActivity.hideVKB(mMEditText2);
        }
        this.f177127o = null;
        WebViewSmileyPanel webViewSmileyPanel = this.f177123h;
        c0 c0Var = webViewSmileyPanel.f177164f;
        c0Var.f373916a = null;
        c0Var.f373917b = null;
        View view = webViewSmileyPanel.f177166h;
        if (view != null) {
            ((ViewGroup) view.getParent()).removeView(webViewSmileyPanel.f177166h);
            ((ViewGroup) webViewSmileyPanel.f177166h).removeAllViews();
            webViewSmileyPanel.f177166h = null;
        }
        webViewSmileyPanel.f177165g = null;
        removeAllViews();
        this.f177130r = null;
        this.f177119d = null;
    }

    public void setMaxCount(int i16) {
        if (i16 > 0) {
            this.f177132t = i16;
        }
    }

    public void setOnSmileyChosenListener(g gVar) {
        this.f177120e = gVar;
    }

    public void setOnSmileyPanelVisibilityChangedListener(h hVar) {
        this.f177121f = hVar;
    }

    public void setOnTextSendListener(i iVar) {
        this.f177119d = iVar;
    }

    public void setText(String str) {
        this.f177127o.setText("");
        if (x8.K0(str)) {
            return;
        }
        try {
            this.f177127o.append(str);
        } catch (Exception unused) {
        }
        this.f177127o.getText();
    }
}
