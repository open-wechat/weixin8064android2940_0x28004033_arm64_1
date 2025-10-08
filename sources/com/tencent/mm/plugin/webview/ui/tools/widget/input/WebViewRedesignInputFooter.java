package com.tencent.mm.plugin.webview.ui.tools.widget.input;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.plugin.webview.ui.tools.WebViewKeyboardLinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.na;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.widget.MMEditText;
import d51.i;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import je0.c;
import rg0.j1;
import uk4.k;
import uk4.n;
import uk4.o;
import uk4.p;
import uk4.q;
import uk4.r;
import uk4.s;
import uk4.t;
import uk4.u;
import vj.y9;

/* loaded from: classes6.dex */
public class WebViewRedesignInputFooter extends LinearLayout {
    public static final /* synthetic */ int A = 0;

    /* renamed from: d, reason: collision with root package name */
    public u f177134d;

    /* renamed from: e, reason: collision with root package name */
    public t f177135e;

    /* renamed from: f, reason: collision with root package name */
    public View f177136f;

    /* renamed from: g, reason: collision with root package name */
    public int f177137g;

    /* renamed from: h, reason: collision with root package name */
    public ChatFooterPanel f177138h;

    /* renamed from: i, reason: collision with root package name */
    public View f177139i;

    /* renamed from: m, reason: collision with root package name */
    public Button f177140m;

    /* renamed from: n, reason: collision with root package name */
    public Button f177141n;

    /* renamed from: o, reason: collision with root package name */
    public MMEditText f177142o;

    /* renamed from: p, reason: collision with root package name */
    public ImageButton f177143p;

    /* renamed from: q, reason: collision with root package name */
    public View f177144q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f177145r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f177146s;

    /* renamed from: t, reason: collision with root package name */
    public WebViewKeyboardLinearLayout f177147t;

    /* renamed from: u, reason: collision with root package name */
    public FrameLayout f177148u;

    /* renamed from: v, reason: collision with root package name */
    public MMActivity f177149v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f177150w;

    /* renamed from: x, reason: collision with root package name */
    public View f177151x;

    /* renamed from: y, reason: collision with root package name */
    public int f177152y;

    /* renamed from: z, reason: collision with root package name */
    public int f177153z;

    public WebViewRedesignInputFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f177137g = 0;
        this.f177152y = Integer.MAX_VALUE;
        this.f177153z = Integer.MAX_VALUE;
        this.f177149v = (MMActivity) context;
        g();
    }

    public void a(String str) {
        if (str == null) {
            return;
        }
        if (q3.g(((Object) this.f177142o.getText()) + str) <= this.f177152y) {
            this.f177142o.m(str);
        }
    }

    public void b() {
        m2.j("MicroMsg.WebViewInputFooter", "hide all", null);
        View view = this.f177136f;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setVisibility(8);
        MMActivity mMActivity = this.f177149v;
        String string = "";
        if (mMActivity != null) {
            MMEditText mMEditText = this.f177142o;
            if (mMEditText != null) {
                mMActivity.hideVKB(mMEditText);
                string = this.f177142o.getText().toString();
            }
            this.f177149v.hideVKB();
        }
        this.f177137g = 0;
        c(true);
        e();
        u uVar = this.f177134d;
        if (uVar != null) {
            ((na) uVar).a(string);
        }
    }

    public final void c(boolean z16) {
        this.f177143p.setImageResource(R.raw.icons_outlined_emoji);
        this.f177137g = 0;
        ChatFooterPanel chatFooterPanel = this.f177138h;
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibility(8);
        }
        if (z16) {
            View view = this.f177151x;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "hideSmileyPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "hideSmileyPanel", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void d(Map map) {
        boolean zEquals = Objects.equals(map.get("switchToSmile"), "true");
        this.f177150w = false;
        if (zEquals) {
            this.f177137g = 1;
            this.f177149v.hideVKB();
            m2.j("MicroMsg.WebViewInputFooter", "hideVKB and show smiley", null);
            if (!this.f177150w) {
                this.f177142o.requestFocus();
            }
            j();
            return;
        }
        MMEditText mMEditText = this.f177142o;
        if (mMEditText != null) {
            mMEditText.setFocusable(true);
            this.f177142o.setFocusableInTouchMode(true);
            this.f177142o.requestFocus();
        }
        m2.j("MicroMsg.WebViewInputFooter", "showVKB", null);
        i();
        this.f177137g = 0;
    }

    public void e() {
        MMEditText mMEditText = this.f177142o;
        if (mMEditText != null) {
            mMEditText.clearFocus();
            this.f177142o.setFocusable(false);
            this.f177142o.setFocusableInTouchMode(false);
        }
    }

    public int f(int i16, boolean z16) {
        View view;
        ViewGroup.LayoutParams layoutParams = this.f177148u.getLayoutParams();
        if (layoutParams != null) {
            if (i16 != 0) {
                layoutParams.height = i16;
            } else {
                WebViewKeyboardLinearLayout webViewKeyboardLinearLayout = this.f177147t;
                if (webViewKeyboardLinearLayout == null || webViewKeyboardLinearLayout.getKeyBoardHeight() <= 0) {
                    layoutParams.height = d2.g(getContext());
                } else {
                    layoutParams.height = this.f177147t.getKeyBoardHeight();
                }
            }
            ChatFooterPanel chatFooterPanel = this.f177138h;
            if (chatFooterPanel != null) {
                ViewGroup.LayoutParams layoutParams2 = chatFooterPanel.getLayoutParams();
                layoutParams2.height = layoutParams.height;
                this.f177138h.setLayoutParams(layoutParams2);
            }
            this.f177148u.setLayoutParams(layoutParams);
        }
        if (z16 && this.f177144q.getTag() != null && this.f177144q.getTag().equals("writeMessage") && this.f177148u.getHeight() == 0 && (view = this.f177144q) != null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setInterpolator(new s());
            alphaAnimation.setDuration(600L);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "doAlphaAnimation", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", "doAlphaAnimation", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.startAnimation(alphaAnimation);
        }
        if (layoutParams != null) {
            return layoutParams.height;
        }
        return 0;
    }

    public void g() {
        removeAllViews();
        ViewGroup viewGroup = (ViewGroup) View.inflate(this.f177149v, R.layout.d9y, this);
        this.f177145r = viewGroup;
        this.f177144q = viewGroup.findViewById(R.id.pi_);
        this.f177140m = (Button) this.f177145r.findViewById(R.id.pih);
        this.f177141n = (Button) this.f177145r.findViewById(R.id.pid);
        this.f177139i = this.f177145r.findViewById(R.id.pii);
        this.f177142o = (MMEditText) this.f177145r.findViewById(R.id.pia);
        this.f177146s = (TextView) this.f177145r.findViewById(R.id.piz);
        this.f177143p = (ImageButton) this.f177145r.findViewById(R.id.pik);
        this.f177148u = (FrameLayout) findViewById(R.id.pic);
        h();
    }

    public String getEditText() {
        return this.f177142o.getText().toString();
    }

    public int getInputContainerHeight() {
        View view = this.f177144q;
        if (view == null) {
            return 0;
        }
        return view.getHeight();
    }

    public MMEditText getMMEditText() {
        return this.f177142o;
    }

    public int getSmilePanelHeight() {
        ChatFooterPanel chatFooterPanel = this.f177138h;
        if (chatFooterPanel == null) {
            return 0;
        }
        return chatFooterPanel.getLayoutParams().height;
    }

    public final void h() {
        ImageButton imageButton = this.f177143p;
        if (imageButton != null) {
            imageButton.setOnClickListener(new n(this));
            l6.b(this.f177143p, 0.5f);
        }
        if (!a3.q() || j1.a()) {
            SmileyPanel smileyPanelC = y9.c(this.f177149v, false);
            this.f177138h = smileyPanelC;
            smileyPanelC.setEntranceScene(0);
            this.f177138h.setShowSmiley(true);
            this.f177138h.p(false, false);
            this.f177138h.o(false, false);
            this.f177138h.setShowStore(false);
            this.f177138h.setBackgroundColor(this.f177149v.getResources().getColor(R.color.f35701jf));
            this.f177138h.setVisibility(8);
            this.f177138h.setOnTextOperationListener(new q(this));
        } else {
            m2.j("MicroMsg.WebViewInputFooter", "can not show smileyPanel in main pro when not login", null);
        }
        View view = new View(this.f177149v);
        this.f177151x = view;
        view.setBackgroundColor(this.f177149v.getResources().getColor(R.color.f35701jf));
        this.f177148u.addView(this.f177151x, -1, -1);
        ChatFooterPanel chatFooterPanel = this.f177138h;
        if (chatFooterPanel != null) {
            this.f177148u.addView(chatFooterPanel, -1, -1);
        }
        Button button = this.f177141n;
        if (button != null) {
            button.setOnClickListener(new o(this));
        }
        MMEditText mMEditText = this.f177142o;
        if (mMEditText != null) {
            mMEditText.addTextChangedListener(new p(this));
        }
    }

    public boolean i() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f177149v.getSystemService("input_method");
        if (inputMethodManager == null) {
            m2.j("MicroMsg.WebViewInputFooter", "imm == null", null);
            return false;
        }
        if (this.f177142o == null) {
            m2.j("MicroMsg.WebViewInputFooter", "contentEditText == null", null);
        }
        inputMethodManager.showSoftInput(this.f177142o, 0);
        return true;
    }

    @Override // android.view.View
    public boolean isShown() {
        return getVisibility() == 0;
    }

    public final int j() {
        MMEditText mMEditText = this.f177142o;
        if (mMEditText != null) {
            this.f177149v.hideVKB(mMEditText);
        }
        View view = this.f177151x;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", i.NAME, "()I", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(view, "com/tencent/mm/plugin/webview/ui/tools/widget/input/WebViewRedesignInputFooter", i.NAME, "()I", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ChatFooterPanel chatFooterPanel = this.f177138h;
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibility(0);
        }
        this.f177143p.setImageResource(R.raw.icons_outlined_keyboard);
        return f(0, false);
    }

    public void setInputShadowView(View view) {
        this.f177136f = view;
        if (view != null) {
            view.setOnClickListener(new k(this, view));
        }
    }

    public void setMaxCount(int i16) {
        this.f177152y = 0;
        if (i16 <= 0) {
            this.f177142o.setFilters(new InputFilter[0]);
        } else {
            this.f177152y = i16;
            this.f177142o.setFilters(new InputFilter[]{new r(this, i16, o3.MODE_CHINESE_AS_3)});
        }
    }

    public void setOnSmileyChosenListener(t tVar) {
        this.f177135e = tVar;
    }

    public void setOnTextSendListener(u uVar) {
        this.f177134d = uVar;
    }

    public void setPlaceholder(String str) {
        MMEditText mMEditText = this.f177142o;
        if (mMEditText == null) {
            m2.e("MicroMsg.WebViewInputFooter", "contentEditText is null!", null);
            return;
        }
        mMEditText.setHint("");
        if (x8.K0(str)) {
            return;
        }
        try {
            this.f177142o.setHint(str);
        } catch (Exception unused) {
        }
    }

    public void setShowRemindWordCount(int i16) {
        this.f177153z = i16;
    }

    public void setText(String str) {
        MMEditText mMEditText = this.f177142o;
        if (mMEditText == null) {
            m2.e("MicroMsg.WebViewInputFooter", "contentEditText is null!", null);
            return;
        }
        mMEditText.setText("");
        if (x8.K0(str)) {
            return;
        }
        try {
            a(str);
            this.f177142o.setSelection(str.length());
        } catch (Exception unused) {
        }
    }
}
