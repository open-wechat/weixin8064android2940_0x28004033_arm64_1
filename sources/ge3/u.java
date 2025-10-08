package ge3;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.i0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.PatSuffixActionReportStruct;
import com.tencent.mm.emoji.view.EmojiPanelInputComponent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.MMClearEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.kc;
import r53.i3;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import s53.v;
import tw4.e1;
import wq4.lq4;
import wq4.nd4;
import x90.x;

/* loaded from: classes7.dex */
public final class u extends i0 implements mq.k, v {

    /* renamed from: s, reason: collision with root package name */
    public static u f237807s;

    /* renamed from: f, reason: collision with root package name */
    public final Context f237808f;

    /* renamed from: g, reason: collision with root package name */
    public final String f237809g;

    /* renamed from: h, reason: collision with root package name */
    public final int f237810h;

    /* renamed from: i, reason: collision with root package name */
    public EmojiPanelInputComponent f237811i;

    /* renamed from: m, reason: collision with root package name */
    public String f237812m;

    /* renamed from: n, reason: collision with root package name */
    public MMClearEditText f237813n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f237814o;

    /* renamed from: p, reason: collision with root package name */
    public final m f237815p;

    /* renamed from: q, reason: collision with root package name */
    public r3 f237816q;

    /* renamed from: r, reason: collision with root package name */
    public final e4 f237817r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context dialogContext) {
        super(dialogContext, R.style.f49968nd);
        kotlin.jvm.internal.o.g(dialogContext, "dialogContext");
        this.f237808f = dialogContext;
        this.f237809g = "MicroMsg.Pat.PatSuffixSettingDialog";
        this.f237810h = 20;
        this.f237815p = new m(this);
        this.f237817r = new e4(Looper.getMainLooper(), (d4) new n(this), false);
    }

    @Override // y45.v
    public void C2(boolean z16, int i16) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        EmojiPanelInputComponent emojiPanelInputComponent = this.f237811i;
        if (emojiPanelInputComponent != null) {
            emojiPanelInputComponent.setVisibility(4);
        }
        EmojiPanelInputComponent emojiPanelInputComponent2 = this.f237811i;
        if (emojiPanelInputComponent2 != null) {
            emojiPanelInputComponent2.f61841q = null;
            ChatFooterPanel chatFooterPanel = emojiPanelInputComponent2.f61834g;
            if (chatFooterPanel != null) {
                chatFooterPanel.l();
                emojiPanelInputComponent2.f61834g.a();
            }
        }
        hideVKB();
        super.dismiss();
    }

    @Override // mq.k
    public void hideVKB() {
        Object systemService = this.f237808f.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        MMClearEditText mMClearEditText = this.f237813n;
        inputMethodManager.hideSoftInputFromWindow(mMClearEditText != null ? mMClearEditText.getWindowToken() : null, 0);
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(67108864);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setDimAmount(0.5f);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setWindowAnimations(R.style.f49605dq);
        }
        View viewInflate = LayoutInflater.from(this.f237808f).inflate(R.layout.c8x, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.f237811i = (EmojiPanelInputComponent) findViewById(R.id.hde);
        this.f237813n = (MMClearEditText) findViewById(R.id.kpy);
        this.f237814o = (TextView) findViewById(R.id.kpz);
        viewInflate.findViewById(R.id.f40812df2).setOnTouchListener(new o(this));
        viewInflate.findViewById(R.id.f40426bz2).setOnClickListener(new p(this));
        setCancelable(true);
        EditText editText = (EditText) findViewById(R.id.kpy);
        if (editText != null) {
            editText.requestFocus();
        }
        u0 u0Var = t0.f344539d;
        q qVar = new q(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(qVar, 128L, false);
        View viewFindViewById = findViewById(R.id.khs);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new r(this));
        }
        Object objM = j1.u().d().m(y2.USERINFO_PAT_SUFFIX_STRING_SYNC, null);
        String str2 = objM instanceof String ? (String) objM : null;
        if (str2 == null) {
            str2 = "";
        }
        this.f237812m = str2;
        int iR = j1.u().d().r(y2.USERINFO_PAT_SUFFIX_VERSION_INT_SYNC, 0);
        m2.j(this.f237809g, "curSuffix %s, suffixVersion %d", this.f237812m, Integer.valueOf(iR));
        if (iR == 0 && k2.j() && (str = this.f237812m) != null) {
            this.f237812m = "\u7684".concat(str);
        }
        String str3 = this.f237812m;
        if (str3 != null) {
            MMClearEditText mMClearEditText = this.f237813n;
            if (mMClearEditText != null) {
                x xVar = (x) n0.c(x.class);
                Context context = this.f237808f;
                ((w90.e) xVar).getClass();
                mMClearEditText.setText(a0.i(context, str3));
            }
            MMClearEditText mMClearEditText2 = this.f237813n;
            if (mMClearEditText2 != null) {
                mMClearEditText2.setSelection(str3.length());
            }
            if (str3.length() > 0) {
                EmojiPanelInputComponent emojiPanelInputComponent = this.f237811i;
                if (emojiPanelInputComponent != null) {
                    emojiPanelInputComponent.setSmileySendButtonEnable(true);
                }
            } else {
                EmojiPanelInputComponent emojiPanelInputComponent2 = this.f237811i;
                if (emojiPanelInputComponent2 != null) {
                    emojiPanelInputComponent2.setSmileySendButtonEnable(false);
                }
            }
        }
        MMClearEditText mMClearEditText3 = this.f237813n;
        if (mMClearEditText3 != null) {
            mMClearEditText3.addTextChangedListener(this.f237815p);
        }
        ((lv0.f) ((u1) ((i3) j1.s(i3.class))).Fa()).a(222, this, true);
        setOnDismissListener(new s(this));
        PatSuffixActionReportStruct patSuffixActionReportStruct = new PatSuffixActionReportStruct();
        patSuffixActionReportStruct.f56925d = patSuffixActionReportStruct.b("SessionId", String.valueOf(kc.c()), true);
        patSuffixActionReportStruct.f56926e = 1;
        patSuffixActionReportStruct.f56928g = 3;
        patSuffixActionReportStruct.f56927f = 0;
        patSuffixActionReportStruct.k();
        patSuffixActionReportStruct.o();
        setOnCancelListener(t.f237806d);
        f237807s = this;
        EmojiPanelInputComponent emojiPanelInputComponent3 = this.f237811i;
        if (emojiPanelInputComponent3 != null) {
            emojiPanelInputComponent3.setMMEditText(this.f237813n);
        }
        EmojiPanelInputComponent emojiPanelInputComponent4 = this.f237811i;
        if (emojiPanelInputComponent4 != null) {
            emojiPanelInputComponent4.setInputComponentListener(this);
        }
        EmojiPanelInputComponent emojiPanelInputComponent5 = this.f237811i;
        if (emojiPanelInputComponent5 == null) {
            return;
        }
        emojiPanelInputComponent5.setVisibility(4);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 != 4) {
            return super.onKeyDown(i16, event);
        }
        EmojiPanelInputComponent emojiPanelInputComponent = this.f237811i;
        if (!(emojiPanelInputComponent != null && emojiPanelInputComponent.d())) {
            dismiss();
            return false;
        }
        EmojiPanelInputComponent emojiPanelInputComponent2 = this.f237811i;
        if (emojiPanelInputComponent2 == null) {
            return true;
        }
        emojiPanelInputComponent2.c();
        emojiPanelInputComponent2.setVisibility(8);
        return true;
    }

    @Override // mq.k
    public void showVKB() {
        Object systemService = this.f237808f.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(this.f237813n, 0);
    }

    @Override // s53.v
    public void z3(int i16, lq4 lq4Var, s53.i0 i0Var) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = lq4Var != null ? lq4Var.f404323d : null;
        objArr[2] = lq4Var != null ? lq4Var.f404324e : null;
        String str = this.f237809g;
        m2.j(str, "ret:%d, content:%s, title:%s", objArr);
        r3 r3Var = this.f237816q;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        try {
            PatSuffixActionReportStruct patSuffixActionReportStruct = new PatSuffixActionReportStruct();
            patSuffixActionReportStruct.f56925d = patSuffixActionReportStruct.b("SessionId", String.valueOf(kc.c()), true);
            patSuffixActionReportStruct.f56926e = 2;
            patSuffixActionReportStruct.f56928g = 3;
            Context context = this.f237808f;
            if (i16 == 0) {
                e1.S(context, context.getString(R.string.f46451w9));
                com.tencent.mm.protobuf.f fVar = i0Var != null ? i0Var.f351967j : null;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ModPatSuffixOplog");
                nd4 nd4Var = (nd4) fVar;
                r2 r2VarD = j1.u().d();
                y2 y2Var = y2.USERINFO_PAT_SUFFIX_STRING_SYNC;
                Object objM = r2VarD.m(y2Var, null);
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
                if (!kotlin.jvm.internal.o.b((String) objM, nd4Var.f405597d)) {
                    j1.u().d().x(y2.USERINFO_PAT_SUFFIX_VERSION_INT_SYNC, 2);
                }
                j1.u().d().x(y2Var, nd4Var.f405597d);
                j1.u().d().x(y2.USERINFO_PAT_SUFFIX_MODIFY_TIP_TIMESTAMP_LONG, Long.valueOf(kc.c()));
                j1.u().d().x(y2.USERINFO_PAT_SUFFIX_MODIFY_TIP_COUNT_INT, 0);
                patSuffixActionReportStruct.f56927f = 0;
                dismiss();
            } else {
                if (x8.K0(lq4Var != null ? lq4Var.f404323d : null)) {
                    e1.i(context, R.string.f46362to, R.string.f46450w8);
                } else {
                    e1.r(context, lq4Var != null ? lq4Var.f404323d : null, context.getString(R.string.f46450w8));
                }
                patSuffixActionReportStruct.f56927f = i16;
            }
            patSuffixActionReportStruct.k();
            patSuffixActionReportStruct.o();
        } catch (Exception e16) {
            m2.n(str, e16, "", new Object[0]);
        }
    }
}
