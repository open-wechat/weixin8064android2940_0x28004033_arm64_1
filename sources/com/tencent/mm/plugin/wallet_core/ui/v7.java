package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.autogen.events.ReleaseFingerPrintAuthEvent;
import com.tencent.mm.plugin.wallet.pay.ui.WalletPayCustomUI;
import com.tencent.mm.plugin.wallet_core.ui.view.FavourLayout;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tenpay.android.wechat.MyKeyboardWindow;
import dl.qn;
import java.util.ArrayList;
import java.util.Collections;
import wq4.p96;

/* loaded from: classes10.dex */
public class v7 extends com.tencent.mm.ui.widget.dialog.h2 implements i0 {
    public static final /* synthetic */ int P = 0;
    public TextView A;
    public View B;
    public TextView C;
    public ImageView D;
    public int E;
    public boolean F;
    public int G;
    public int H;
    public Animation I;

    /* renamed from: J */
    public long f170638J;
    public int K;
    public String L;
    public int M;
    public boolean N;

    /* renamed from: d */
    public View f170639d;

    /* renamed from: e */
    public Button f170640e;

    /* renamed from: f */
    public ImageView f170641f;

    /* renamed from: g */
    public MyKeyboardWindow f170642g;

    /* renamed from: h */
    public View f170643h;

    /* renamed from: i */
    public TextView f170644i;

    /* renamed from: m */
    public TextView f170645m;

    /* renamed from: n */
    public TextView f170646n;

    /* renamed from: o */
    public FavourLayout f170647o;

    /* renamed from: p */
    public ImageView f170648p;

    /* renamed from: q */
    public EditHintPasswdView f170649q;

    /* renamed from: r */
    public u7 f170650r;

    /* renamed from: s */
    public View f170651s;

    /* renamed from: t */
    public View f170652t;

    /* renamed from: u */
    public TextView f170653u;

    /* renamed from: v */
    public View f170654v;

    /* renamed from: w */
    public t7 f170655w;

    /* renamed from: x */
    public DialogInterface.OnClickListener f170656x;

    /* renamed from: y */
    public DialogInterface.OnCancelListener f170657y;

    /* renamed from: z */
    public final com.tencent.mm.plugin.wallet_core.utils.m f170658z;

    public v7(Context context, int i16) {
        super(context, R.style.wh);
        this.f170658z = new com.tencent.mm.plugin.wallet_core.utils.m();
        this.E = 0;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = null;
        this.f170638J = -1L;
        this.K = 0;
        this.L = "";
        this.M = 0;
        this.N = false;
        View viewInflate = View.inflate(context, R.layout.d6q, null);
        this.f170639d = viewInflate;
        this.f170640e = (Button) viewInflate.findViewById(R.id.mm_alert_ok_btn);
        this.f170641f = (ImageView) this.f170639d.findViewById(R.id.pem);
        this.f170642g = (MyKeyboardWindow) this.f170639d.findViewById(R.id.tenpay_num_keyboard);
        this.f170643h = this.f170639d.findViewById(R.id.o1v);
        this.f170644i = (TextView) this.f170639d.findViewById(R.id.cgi);
        this.f170645m = (TextView) this.f170639d.findViewById(R.id.pet);
        this.f170646n = (TextView) this.f170639d.findViewById(R.id.dz0);
        ((TextView) this.f170639d.findViewById(R.id.klu)).getPaint().setFlags(16);
        this.f170647o = (FavourLayout) this.f170639d.findViewById(R.id.dy3);
        this.f170651s = this.f170639d.findViewById(R.id.dxq);
        this.f170648p = (ImageView) this.f170639d.findViewById(R.id.bra);
        this.f170652t = this.f170639d.findViewById(R.id.aei);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f170648p, com.tencent.mm.wallet_core.ui.r1.F());
        this.f170649q = (EditHintPasswdView) this.f170639d.findViewById(R.id.hdh);
        this.A = (TextView) this.f170639d.findViewById(R.id.peh);
        this.B = this.f170639d.findViewById(R.id.g5t);
        this.C = (TextView) this.f170639d.findViewById(R.id.g5w);
        this.D = (ImageView) this.f170639d.findViewById(R.id.g5s);
        this.f170653u = (TextView) this.f170639d.findViewById(R.id.bf1);
        this.f170654v = this.f170639d.findViewById(R.id.dxc);
        this.f170647o.setVisibility(8);
        setCanceledOnTouchOutside(true);
        getWindow().setSoftInputMode(2);
        if (com.tencent.mm.wallet_core.ui.r1.S()) {
            getWindow().addFlags(8192);
        }
        this.f170640e.setEnabled(false);
        this.f170640e.setTextColor(context.getResources().getColorStateList(R.color.a_o));
        z95.p.b(this.f170649q);
        this.f170649q.setOnInputValidListener(new j7(this));
        this.f170649q.requestFocus();
        TextView textView = (TextView) this.f170639d.findViewById(R.id.pet);
        if (textView != null) {
            textView.setText(nt0.w1.J() ? context.getString(R.string.kww) : context.getString(R.string.kwv));
        }
        EditText editText = (EditText) this.f170639d.findViewById(R.id.pbn);
        com.tencent.mm.wallet_core.ui.r1.x0(editText);
        this.f170642g.setInputEditText(editText);
        com.tencent.mm.wallet_core.e eVar = new com.tencent.mm.wallet_core.e(true);
        this.f170642g.setSecureAccessibility(eVar);
        editText.setAccessibilityDelegate(eVar);
        com.tencent.mm.wallet_core.ui.r1.Q(this.f170649q, this.f170642g);
        editText.setOnClickListener(new k7(this));
        this.f170639d.findViewById(R.id.tenpay_push_down).setOnClickListener(new l7(this));
        l();
    }

    public static boolean g() {
        rg0.j1.i();
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINGER_PRINT_IS_FORCE_PWD_MODE_BOOLEAN_SYNC, Boolean.FALSE);
        if (objM != null) {
            return ((Boolean) objM).booleanValue();
        }
        return false;
    }

    public static void k(boolean z16) {
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINGER_PRINT_IS_FORCE_PWD_MODE_BOOLEAN_SYNC, Boolean.valueOf(z16));
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.i0
    public void B0() {
        this.N = false;
        nt0.w1.J();
    }

    public final void d() {
        this.A.setText(getContext().getString(R.string.klv));
        this.E = 0;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f170638J = SystemClock.elapsedRealtime();
        View view = this.B;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f170649q.setVisibility(0);
        if (!this.f170643h.isShown()) {
            View view2 = this.f170643h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdCustomDialog", "changeToPwd", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f170645m.setText(R.string.kwv);
        k(true);
        this.K = 0;
        this.L = "";
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11977, 1, 0, 0, 0, 0, 1);
        com.tencent.mm.wallet_core.ui.r1.s0(29, 1);
        h();
    }

    @Override // com.tencent.mm.ui.widget.dialog.h2, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPwdCustomDialog", "dismiss exception, e = " + e16.getMessage(), null);
        }
        h();
        this.f170658z.a();
        com.tencent.mm.wallet_core.ui.r1.r0(this.f170649q, this.f170642g);
    }

    public void e() {
        k(false);
        DialogInterface.OnClickListener onClickListener = this.f170656x;
        if (onClickListener != null) {
            onClickListener.onClick(this, 0);
        }
        dismiss();
        if (this.f170650r != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "doOk use_touch: %s soterAuthReq: %s ", Integer.valueOf(this.K), this.L);
            u7 u7Var = this.f170650r;
            String text = this.f170649q.getText();
            int i16 = this.K == 1 ? 1 : 0;
            String str = this.L;
            com.tencent.mm.plugin.wallet.pay.ui.u uVar = (com.tencent.mm.plugin.wallet.pay.ui.u) u7Var;
            uVar.getClass();
            WalletPayCustomUI walletPayCustomUI = uVar.f168795a;
            p96 p96Var = walletPayCustomUI.f168671e;
            walletPayCustomUI.doSceneProgress(new jf4.c0(text, p96Var.f407210g, p96Var.f407207d, p96Var.f407208e, p96Var.f407209f, p96Var.f407211h, i16, str, ""), true);
        }
        if (this.f170638J < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletPwdCustomDialog", "hy: not set update mode time yet. abandon", null);
            return;
        }
        int i17 = this.E;
        if (i17 == 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(686L, 0L, 1L, false);
            long j16 = this.f170638J;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            g0Var.idkeyStat(686L, 1L, SystemClock.elapsedRealtime() - j16, false);
            return;
        }
        if (i17 == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(686L, 2L, 1L, false);
            long j17 = this.f170638J;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            g0Var2.idkeyStat(686L, 3L, SystemClock.elapsedRealtime() - j17, false);
        }
    }

    public final void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "hy: send release FPManager", null);
        new ReleaseFingerPrintAuthEvent().e();
    }

    public final void j() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdCustomDialog", "reqFingerPrintAuth %s", com.tencent.mm.sdk.platformtools.c4.b(true));
        i14.n.b();
        OpenFingerPrintAuthEvent openFingerPrintAuthEvent = new OpenFingerPrintAuthEvent();
        qn qnVar = openFingerPrintAuthEvent.f51943g;
        qnVar.f213932a = null;
        qnVar.f213933b = 1;
        qnVar.f213934c = new q7(this, openFingerPrintAuthEvent);
        openFingerPrintAuthEvent.b(Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.ui.v7.l():void");
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.i0
    public void onActivityPause() {
        this.N = true;
        if (!nt0.w1.J() && this.E == 1) {
            d();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f170639d);
        qd5.m.c().b();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            DialogInterface.OnCancelListener onCancelListener = this.f170657y;
            if (onCancelListener != null) {
                onCancelListener.onCancel(this);
            }
            t7 t7Var = this.f170655w;
            if (t7Var != null) {
                ((com.tencent.mm.plugin.wallet.pay.ui.w) t7Var).f168799a.finish();
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z16) {
        super.setCancelable(z16);
        setCanceledOnTouchOutside(z16);
    }
}
