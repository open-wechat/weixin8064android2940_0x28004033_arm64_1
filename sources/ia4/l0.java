package ia4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.support.design.widget.MMBottomSheetBehavior;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.transvoice.ui.TransVoicePanelLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.v4;
import com.tencent.mm.pluginsdk.ui.chat.x1;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vj.y9;
import wk5.n0;

/* loaded from: classes7.dex */
public final class l0 extends androidx.appcompat.app.i0 {

    /* renamed from: l1, reason: collision with root package name */
    public static int f268965l1 = -1;
    public int A;
    public m B;
    public long C;
    public String D;
    public boolean E;
    public String F;
    public int G;
    public e4 H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public e f268966J;
    public a K;
    public q3 L;
    public String M;
    public final SharedPreferences N;
    public boolean P;
    public CoordinatorLayout Q;
    public MMBottomSheetBehavior R;
    public n S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public String X;
    public final jw0.d Y;
    public List Z;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.transvoice.model.g f268967f;

    /* renamed from: g, reason: collision with root package name */
    public long f268968g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f268969h;

    /* renamed from: i, reason: collision with root package name */
    public View f268970i;

    /* renamed from: m, reason: collision with root package name */
    public TransVoicePanelLayout f268971m;

    /* renamed from: n, reason: collision with root package name */
    public MMEditText f268972n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f268973o;

    /* renamed from: p, reason: collision with root package name */
    public View f268974p;

    /* renamed from: p0, reason: collision with root package name */
    public final Runnable f268975p0;

    /* renamed from: q, reason: collision with root package name */
    public View f268976q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f268977r;

    /* renamed from: s, reason: collision with root package name */
    public FrameLayout f268978s;

    /* renamed from: t, reason: collision with root package name */
    public ChatFooterPanel f268979t;

    /* renamed from: u, reason: collision with root package name */
    public Button f268980u;

    /* renamed from: v, reason: collision with root package name */
    public Button f268981v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.transvoice.model.e f268982w;

    /* renamed from: x, reason: collision with root package name */
    public int f268983x;

    /* renamed from: x0, reason: collision with root package name */
    public String f268984x0;

    /* renamed from: y, reason: collision with root package name */
    public gw0.z f268985y;

    /* renamed from: y0, reason: collision with root package name */
    public o f268986y0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f268987z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(Context context) {
        super(context, R.style.f50144rt);
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.transvoice.model.g gVar = com.tencent.mm.plugin.transvoice.model.g.f165402J;
        this.f268967f = com.tencent.mm.plugin.transvoice.model.g.f165402J;
        this.f268983x = 1;
        this.B = m.f268988d;
        this.F = "";
        this.N = context.getSharedPreferences("voice2txt_sp", 0);
        this.S = n.f268992d;
        this.X = "";
        v(1);
        this.Y = new jw0.d();
        this.f268975p0 = new i0(context, this);
        this.f268984x0 = "";
    }

    public static final void A(l0 l0Var, boolean z16) {
        if (z16) {
            ChatFooterPanel chatFooterPanel = l0Var.f268979t;
            if (chatFooterPanel == null) {
                return;
            }
            chatFooterPanel.setVisibility(0);
            return;
        }
        ChatFooterPanel chatFooterPanel2 = l0Var.f268979t;
        if (chatFooterPanel2 == null) {
            return;
        }
        chatFooterPanel2.setVisibility(4);
    }

    public static final void w(l0 l0Var) {
        if (x8.K0(l0Var.f268984x0)) {
            MMEditText mMEditText = l0Var.f268972n;
            if (mMEditText != null) {
                mMEditText.setText("");
                return;
            }
            return;
        }
        String string = n0.q0(l0Var.f268984x0).toString();
        String strSubstring = string.substring(string.length() - 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        m2.j("MicroMsg.TransVoiceDialog", "delPunctuation, msg = %s, msg.length() = %s, punctuation = %s.", x8.G1(string), Integer.valueOf(string.length()), strSubstring);
        if (!wk5.i0.n(strSubstring, "\u3002", true) && !wk5.i0.n(strSubstring, ".", true)) {
            MMEditText mMEditText2 = l0Var.f268972n;
            if (mMEditText2 != null) {
                mMEditText2.setText(string);
                return;
            }
            return;
        }
        String strSubstring2 = string.substring(0, string.length() - 1);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        MMEditText mMEditText3 = l0Var.f268972n;
        if (mMEditText3 != null) {
            mMEditText3.setText(strSubstring2);
        }
    }

    public static final void x(l0 l0Var) {
        int i16 = l0Var.f268983x;
        com.tencent.mm.plugin.transvoice.model.g gVar = l0Var.f268967f;
        gVar.f165415m = i16;
        MMEditText mMEditText = l0Var.f268972n;
        String strValueOf = String.valueOf(mMEditText != null ? mMEditText.getText() : null);
        if (x8.K0(strValueOf)) {
            gVar.f165419q = 0;
            l0Var.X = "";
        } else {
            gVar.f165419q = strValueOf.length();
            l0Var.W = true;
            l0Var.X = strValueOf;
        }
        if (l0Var.f268969h) {
            l0Var.C(8);
        } else {
            l0Var.C(5);
        }
    }

    public static final void y(l0 l0Var, boolean z16) {
        if (z16) {
            View view = l0Var.f268974p;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setBottomBtnVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setBottomBtnVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = l0Var.f268974p;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setBottomBtnVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setBottomBtnVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static final void z(l0 l0Var, boolean z16) {
        if (z16) {
            View view = l0Var.f268976q;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setSmileyItemVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setSmileyItemVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = l0Var.f268976q;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setSmileyItemVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "setSmileyItemVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void B(boolean z16) {
        if (z16) {
            ImageView imageView = this.f268973o;
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(4);
            return;
        }
        ImageView imageView2 = this.f268973o;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(0);
    }

    public final void C(int i16) {
        o oVar;
        if (isShowing()) {
            this.f268967f.b(i16);
            D();
            dismiss();
            o oVar2 = this.f268986y0;
            if (oVar2 != null) {
                ChatFooter chatFooter = ((x1) oVar2).f180321a;
                if (chatFooter.f179738p3.isShowing()) {
                    chatFooter.f179738p3.dismiss();
                }
                chatFooter.Y1 = true;
            }
            if (!this.E && (oVar = this.f268986y0) != null) {
                String str = this.D;
                v4 v4Var = ((x1) oVar).f180321a.Q;
                if (v4Var != null) {
                    v4Var.j(str);
                }
            }
            this.E = false;
        }
    }

    public final void D() {
        this.f268984x0 = "";
        this.G = 0;
        this.F = "";
        this.I = false;
        MMEditText mMEditText = this.f268972n;
        if (mMEditText != null) {
            mMEditText.setText("");
        }
        MMEditText mMEditText2 = this.f268972n;
        if (mMEditText2 != null) {
            mMEditText2.setCursorVisible(false);
        }
        MMEditText mMEditText3 = this.f268972n;
        if (mMEditText3 != null) {
            mMEditText3.setFocusable(false);
        }
        MMEditText mMEditText4 = this.f268972n;
        if (mMEditText4 != null) {
            mMEditText4.setFocusableInTouchMode(false);
        }
        View view = this.f268974p;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "resetTransPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "resetTransPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f268976q;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "resetTransPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog", "resetTransPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        E(false);
        ChatFooterPanel chatFooterPanel = this.f268979t;
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibility(8);
        }
        B(false);
        q3 q3Var = this.L;
        if (q3Var != null) {
            q3Var.removeMessages(5000);
        }
        this.S = n.f268992d;
        this.T = false;
        this.U = false;
        this.V = false;
    }

    public final void E(boolean z16) {
        Runnable runnable = this.f268975p0;
        if (z16) {
            View view = this.f268970i;
            if (view != null) {
                view.removeCallbacks(runnable);
            }
            View view2 = this.f268970i;
            if (view2 != null) {
                view2.post(runnable);
                return;
            }
            return;
        }
        View view3 = this.f268970i;
        if (view3 != null) {
            view3.removeCallbacks(runnable);
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            MMEditText mMEditText = this.f268972n;
            inputMethodManager.hideSoftInputFromWindow(mMEditText != null ? mMEditText.getWindowToken() : null, 0);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        C(6);
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        this.f268970i = LayoutInflater.from(getContext()).inflate(R.layout.d2b, (ViewGroup) null, false);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        View view = this.f268970i;
        kotlin.jvm.internal.o.d(view);
        setContentView(view, layoutParams);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.addFlags(67108864);
            window.setLayout(-1, -1);
            window.setSoftInputMode(34);
            window.setDimAmount(0.5f);
            window.setWindowAnimations(R.style.f49605dq);
        }
        View view2 = this.f268970i;
        TransVoicePanelLayout transVoicePanelLayout = view2 != null ? (TransVoicePanelLayout) view2.findViewById(R.id.hdo) : null;
        this.f268971m = transVoicePanelLayout;
        if (transVoicePanelLayout != null) {
            transVoicePanelLayout.setOnInputPanelChange(new v(this));
        }
        View view3 = this.f268970i;
        this.Q = view3 != null ? (CoordinatorLayout) view3.findViewById(R.id.f39783v6) : null;
        View view4 = this.f268970i;
        MMBottomSheetBehavior mMBottomSheetBehaviorY = MMBottomSheetBehavior.y(view4 != null ? view4.findViewById(R.id.lj7) : null);
        this.R = mMBottomSheetBehaviorY;
        if (mMBottomSheetBehaviorY != null) {
            mMBottomSheetBehaviorY.f4754w = new x(this);
        }
        if (mMBottomSheetBehaviorY != null) {
            mMBottomSheetBehaviorY.G = new y(this);
        }
        View view5 = this.f268970i;
        MMEditText mMEditText = view5 != null ? (MMEditText) view5.findViewById(R.id.oip) : null;
        this.f268972n = mMEditText;
        if (mMEditText != null) {
            mMEditText.setCursorVisible(false);
            mMEditText.setOnEditorActionListener(new z(this));
            mMEditText.setMaxLines(Integer.MAX_VALUE);
            mMEditText.setHorizontallyScrolling(false);
            mMEditText.setOnClickListener(new a0(this));
            mMEditText.addTextChangedListener(new b0(this));
        }
        View view6 = this.f268970i;
        ImageView imageView = view6 != null ? (ImageView) view6.findViewById(R.id.bzn) : null;
        if (imageView != null) {
            imageView.setOnClickListener(new c0(this));
        }
        View view7 = this.f268970i;
        ImageView imageView2 = view7 != null ? (ImageView) view7.findViewById(R.id.oir) : null;
        this.f268973o = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new d0(this));
        }
        View view8 = this.f268970i;
        ImageView imageView3 = view8 != null ? (ImageView) view8.findViewById(R.id.bze) : null;
        if (imageView3 != null) {
            imageView3.setOnClickListener(new e0(this));
        }
        View view9 = this.f268970i;
        this.f268974p = view9 != null ? view9.findViewById(R.id.f42825lj5) : null;
        View view10 = this.f268970i;
        this.f268976q = view10 != null ? view10.findViewById(R.id.n0s) : null;
        View view11 = this.f268970i;
        ImageView imageView4 = view11 != null ? (ImageView) view11.findViewById(R.id.n0w) : null;
        this.f268977r = imageView4;
        if (imageView4 != null) {
            imageView4.setOnClickListener(new f0(this));
        }
        View view12 = this.f268970i;
        this.f268978s = view12 != null ? (FrameLayout) view12.findViewById(R.id.dds) : null;
        this.f268979t = y9.b(getContext());
        this.A = d2.g(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, this.A);
        FrameLayout frameLayout = this.f268978s;
        if (frameLayout != null) {
            frameLayout.addView(this.f268979t, layoutParams2);
        }
        ChatFooterPanel chatFooterPanel = this.f268979t;
        if (chatFooterPanel != null) {
            chatFooterPanel.setPortHeightPx(this.A);
        }
        ChatFooterPanel chatFooterPanel2 = this.f268979t;
        if (chatFooterPanel2 != null) {
            int i16 = ChatFooterPanel.f179466e;
            chatFooterPanel2.setEntranceScene(0);
        }
        ChatFooterPanel chatFooterPanel3 = this.f268979t;
        if (chatFooterPanel3 != null) {
            chatFooterPanel3.c();
        }
        ChatFooterPanel chatFooterPanel4 = this.f268979t;
        if (chatFooterPanel4 != null) {
            chatFooterPanel4.i();
        }
        ChatFooterPanel chatFooterPanel5 = this.f268979t;
        if (chatFooterPanel5 != null) {
            chatFooterPanel5.setVisibility(0);
        }
        ChatFooterPanel chatFooterPanel6 = this.f268979t;
        if (chatFooterPanel6 != null) {
            chatFooterPanel6.setShowSend(true);
        }
        ChatFooterPanel chatFooterPanel7 = this.f268979t;
        if (chatFooterPanel7 != null) {
            chatFooterPanel7.setOnTextOperationListener(new h0(this));
        }
        this.H = new e4(new g0(this), true);
        View view13 = this.f268970i;
        Button button = view13 != null ? (Button) view13.findViewById(R.id.b18) : null;
        this.f268980u = button;
        if (button != null) {
            button.setOnClickListener(new p(this));
        }
        View view14 = this.f268970i;
        Button button2 = view14 != null ? (Button) view14.findViewById(R.id.b19) : null;
        this.f268981v = button2;
        if (button2 != null) {
            button2.setOnClickListener(new q(this));
        }
        Button button3 = this.f268980u;
        oj.o0(button3 != null ? button3.getPaint() : null, 0.8f);
        Button button4 = this.f268981v;
        oj.o0(button4 != null ? button4.getPaint() : null, 0.8f);
        this.K = new r(this);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e eVar = new e(context);
        this.f268966J = eVar;
        eVar.setOnDismissListener(s.f268998d);
        eVar.f268949q = this.K;
        this.L = new q3(new t(this));
        setOnDismissListener(new u(this));
    }

    @Override // android.app.Dialog
    public void show() {
        uv4.a.f376280b = true;
        super.show();
    }
}
