package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.plugin.wallet_core.model.FavorPayInfo;
import com.tencent.mm.plugin.wallet_core.ui.view.FavourLayout;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tenpay.android.wechat.MyKeyboardWindow;
import dl.qn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class n8 extends com.tencent.mm.ui.widget.dialog.h2 implements i0 {

    /* renamed from: l1 */
    public static final HashMap f170485l1 = new HashMap();
    public TextView A;
    public View B;
    public TextView C;
    public Button D;
    public k8 E;
    public DialogInterface.OnCancelListener F;
    public g0 G;
    public FavorPayInfo H;
    public boolean I;

    /* renamed from: J */
    public boolean f170486J;
    public Bankcard K;
    public final com.tencent.mm.plugin.wallet_core.utils.m L;
    public TextView M;
    public View N;
    public TextView P;
    public ImageView Q;
    public int R;
    public int S;
    public boolean T;
    public int U;
    public int V;
    public Animation W;
    public PayInfo X;
    public long Y;
    public Context Z;

    /* renamed from: d */
    public View f170487d;

    /* renamed from: e */
    public ImageView f170488e;

    /* renamed from: f */
    public MyKeyboardWindow f170489f;

    /* renamed from: g */
    public View f170490g;

    /* renamed from: h */
    public TextView f170491h;

    /* renamed from: i */
    public TextView f170492i;

    /* renamed from: m */
    public TextView f170493m;

    /* renamed from: n */
    public TextView f170494n;

    /* renamed from: o */
    public TextView f170495o;

    /* renamed from: p */
    public FavourLayout f170496p;

    /* renamed from: p0 */
    public final byte[] f170497p0;

    /* renamed from: q */
    public CdnImageView f170498q;

    /* renamed from: r */
    public TextView f170499r;

    /* renamed from: s */
    public ImageView f170500s;

    /* renamed from: t */
    public EditHintPasswdView f170501t;

    /* renamed from: u */
    public m8 f170502u;

    /* renamed from: v */
    public View f170503v;

    /* renamed from: w */
    public View f170504w;

    /* renamed from: x */
    public TextView f170505x;

    /* renamed from: x0 */
    public boolean f170506x0;

    /* renamed from: y */
    public ImageView f170507y;

    /* renamed from: y0 */
    public boolean f170508y0;

    /* renamed from: z */
    public TextView f170509z;

    public n8(Context context, int i16) {
        super(context, R.style.wh);
        this.G = null;
        this.H = new FavorPayInfo();
        this.I = false;
        this.f170486J = true;
        this.K = null;
        this.L = new com.tencent.mm.plugin.wallet_core.utils.m();
        this.R = 0;
        this.S = -1;
        this.T = false;
        this.U = 0;
        this.V = 0;
        this.W = null;
        this.Y = -1L;
        this.f170497p0 = new byte[0];
        this.f170506x0 = false;
        this.f170508y0 = false;
        this.Z = context;
        View viewInflate = View.inflate(context, R.layout.d6q, null);
        this.f170487d = viewInflate;
        this.f170488e = (ImageView) viewInflate.findViewById(R.id.pem);
        this.f170489f = (MyKeyboardWindow) this.f170487d.findViewById(R.id.tenpay_num_keyboard);
        this.f170490g = this.f170487d.findViewById(R.id.o1v);
        this.f170491h = (TextView) this.f170487d.findViewById(R.id.cgi);
        this.f170492i = (TextView) this.f170487d.findViewById(R.id.pet);
        this.f170493m = (TextView) this.f170487d.findViewById(R.id.dz0);
        TextView textView = (TextView) this.f170487d.findViewById(R.id.klu);
        this.f170494n = textView;
        textView.getPaint().setFlags(16);
        this.f170495o = (TextView) this.f170487d.findViewById(R.id.aew);
        this.f170496p = (FavourLayout) this.f170487d.findViewById(R.id.dy3);
        this.f170498q = (CdnImageView) this.f170487d.findViewById(R.id.aek);
        this.f170503v = this.f170487d.findViewById(R.id.dxq);
        this.f170499r = (TextView) this.f170487d.findViewById(R.id.jr2);
        this.f170500s = (ImageView) this.f170487d.findViewById(R.id.bra);
        this.f170504w = this.f170487d.findViewById(R.id.aei);
        this.f170505x = (TextView) this.f170487d.findViewById(R.id.mmy);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f170500s, com.tencent.mm.wallet_core.ui.r1.F());
        this.f170501t = (EditHintPasswdView) this.f170487d.findViewById(R.id.hdh);
        this.f170507y = (ImageView) this.f170487d.findViewById(R.id.gx4);
        this.M = (TextView) this.f170487d.findViewById(R.id.peh);
        this.N = this.f170487d.findViewById(R.id.g5t);
        this.P = (TextView) this.f170487d.findViewById(R.id.g5w);
        this.Q = (ImageView) this.f170487d.findViewById(R.id.g5s);
        this.f170509z = (TextView) this.f170487d.findViewById(R.id.bf1);
        this.A = (TextView) this.f170487d.findViewById(R.id.lhz);
        this.B = this.f170487d.findViewById(R.id.dxc);
        this.C = (TextView) this.f170487d.findViewById(R.id.dxz);
        this.D = (Button) this.f170487d.findViewById(R.id.do0);
        this.f170496p.setVisibility(8);
        oj.o0(this.f170492i.getPaint(), 0.8f);
        oj.o0(this.M.getPaint(), 0.8f);
        setCanceledOnTouchOutside(true);
        getWindow().setSoftInputMode(2);
        if (com.tencent.mm.wallet_core.ui.r1.S()) {
            getWindow().addFlags(8192);
        }
        z95.p.b(this.f170501t);
        this.f170501t.setOnInputValidListener(new x7(this));
        this.f170501t.requestFocus();
        TextView textView2 = (TextView) this.f170487d.findViewById(R.id.pet);
        if (textView2 != null) {
            textView2.setText(nt0.w1.J() ? context.getString(R.string.kww) : context.getString(R.string.kwv));
        }
        EditText editText = (EditText) this.f170487d.findViewById(R.id.pbn);
        com.tencent.mm.wallet_core.ui.r1.x0(editText);
        this.f170489f.setInputEditText(editText);
        com.tencent.mm.wallet_core.e eVar = new com.tencent.mm.wallet_core.e(true);
        this.f170489f.setSecureAccessibility(eVar);
        editText.setAccessibilityDelegate(eVar);
        com.tencent.mm.wallet_core.ui.r1.Q(this.f170501t, this.f170489f);
        editText.setOnClickListener(new y7(this));
        this.f170487d.findViewById(R.id.tenpay_push_down).setOnClickListener(new z7(this));
        this.D.setOnClickListener(new a8(this));
    }

    public static boolean g() {
        rg0.j1.i();
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINGER_PRINT_IS_FORCE_PWD_MODE_BOOLEAN_SYNC, Boolean.FALSE);
        if (objM != null) {
            return ((Boolean) objM).booleanValue();
        }
        return false;
    }

    public static void t(boolean z16) {
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINGER_PRINT_IS_FORCE_PWD_MODE_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }

    /* JADX WARN: Removed duplicated region for block: B:615:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:858:0x0c96  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.wallet_core.ui.n8 v(android.content.Context r32, boolean r33, com.tencent.mm.plugin.wallet_core.model.Orders r34, com.tencent.mm.plugin.wallet_core.model.FavorPayInfo r35, com.tencent.mm.plugin.wallet_core.model.Bankcard r36, com.tencent.mm.pluginsdk.wallet.PayInfo r37, java.lang.String r38, com.tencent.mm.plugin.wallet_core.ui.m8 r39, android.view.View.OnClickListener r40, android.content.DialogInterface.OnCancelListener r41) {
        /*
            Method dump skipped, instructions count: 3268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.n8.v(android.content.Context, boolean, com.tencent.mm.plugin.wallet_core.model.Orders, com.tencent.mm.plugin.wallet_core.model.FavorPayInfo, com.tencent.mm.plugin.wallet_core.model.Bankcard, com.tencent.mm.pluginsdk.wallet.PayInfo, java.lang.String, com.tencent.mm.plugin.wallet_core.ui.m8, android.view.View$OnClickListener, android.content.DialogInterface$OnCancelListener):com.tencent.mm.plugin.wallet_core.ui.n8");
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.i0
    public void B0() {
        this.f170508y0 = false;
        nt0.w1.J();
    }

    public final void d() {
        if (this.R == 1) {
            this.M.setText(R.string.klv);
        } else {
            this.M.setText(R.string.kln);
        }
        this.R = 0;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.Y = SystemClock.elapsedRealtime();
        View view = this.N;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.D.setVisibility(8);
        this.f170501t.setVisibility(0);
        if (!this.f170490g.isShown()) {
            View view2 = this.f170490g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f170492i.setText(R.string.kwv);
        t(true);
        this.X.f181665x = 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 0, 0, 0, 0, 1);
        com.tencent.mm.wallet_core.ui.r1.s0(29, 1);
        h();
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPwdDialog", "dismiss exception, e = " + e16.getMessage(), null);
        }
        h();
        this.L.a();
        com.tencent.mm.wallet_core.ui.r1.r0(this.f170501t, this.f170489f);
    }

    public void e() {
        t(false);
        dismiss();
        m8 m8Var = this.f170502u;
        if (m8Var != null) {
            m8Var.a(this.f170501t.getText(), this.H, this.I);
        }
        if (this.Y < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPwdDialog", "hy: not set update mode time yet. abandon", null);
            return;
        }
        int i16 = this.R;
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(686L, 0L, 1L, false);
            long j16 = this.Y;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            g0Var.idkeyStat(686L, 1L, SystemClock.elapsedRealtime() - j16, false);
            return;
        }
        if (i16 == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(686L, 2L, 1L, false);
            long j17 = this.Y;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            g0Var2.idkeyStat(686L, 3L, SystemClock.elapsedRealtime() - j17, false);
        }
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "hy: send release FPManager", null);
        ((fq2.a) rg0.j1.s(fq2.a.class)).userCancel();
    }

    public final void j() {
        i14.n.b();
        OpenFingerPrintAuthEvent openFingerPrintAuthEvent = new OpenFingerPrintAuthEvent();
        String str = this.X.f181654m;
        qn qnVar = openFingerPrintAuthEvent.f51943g;
        qnVar.f213932a = str;
        qnVar.f213933b = 1;
        qnVar.f213934c = new g8(this, openFingerPrintAuthEvent);
        openFingerPrintAuthEvent.e();
    }

    public void k(boolean z16) {
        View viewFindViewById = this.f170487d.findViewById(R.id.ad7);
        if (viewFindViewById != null) {
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankCardRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankCardRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f170506x0 = true;
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankCardRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankCardRedDot", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f170506x0 = false;
        }
    }

    public void l(Bankcard bankcard) throws Throwable {
        if (bankcard == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPwdDialog", "setBankcardText bankcard == null", null);
            return;
        }
        if (bankcard.E0()) {
            this.f170498q.setImageResource(R.drawable.ch9);
            return;
        }
        boolean zK0 = bankcard.K0();
        com.tencent.mm.plugin.wallet_core.utils.m mVar = this.L;
        if (zK0) {
            mVar.f(bankcard, this.f170498q);
            return;
        }
        if (!bankcard.J0()) {
            mVar.e(getContext(), bankcard, this.f170498q);
            return;
        }
        this.f170498q.setImageDrawable(fv4.a.e(getContext().getResources(), R.raw.honey_pay_bank_logo, 0.0f));
        if (com.tencent.mm.sdk.platformtools.x8.K0(bankcard.f169545b3)) {
            return;
        }
        this.f170498q.setUseSdcardCache(true);
        this.f170498q.setImgSavedPath(uf4.b.f372634a);
        this.f170498q.b(bankcard.f169545b3, 0, 0, R.raw.honey_pay_bank_logo);
    }

    public void o(CharSequence charSequence, View.OnClickListener onClickListener, boolean z16) {
        if (TextUtils.isEmpty(charSequence)) {
            View view = this.f170504w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankcardText", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankcardText", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f170505x.setVisibility(8);
            return;
        }
        this.f170504w.setOnClickListener(onClickListener);
        this.f170495o.setText(charSequence);
        w(this.f170486J);
        if (z16) {
            View view2 = this.f170503v;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankcardText", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankcardText", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f170503v;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankcardText", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "setBankcardText", "(Ljava/lang/CharSequence;Landroid/view/View$OnClickListener;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.i0
    public void onActivityPause() {
        this.f170508y0 = true;
        if (!nt0.w1.J() && this.R == 1) {
            d();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f170487d);
        qd5.m.c().b();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            DialogInterface.OnCancelListener onCancelListener = this.F;
            if (onCancelListener != null) {
                onCancelListener.onCancel(this);
            }
            k8 k8Var = this.E;
            if (k8Var != null) {
                ((com.tencent.mm.plugin.offline.ui.w0) k8Var).a();
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    public void p(String str) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "ChargeFee is null", null);
            this.f170509z.setVisibility(8);
        } else {
            this.f170509z.setVisibility(0);
            this.f170509z.setText(str);
        }
    }

    public void q(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            this.f170499r.setVisibility(8);
        } else {
            this.f170499r.setVisibility(0);
            this.f170499r.setText(str2);
        }
        if (TextUtils.isEmpty(str)) {
            this.C.setVisibility(8);
        } else {
            this.C.setText(str);
            this.C.setVisibility(0);
        }
    }

    public void s(String str, double d16) {
        if (TextUtils.isEmpty(str)) {
            this.f170493m.setVisibility(8);
            this.f170486J = true;
            w(true);
            return;
        }
        this.f170493m.setVisibility(0);
        this.f170493m.setText(str);
        if (d16 != 0.0d) {
            w(this.f170486J);
        } else {
            this.f170486J = false;
            w(false);
        }
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }

    public void u(DialogInterface.OnCancelListener onCancelListener) {
        ImageView imageView = this.f170488e;
        if (imageView == null) {
            return;
        }
        this.F = onCancelListener;
        imageView.setVisibility(0);
        this.f170488e.setOnClickListener(new j8(this, onCancelListener));
    }

    public final void w(boolean z16) {
        if (z16) {
            View view = this.f170504w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankCard", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankCard", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f170505x.setVisibility(0);
            return;
        }
        View view2 = this.f170504w;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankCard", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankCard", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f170505x.setVisibility(8);
    }

    public void x(boolean z16) {
        if (z16) {
            View view = this.f170504w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankcardDes", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankcardDes", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f170504w;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankcardDes", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "showBankcardDes", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
