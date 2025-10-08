package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.autogen.events.F2fPayCheckEvent;
import com.tencent.mm.autogen.events.RemittanceLargeMoneyPayEvent;
import com.tencent.mm.autogen.events.WalletErrorCodeDialogClickEvent;
import com.tencent.mm.autogen.mmdata.rpt.WCPayLargeAmountTransferReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCPayTrasnferCheckRealNameReportStruct;
import com.tencent.mm.plugin.wallet_payu.balance.ui.WalletPayUBalanceResultUI;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tenpay.android.wechat.MyKeyboardWindow;
import dl.sq;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import wq4.au6;
import wq4.cu6;
import wq4.kt3;
import wq4.kv;
import wq4.re6;
import wq4.sv;
import wq4.uy;

@tw4.a(2)
/* loaded from: classes10.dex */
public abstract class RemittanceNewBaseUI extends WalletBaseUI implements rt.e0, v95.v, com.tencent.mm.sdk.platformtools.i7 {

    /* renamed from: l2 */
    public static final /* synthetic */ int f148115l2 = 0;
    public ScrollView A;
    public boolean A1;
    public LinearLayout B;
    public String B1;
    public LinearLayout C;
    public String C1;
    public LinearLayout D;
    public int D1;
    public RelativeLayout E;
    public final int E1;
    public TextView F;
    public boolean F1;
    public RelativeLayout G;
    public LinearLayout G1;
    public String H;
    public LinearLayout H1;
    public String I;
    public TextView I1;

    /* renamed from: J */
    public String f148116J;
    public CdnImageView J1;
    public String K;
    public CdnImageView K1;
    public int L;
    public TextView L1;
    public String M;
    public LinearLayout M1;
    public String N;
    public LinearLayout N1;
    public TextView O1;
    public String P;
    public TextView P1;
    public int Q;
    public TextView Q1;
    public int R;
    public ProgressBar R1;
    public int S;
    public TextView S1;
    public int T;
    public boolean T1;
    public String U;
    public boolean U1;
    public String V;
    public int V1;
    public String W;
    public final Runnable W1;
    public String X;
    public final IListener X1;
    public String Y;
    public boolean Y1;
    public boolean Z;
    public boolean Z1;

    /* renamed from: a2 */
    public boolean f148117a2;

    /* renamed from: b2 */
    public boolean f148118b2;

    /* renamed from: c2 */
    public final IListener f148119c2;

    /* renamed from: d2 */
    public uy f148120d2;

    /* renamed from: e */
    public ee4.a f148121e;

    /* renamed from: e2 */
    public final IListener f148122e2;

    /* renamed from: f */
    public double f148123f;

    /* renamed from: f2 */
    public int f148124f2;

    /* renamed from: g */
    public String f148125g;

    /* renamed from: g2 */
    public double f148126g2;

    /* renamed from: h */
    public String f148127h;

    /* renamed from: h2 */
    public String f148128h2;

    /* renamed from: i */
    public String f148129i;

    /* renamed from: i2 */
    public String f148130i2;

    /* renamed from: j2 */
    public String f148131j2;

    /* renamed from: k2 */
    public final IListener f148132k2;

    /* renamed from: l1 */
    public boolean f148133l1;

    /* renamed from: m */
    public int f148134m;

    /* renamed from: n */
    public int f148135n;

    /* renamed from: o */
    public int f148136o;

    /* renamed from: p */
    public String f148137p;

    /* renamed from: p0 */
    public final Map f148138p0;

    /* renamed from: p1 */
    public boolean f148139p1;

    /* renamed from: q */
    public WcPayKeyboard f148140q;

    /* renamed from: q1 */
    public com.tencent.mm.plugin.remittance.model.q0 f148141q1;

    /* renamed from: r */
    public WalletFormView f148142r;

    /* renamed from: r1 */
    public com.tencent.mm.plugin.remittance.model.o1 f148143r1;

    /* renamed from: s */
    public ImageView f148144s;

    /* renamed from: s1 */
    public WCPayLargeAmountTransferReportStruct f148145s1;

    /* renamed from: t */
    public TextView f148146t;

    /* renamed from: t1 */
    public boolean f148147t1;

    /* renamed from: u */
    public TextView f148148u;

    /* renamed from: u1 */
    public String f148149u1;

    /* renamed from: v */
    public TextView f148150v;

    /* renamed from: v1 */
    public com.tencent.mm.ui.widget.dialog.o3 f148151v1;

    /* renamed from: w */
    public TextView f148152w;

    /* renamed from: w1 */
    public RemittanceRemarkInputHalfPage f148153w1;

    /* renamed from: x */
    public TextView f148154x;

    /* renamed from: x0 */
    public String f148155x0;

    /* renamed from: x1 */
    public long f148156x1;

    /* renamed from: y */
    public TextView f148157y;

    /* renamed from: y0 */
    public String f148158y0;

    /* renamed from: y1 */
    public String f148159y1;

    /* renamed from: z */
    public TextView f148160z;

    /* renamed from: z1 */
    public long f148161z1;

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (remittanceNewBaseUI.V1 == 2 && remittanceNewBaseUI.isHandleAutoShowNormalStWcKb()) {
                remittanceNewBaseUI.showNormalStWcKb();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$10 */
    class AnonymousClass10 implements com.tencent.mm.wallet_core.ui.z {
        public AnonymousClass10() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z
        public void onClick(View view) {
            RemittanceNewBaseUI.O6(RemittanceNewBaseUI.this);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$11 */
    class AnonymousClass11 implements nt0.y7 {
        public AnonymousClass11(long j16) {
        }

        @Override // nt0.y7
        public void a(String str, boolean z16) {
            if (z16) {
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                System.currentTimeMillis();
                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
                com.tencent.mm.modelavatar.g.f(str, 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceNewBaseUI", "getContact failed", null);
            }
            int i16 = RemittanceNewBaseUI.f148115l2;
            RemittanceNewBaseUI.this.n7();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$12 */
    /* loaded from: classes4.dex */
    class AnonymousClass12 implements Runnable {
        public AnonymousClass12() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.C1)) {
                remittanceNewBaseUI.R1.setVisibility(0);
                remittanceNewBaseUI.R1.setAlpha(0.0f);
                remittanceNewBaseUI.R1.animate().alpha(1.0f).setDuration(300L).setListener(null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$13 */
    class AnonymousClass13 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ String f148166d;

        /* renamed from: e */
        public final /* synthetic */ String f148167e;

        public AnonymousClass13(String str, String str2) {
            str = str;
            str = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.r7(remittanceNewBaseUI.P1, str, "", str);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$14 */
    class AnonymousClass14 implements Runnable {
        public AnonymousClass14() {
        }

        @Override // java.lang.Runnable
        public void run() {
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            ((com.tencent.mm.feature.avatar.w) zVar).ma(remittanceNewBaseUI.f148144s, remittanceNewBaseUI.f148127h, 0.1f);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$15 */
    class AnonymousClass15 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ Runnable f148170d;

        public AnonymousClass15(RemittanceNewBaseUI remittanceNewBaseUI, Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            runnable.run();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$16 */
    class AnonymousClass16 implements TextWatcher {
        public AnonymousClass16() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int i16 = RemittanceNewBaseUI.f148115l2;
            RemittanceNewBaseUI.this.f148140q.e(true);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$17 */
    class AnonymousClass17 implements Runnable {
        public AnonymousClass17() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI.this.f148142r.getContentEt().requestFocus();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$18 */
    class AnonymousClass18 implements com.tencent.mm.wallet_core.ui.m {
        public AnonymousClass18(RemittanceNewBaseUI remittanceNewBaseUI) {
        }

        @Override // com.tencent.mm.wallet_core.ui.m
        public void onVisibleStateChange(boolean z16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$19 */
    class AnonymousClass19 implements com.tencent.mm.ui.widget.dialog.t1 {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.modelbase.n1 f148173a;

        public AnonymousClass19(RemittanceNewBaseUI remittanceNewBaseUI, com.tencent.mm.modelbase.n1 n1Var) {
            n1Var = n1Var;
        }

        @Override // com.tencent.mm.ui.widget.dialog.t1
        public void a(boolean z16, String str) {
            int i16 = ((com.tencent.mm.plugin.remittance.model.q0) n1Var).W;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "error_retcode: %s", Integer.valueOf(i16));
            g2 g2Var = f2.f148391a;
            if (i16 == 268491141) {
                g2.b();
                g2Var.a(2);
            } else {
                g2.b();
                g2Var.a(0);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$2 */
    class AnonymousClass2 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass2() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            int i16 = remittanceNewBaseUI.f148134m;
            if (i16 == 1 || i16 == 6) {
                com.tencent.mm.plugin.remittance.model.l0 l0Var = new com.tencent.mm.plugin.remittance.model.l0(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148137p);
                l0Var.setProcessName("RemittanceProcess");
                remittanceNewBaseUI.doSceneProgress(l0Var);
                remittanceNewBaseUI.finish();
            } else if (i16 == 2 || i16 == 5) {
                remittanceNewBaseUI.finish();
            } else {
                Intent intent = new Intent();
                intent.putExtra("recent_remittance_contact_list", com.tencent.mm.plugin.remittance.model.u1.b());
                intent.setClass(remittanceNewBaseUI.getContext(), SelectRemittanceContactUI.class);
                remittanceNewBaseUI.startActivityForResult(intent, 2);
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$20 */
    class AnonymousClass20 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ boolean f148175d;

        public AnonymousClass20(boolean z16) {
            z = z16;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            dialogInterface.dismiss();
            if (z) {
                RemittanceNewBaseUI.this.finish();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$21 */
    public class AnonymousClass21 extends IListener<WalletErrorCodeDialogClickEvent> {
        public AnonymousClass21(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -260010650;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            WalletErrorCodeDialogClickEvent walletErrorCodeDialogClickEvent = (WalletErrorCodeDialogClickEvent) iEvent;
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (remittanceNewBaseUI.A1) {
                com.tencent.mm.plugin.remittance.model.o1 o1Var = remittanceNewBaseUI.f148143r1;
                if (o1Var != null && com.tencent.mm.sdk.platformtools.x8.D0(o1Var.getReqResp().getUri(), walletErrorCodeDialogClickEvent.f52295g.f212894a)) {
                    if (remittanceNewBaseUI.f148143r1.f147614r.f410208n == 1) {
                        remittanceNewBaseUI.finish();
                    }
                }
            } else {
                com.tencent.mm.plugin.remittance.model.q0 q0Var = remittanceNewBaseUI.f148141q1;
                if (q0Var != null && com.tencent.mm.sdk.platformtools.x8.D0(q0Var.getUri(), walletErrorCodeDialogClickEvent.f52295g.f212894a)) {
                    if (remittanceNewBaseUI.f148141q1.T == 1) {
                        remittanceNewBaseUI.finish();
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$22 */
    class AnonymousClass22 implements com.tencent.mm.plugin.wallet_core.utils.j0 {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.o1 f148178a;

        public AnonymousClass22(com.tencent.mm.plugin.remittance.model.o1 o1Var) {
            o1Var = o1Var;
        }

        @Override // com.tencent.mm.plugin.wallet_core.utils.j0
        public void a(kt3 kt3Var) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "click intercept button %s %s", Integer.valueOf(kt3Var.f403434e), kt3Var.f403433d);
            int i16 = kt3Var.f403434e;
            com.tencent.mm.plugin.remittance.model.o1 o1Var = o1Var;
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (i16 == 0) {
                String str = o1Var.f147614r.f410205h;
                int i17 = RemittanceNewBaseUI.f148115l2;
                remittanceNewBaseUI.b7(2, 2, str);
            } else {
                if (i16 == 1) {
                    String str2 = o1Var.f147614r.f410205h;
                    int i18 = RemittanceNewBaseUI.f148115l2;
                    remittanceNewBaseUI.b7(2, 2, str2);
                    remittanceNewBaseUI.finish();
                    return;
                }
                if (i16 == 2) {
                    String str3 = o1Var.f147614r.f410205h;
                    int i19 = RemittanceNewBaseUI.f148115l2;
                    remittanceNewBaseUI.b7(2, 3, str3);
                    if (((WalletBaseUI) remittanceNewBaseUI).mKindaEnable) {
                        remittanceNewBaseUI.showLoading();
                    }
                    remittanceNewBaseUI.l7(o1Var);
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$23 */
    class AnonymousClass23 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148180d;

        public AnonymousClass23(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "goto h5: %s", q0Var.f147673z.f344969d);
            com.tencent.mm.wallet_core.ui.r1.Y(RemittanceNewBaseUI.this.getContext(), q0Var.f147673z.f344969d, false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$24 */
    class AnonymousClass24 implements DialogInterface.OnClickListener {
        public AnonymousClass24(RemittanceNewBaseUI remittanceNewBaseUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$25 */
    class AnonymousClass25 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148182d;

        public AnonymousClass25(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            String str = q0Var.D;
            int i17 = RemittanceNewBaseUI.f148115l2;
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.b7(2, 3, str);
            if (remittanceNewBaseUI.i7(q0Var)) {
                return;
            }
            if (remittanceNewBaseUI.f7(q0Var).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "showAmountReInputPage success", null);
            } else {
                remittanceNewBaseUI.showLoading();
                remittanceNewBaseUI.m7(q0Var.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$26 */
    class AnonymousClass26 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148184d;

        public AnonymousClass26(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
            String str = q0Var.D;
            int i17 = RemittanceNewBaseUI.f148115l2;
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.b7(2, 2, str);
            int i18 = remittanceNewBaseUI.f148134m;
            if (i18 == 1 || i18 == 6) {
                com.tencent.mm.plugin.remittance.model.l0 l0Var = new com.tencent.mm.plugin.remittance.model.l0(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148137p);
                l0Var.setProcessName("RemittanceProcess");
                remittanceNewBaseUI.doSceneProgress(l0Var);
                remittanceNewBaseUI.finish();
                return;
            }
            if (i18 == 2 || i18 == 5) {
                remittanceNewBaseUI.finish();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("recent_remittance_contact_list", com.tencent.mm.plugin.remittance.model.u1.b());
            intent.setClass(remittanceNewBaseUI.getContext(), SelectRemittanceContactUI.class);
            remittanceNewBaseUI.startActivityForResult(intent, 2);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$27 */
    public class AnonymousClass27 extends IListener<RemittanceLargeMoneyPayEvent> {
        public AnonymousClass27(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -84556123;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            sq sqVar;
            RemittanceLargeMoneyPayEvent remittanceLargeMoneyPayEvent = (RemittanceLargeMoneyPayEvent) iEvent;
            if (remittanceLargeMoneyPayEvent == null || (sqVar = remittanceLargeMoneyPayEvent.f52023g) == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "event == null || event.data == null", null);
                return false;
            }
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "LargeMoney callback\uff0cmPlaceOrderAttach\uff1a%s event:%s", remittanceNewBaseUI.f148158y0, sqVar.f214119a);
            if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.f148158y0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "carsonhe mPlaceOrderAttach is null ", null);
                return false;
            }
            if (!remittanceNewBaseUI.f148158y0.equals(sqVar.f214119a)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "mPlaceOrderAttach not equals ", null);
                return false;
            }
            remittanceNewBaseUI.f148123f = sqVar.f214120b;
            remittanceNewBaseUI.Q6(remittanceNewBaseUI.f148158y0);
            remittanceNewBaseUI.f148119c2.dead();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$28 */
    class AnonymousClass28 implements com.tencent.mm.ui.widget.dialog.l3 {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148187a;

        public AnonymousClass28(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // com.tencent.mm.ui.widget.dialog.l3
        public void a() throws ClassNotFoundException {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
            if (o3Var != null) {
                o3Var.z();
                remittanceNewBaseUI.f148151v1 = null;
            }
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            if (remittanceNewBaseUI.i7(q0Var)) {
                return;
            }
            if (((WalletBaseUI) remittanceNewBaseUI).mKindaEnable) {
                remittanceNewBaseUI.showLoading();
            }
            remittanceNewBaseUI.m7(q0Var.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$29 */
    class AnonymousClass29 implements com.tencent.mm.ui.widget.dialog.l3 {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148189a;

        public AnonymousClass29(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // com.tencent.mm.ui.widget.dialog.l3
        public void a() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
            if (o3Var != null) {
                o3Var.z();
                remittanceNewBaseUI.f148151v1 = null;
            }
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            if (com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f147656f.f147644c)) {
                com.tencent.mm.wallet_core.a.k(remittanceNewBaseUI, "order", "ShowOrdersInfoProcess", null, null);
                return;
            }
            dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
            String str = q0Var.f147656f.f147644c;
            ((cr.a) c0Var).getClass();
            c01.b.c(remittanceNewBaseUI, str, 5, true);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$3 */
    class AnonymousClass3 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass3() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) throws Resources.NotFoundException {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            int i16 = remittanceNewBaseUI.f148135n;
            RemittanceNewBaseUI remittanceNewBaseUI2 = RemittanceNewBaseUI.this;
            if (i16 != 33) {
                remittanceNewBaseUI.f148123f = com.tencent.mm.sdk.platformtools.x8.F(remittanceNewBaseUI.f148142r.getText(), 0.0d);
                if (!remittanceNewBaseUI2.f148142r.n()) {
                    Toast toastMakeText = co.a.makeText(remittanceNewBaseUI2.getContext(), "", 0);
                    View viewInflate = View.inflate(remittanceNewBaseUI2.getContext(), R.layout.rq, null);
                    String string = remittanceNewBaseUI2.getContext().getResources().getString(R.string.i0i);
                    ((WeImageView) viewInflate.findViewById(R.id.oe2)).setImageResource(R.raw.icons_filled_info);
                    ((TextView) viewInflate.findViewById(R.id.oe3)).setText(string);
                    toastMakeText.setGravity(17, 0, 0);
                    toastMakeText.setView(viewInflate);
                    toastMakeText.show();
                    viewInflate.announceForAccessibility(string);
                } else if (remittanceNewBaseUI2.f148123f < 0.01d) {
                    remittanceNewBaseUI2.h7();
                } else {
                    remittanceNewBaseUI2.hideWcKb();
                    remittanceNewBaseUI2.f148142r.clearFocus();
                    RemittanceNewBaseUI remittanceNewBaseUI3 = RemittanceNewBaseUI.this;
                    if (remittanceNewBaseUI3.A1) {
                        remittanceNewBaseUI3.V6(remittanceNewBaseUI3.H, remittanceNewBaseUI3.I);
                    } else {
                        String str = remittanceNewBaseUI3.H;
                        int i17 = remittanceNewBaseUI3.f148136o;
                        remittanceNewBaseUI3.getClass();
                        remittanceNewBaseUI2.getClass();
                        remittanceNewBaseUI3.S6(str, i17, null, null, remittanceNewBaseUI2.I, null, "", null);
                    }
                }
            } else if (!remittanceNewBaseUI.A1) {
                String str2 = remittanceNewBaseUI.H;
                int i18 = remittanceNewBaseUI.f148136o;
                remittanceNewBaseUI.getClass();
                remittanceNewBaseUI2.getClass();
                remittanceNewBaseUI.S6(str2, i18, null, null, remittanceNewBaseUI2.I, remittanceNewBaseUI2.f148116J, "", null);
            }
            remittanceNewBaseUI2.getClass();
            if (remittanceNewBaseUI2.f148134m == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 15, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 6, 1);
            }
            if (remittanceNewBaseUI2.f148134m != 1 || com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI2.H)) {
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14074, 2);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$30 */
    class AnonymousClass30 implements com.tencent.mm.ui.widget.dialog.l3 {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148192a;

        public AnonymousClass30(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // com.tencent.mm.ui.widget.dialog.l3
        public void a() throws ClassNotFoundException {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
            if (o3Var != null) {
                o3Var.z();
                remittanceNewBaseUI.f148151v1 = null;
            }
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            if (remittanceNewBaseUI.i7(q0Var)) {
                return;
            }
            remittanceNewBaseUI.showLoading();
            remittanceNewBaseUI.m7(q0Var.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$31 */
    class AnonymousClass31 implements com.tencent.mm.ui.widget.dialog.l3 {
        public AnonymousClass31() {
        }

        @Override // com.tencent.mm.ui.widget.dialog.l3
        public void a() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
            if (o3Var != null) {
                o3Var.z();
                remittanceNewBaseUI.f148151v1 = null;
            }
            com.tencent.mm.wallet_core.a.k(remittanceNewBaseUI, "order", "ShowOrdersInfoProcess", null, null);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$32 */
    /* loaded from: classes6.dex */
    class AnonymousClass32 implements View.OnClickListener {
        public AnonymousClass32() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.ui.widget.dialog.o3 o3Var = RemittanceNewBaseUI.this.f148151v1;
            if (o3Var != null) {
                o3Var.z();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$33 */
    class AnonymousClass33 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148196d;

        public AnonymousClass33(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws ClassNotFoundException {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.showLoading();
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            remittanceNewBaseUI.m7(q0Var.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var);
            if (remittanceNewBaseUI.f148134m == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 12, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 3, 1);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$34 */
    class AnonymousClass34 implements z {

        /* renamed from: a */
        public final /* synthetic */ String f148198a;

        public AnonymousClass34(String str) {
            str = str;
        }

        @Override // com.tencent.mm.plugin.remittance.ui.z
        public void onCancel() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.W = "";
            remittanceNewBaseUI.hideLoading();
            remittanceNewBaseUI.showNormalStWcKb();
        }

        @Override // com.tencent.mm.plugin.remittance.ui.z
        public void onINputName(String str) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onDialogClick  %s", str);
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.W = str;
            remittanceNewBaseUI.Q6(str);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$35 */
    class AnonymousClass35 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148200d;

        /* renamed from: e */
        public final /* synthetic */ String f148201e;

        /* renamed from: f */
        public final /* synthetic */ String f148202f;

        /* renamed from: g */
        public final /* synthetic */ String f148203g;

        public AnonymousClass35(com.tencent.mm.plugin.remittance.model.q0 q0Var, String str, String str2, String str3) {
            q0Var = q0Var;
            str = str;
            str = str2;
            str = str3;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onClick1 realNameCheckMessage %s", remittanceNewBaseUI.f148120d2);
            WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct = new WCPayTrasnferCheckRealNameReportStruct();
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            wCPayTrasnferCheckRealNameReportStruct.f59194f = (int) q0Var.f147672y;
            wCPayTrasnferCheckRealNameReportStruct.p(q0Var.S);
            wCPayTrasnferCheckRealNameReportStruct.f59192d = 9L;
            wCPayTrasnferCheckRealNameReportStruct.k();
            q0Var.R = null;
            if (remittanceNewBaseUI.f7(q0Var).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "showAmountReInputPage success", null);
                return;
            }
            remittanceNewBaseUI.m7(str, str, str, q0Var);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$36 */
    class AnonymousClass36 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148205d;

        public AnonymousClass36(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            q0Var = q0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onClick1", null);
            WCPayTrasnferCheckRealNameReportStruct wCPayTrasnferCheckRealNameReportStruct = new WCPayTrasnferCheckRealNameReportStruct();
            com.tencent.mm.plugin.remittance.model.q0 q0Var = q0Var;
            wCPayTrasnferCheckRealNameReportStruct.f59194f = (int) q0Var.f147672y;
            wCPayTrasnferCheckRealNameReportStruct.p(q0Var.S);
            wCPayTrasnferCheckRealNameReportStruct.f59192d = 8L;
            wCPayTrasnferCheckRealNameReportStruct.k();
            RemittanceNewBaseUI.this.hideLoading();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$37 */
    class AnonymousClass37 implements DialogInterface.OnClickListener {
        public AnonymousClass37() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            RemittanceNewBaseUI.this.hideLoading();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$38 */
    public class AnonymousClass38 extends IListener<F2fDynamicStartPayEvent> {
        public AnonymousClass38(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1113934945;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            F2fDynamicStartPayEvent f2fDynamicStartPayEvent = (F2fDynamicStartPayEvent) iEvent;
            if (f2fDynamicStartPayEvent.f51570g.f212915c == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 4, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 5, 1);
            }
            dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
            String str = g9Var.f212913a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "receive dynamic req: %s, %s", Integer.valueOf(g9Var.f212915c), str);
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (remittanceNewBaseUI.f148135n == 33) {
                String str2 = remittanceNewBaseUI.H;
                int i16 = remittanceNewBaseUI.f148136o;
                remittanceNewBaseUI.getClass();
                remittanceNewBaseUI.S6(str2, i16, null, null, remittanceNewBaseUI.I, remittanceNewBaseUI.f148116J, str, f2fDynamicStartPayEvent);
                return false;
            }
            String str3 = remittanceNewBaseUI.H;
            int i17 = remittanceNewBaseUI.f148136o;
            remittanceNewBaseUI.getClass();
            remittanceNewBaseUI.S6(str3, i17, null, null, remittanceNewBaseUI.I, null, str, f2fDynamicStartPayEvent);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$39 */
    class AnonymousClass39 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ TextView f148209d;

        public AnonymousClass39(TextView textView) {
            textView = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i16 = RemittanceNewBaseUI.f148115l2;
            RemittanceNewBaseUI.this.q7(textView);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$4 */
    /* loaded from: classes7.dex */
    class AnonymousClass4 implements TextView.OnEditorActionListener {

        /* renamed from: d */
        public final /* synthetic */ View.OnClickListener f148211d;

        public AnonymousClass4(RemittanceNewBaseUI remittanceNewBaseUI, View.OnClickListener onClickListener) {
            onClickListener = onClickListener;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
            if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "click enter", null);
                onClickListener.onClick(null);
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$40 */
    class AnonymousClass40 implements DialogInterface.OnClickListener {
        public AnonymousClass40() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23749, 2);
            RemittanceNewBaseUI.this.showNormalStWcKb();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$41 */
    class AnonymousClass41 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.o1 f148213d;

        /* renamed from: e */
        public final /* synthetic */ String f148214e;

        /* renamed from: f */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148215f;

        public AnonymousClass41(com.tencent.mm.plugin.remittance.model.o1 o1Var, String str, com.tencent.mm.plugin.remittance.model.q0 q0Var) {
            o1Var = o1Var;
            str = str;
            q0Var = q0Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23749, 3);
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.showLoading();
            if (remittanceNewBaseUI.A1) {
                remittanceNewBaseUI.l7(o1Var);
                return;
            }
            remittanceNewBaseUI.m7(str, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$42 */
    public class AnonymousClass42 extends IListener<F2fPayCheckEvent> {
        public AnonymousClass42(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1822922800;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            F2fPayCheckEvent f2fPayCheckEvent = (F2fPayCheckEvent) iEvent;
            dl.i9 i9Var = f2fPayCheckEvent.f51572g;
            String str = i9Var.f213133a;
            boolean z16 = i9Var.f213135c;
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.RemittanceNewBaseUI", "F2fPayCheckEvent is from kinda", null);
                remittanceNewBaseUI.f148139p1 = false;
                com.tencent.mm.sdk.platformtools.x3.i(remittanceNewBaseUI.W1, 300L);
                dl.i9 i9Var2 = f2fPayCheckEvent.f51572g;
                int i16 = i9Var2.f213136d;
                boolean z17 = true;
                if (i16 == 1) {
                    remittanceNewBaseUI.P6(str, i9Var2.f213134b);
                    if (i9Var2.f213137e != remittanceNewBaseUI.getContext().hashCode()) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceNewBaseUI", "callback to wrong page: %s, %s", Integer.valueOf(i9Var2.f213137e), Integer.valueOf(remittanceNewBaseUI.getContext().hashCode()));
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.X)) {
                        rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148127h, "");
                    } else {
                        rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.X, remittanceNewBaseUI.f148127h);
                    }
                    if (remittanceNewBaseUI.f148156x1 > 0) {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.X)) {
                            com.tencent.mm.plugin.remittance.model.h.f147537b.a(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                        } else {
                            com.tencent.mm.plugin.remittance.model.h.f147537b.a(remittanceNewBaseUI.X, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                        }
                    }
                } else if (i16 == 2) {
                    int i17 = remittanceNewBaseUI.f148134m;
                    if (i17 != 2 && i17 != 5) {
                        z17 = false;
                    }
                    if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.f148127h) || z17) {
                        remittanceNewBaseUI.finish();
                    } else {
                        Intent intent = new Intent();
                        intent.putExtra("Chat_User", remittanceNewBaseUI.f148127h);
                        intent.putExtra("finish_direct", false);
                        oq4.l.u(remittanceNewBaseUI, ".ui.chatting.ChattingUI", intent, null);
                    }
                }
            } else {
                String str2 = i9Var.f213134b;
                int i18 = RemittanceNewBaseUI.f148115l2;
                remittanceNewBaseUI.P6(str, str2);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$43 */
    class AnonymousClass43 implements com.tencent.mm.wallet_core.ui.z {
        public AnonymousClass43() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z
        public void onClick(View view) {
            RemittanceNewBaseUI.O6(RemittanceNewBaseUI.this);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$44 */
    class AnonymousClass44 implements tw4.a1 {
        public AnonymousClass44() {
        }

        @Override // tw4.a1
        public boolean onFinish(CharSequence charSequence) {
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString());
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (zK0) {
                remittanceNewBaseUI.H = null;
            } else {
                remittanceNewBaseUI.H = charSequence.toString();
            }
            RemittanceNewBaseUI.N6(remittanceNewBaseUI);
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$45 */
    class AnonymousClass45 implements DialogInterface.OnClickListener {

        /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$45$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RemittanceNewBaseUI.this.hideVKB();
            }
        }

        public AnonymousClass45() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.sdk.platformtools.x3.i(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.45.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    RemittanceNewBaseUI.this.hideVKB();
                }
            }, 500L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$46 */
    class AnonymousClass46 implements g7 {
        public AnonymousClass46() {
        }

        @Override // com.tencent.mm.plugin.remittance.ui.g7
        public void onResult(boolean z16, String str, String str2) {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            if (!z16) {
                remittanceNewBaseUI.H = str;
                remittanceNewBaseUI.I += str2;
                RemittanceNewBaseUI.N6(remittanceNewBaseUI);
            }
            remittanceNewBaseUI.f148142r.p();
            remittanceNewBaseUI.showNormalStWcKb();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$47 */
    /* loaded from: classes4.dex */
    class AnonymousClass47 implements Runnable {
        public AnonymousClass47() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceNewBaseUI.H1.getLayoutParams();
            layoutParams.width = remittanceNewBaseUI.K1.getRight() + is4.a.b(remittanceNewBaseUI.getContext(), 8);
            layoutParams.height = is4.a.b(remittanceNewBaseUI.getContext(), 36);
            remittanceNewBaseUI.H1.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) remittanceNewBaseUI.D.getLayoutParams();
            layoutParams2.topMargin = is4.a.b(remittanceNewBaseUI.getContext(), 16);
            remittanceNewBaseUI.D.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) remittanceNewBaseUI.L1.getLayoutParams();
            layoutParams3.topMargin = is4.a.b(remittanceNewBaseUI.getContext(), 0);
            remittanceNewBaseUI.L1.setLayoutParams(layoutParams3);
            remittanceNewBaseUI.I1.setMaxWidth((((remittanceNewBaseUI.G1.getWidth() - is4.a.b(remittanceNewBaseUI.getContext(), 20)) - is4.a.b(remittanceNewBaseUI.getContext(), 8)) - is4.a.b(remittanceNewBaseUI.getContext(), 12)) - is4.a.b(remittanceNewBaseUI.getContext(), 16));
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$48 */
    /* loaded from: classes4.dex */
    class AnonymousClass48 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ cu6 f148224d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass48(cu6 cu6Var) {
            super(false);
            cu6Var = cu6Var;
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            cu6 cu6Var = cu6Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " click option item : %s ,type:%s", cu6Var.f396781d, Integer.valueOf(cu6Var.f396782e.f395113d));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 1, 2);
            au6 au6Var = cu6Var.f396782e;
            int i16 = au6Var.f395113d;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " textInfo.jumpInfo.url \uff1a%s", au6Var.f395114e);
                com.tencent.mm.wallet_core.ui.r1.Y(RemittanceNewBaseUI.this.getContext(), cu6Var.f396782e.f395114e, false);
            } else if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " textInfo.jumpInfo.username \uff1a%s", au6Var.f395115f);
                au6 au6Var2 = cu6Var.f396782e;
                com.tencent.mm.wallet_core.ui.r1.d0(au6Var2.f395115f, au6Var2.f395116g, 0, 1000);
            } else if (i16 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", "unknow text info type", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", " text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$49 */
    /* loaded from: classes4.dex */
    class AnonymousClass49 implements Runnable {
        public AnonymousClass49() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceNewBaseUI.H1.getLayoutParams();
            layoutParams.width = remittanceNewBaseUI.K1.getRight() + is4.a.b(remittanceNewBaseUI.getContext(), 8);
            layoutParams.height = is4.a.b(remittanceNewBaseUI.getContext(), 36);
            remittanceNewBaseUI.H1.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) remittanceNewBaseUI.D.getLayoutParams();
            layoutParams2.topMargin = is4.a.b(remittanceNewBaseUI.getContext(), 16);
            remittanceNewBaseUI.D.setLayoutParams(layoutParams2);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) remittanceNewBaseUI.L1.getLayoutParams();
            layoutParams3.topMargin = is4.a.b(remittanceNewBaseUI.getContext(), 0);
            remittanceNewBaseUI.L1.setLayoutParams(layoutParams3);
            remittanceNewBaseUI.I1.setMaxWidth((((remittanceNewBaseUI.G1.getWidth() - is4.a.b(remittanceNewBaseUI.getContext(), 20)) - is4.a.b(remittanceNewBaseUI.getContext(), 8)) - is4.a.b(remittanceNewBaseUI.getContext(), 12)) - is4.a.b(remittanceNewBaseUI.getContext(), 16));
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$5 */
    class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            remittanceNewBaseUI.T = remittanceNewBaseUI.E.getWidth();
            remittanceNewBaseUI.G.setVisibility(8);
            int i16 = remittanceNewBaseUI.T;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$50 */
    /* loaded from: classes4.dex */
    class AnonymousClass50 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ kv f148228d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass50(kv kvVar) {
            super(false);
            kvVar = kvVar;
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            kv kvVar = kvVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " click option item:%s, url:%s", kvVar.f403475e, kvVar.f403477g);
            com.tencent.mm.wallet_core.ui.r1.Y(RemittanceNewBaseUI.this.getContext(), kvVar.f403477g, false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$6 */
    class AnonymousClass6 implements z95.k0 {
        public AnonymousClass6() {
        }

        @Override // z95.k0
        public void a(CharSequence charSequence) {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            int i16 = remittanceNewBaseUI.S;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "mAmountRemindBit == 0", null);
                remittanceNewBaseUI.G.setVisibility(8);
                return;
            }
            long jLongValue = new Double(com.tencent.mm.sdk.platformtools.x8.F(charSequence.toString(), 0.0d)).longValue();
            int i17 = 0;
            int i18 = 0;
            while (jLongValue != 0) {
                int i19 = (int) (jLongValue % 10);
                jLongValue /= 10;
                i17++;
                i18 = i19;
            }
            if (i17 < remittanceNewBaseUI.S) {
                remittanceNewBaseUI.G.setVisibility(8);
                return;
            }
            int iK = remittanceNewBaseUI.f148142r.k(charSequence, remittanceNewBaseUI.T, i18);
            if (iK == 0) {
                remittanceNewBaseUI.G.setVisibility(8);
                return;
            }
            remittanceNewBaseUI.G.setVisibility(0);
            remittanceNewBaseUI.F.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceNewBaseUI.E.getLayoutParams();
            layoutParams.leftMargin = iK;
            remittanceNewBaseUI.E.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$7 */
    class AnonymousClass7 implements DialogInterface.OnClickListener {
        public AnonymousClass7(RemittanceNewBaseUI remittanceNewBaseUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$8 */
    /* loaded from: classes6.dex */
    class AnonymousClass8 implements View.OnTouchListener {
        public AnonymousClass8() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            RemittanceNewBaseUI.this.handleKeyboardTouchEvent(motionEvent);
            ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$9 */
    /* loaded from: classes6.dex */
    class AnonymousClass9 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass9() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
            com.tencent.mm.wallet_core.ui.r1.Y(remittanceNewBaseUI.getContext(), remittanceNewBaseUI.P, false);
            return false;
        }
    }

    public static class PayCheckStrut {

        /* renamed from: a */
        public final String f148233a;

        /* renamed from: b */
        public String f148234b;

        /* renamed from: c */
        public final String f148235c;

        /* renamed from: d */
        public final String f148236d;

        /* renamed from: e */
        public final int f148237e;

        /* renamed from: f */
        public final String f148238f;

        /* renamed from: g */
        public String f148239g;

        /* renamed from: h */
        public final String f148240h;

        /* renamed from: i */
        public final long f148241i;

        public PayCheckStrut(String str, String str2, String str3, String str4, int i16, String str5, String str6, String str7, long j16) {
            this.f148233a = str;
            this.f148234b = str2;
            this.f148235c = str3;
            this.f148236d = str4;
            this.f148237e = i16;
            this.f148238f = str5;
            this.f148239g = str6;
            this.f148240h = str7;
            this.f148241i = j16;
        }
    }

    public RemittanceNewBaseUI() {
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 270);
        this.f148121e = null;
        this.f148136o = -1;
        this.H = "";
        this.I = "";
        this.N = null;
        this.P = null;
        this.S = 4;
        this.Y = "";
        this.f148138p0 = new HashMap();
        this.f148133l1 = false;
        this.f148139p1 = false;
        this.f148147t1 = false;
        this.A1 = false;
        this.B1 = "";
        this.C1 = "";
        this.D1 = 0;
        this.E1 = 2;
        this.F1 = true;
        this.T1 = false;
        this.U1 = false;
        this.V1 = 0;
        this.W1 = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                if (remittanceNewBaseUI.V1 == 2 && remittanceNewBaseUI.isHandleAutoShowNormalStWcKb()) {
                    remittanceNewBaseUI.showNormalStWcKb();
                }
            }
        };
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.X1 = new IListener<WalletErrorCodeDialogClickEvent>(b0Var) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.21
            public AnonymousClass21(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -260010650;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                WalletErrorCodeDialogClickEvent walletErrorCodeDialogClickEvent = (WalletErrorCodeDialogClickEvent) iEvent;
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                if (remittanceNewBaseUI.A1) {
                    com.tencent.mm.plugin.remittance.model.o1 o1Var = remittanceNewBaseUI.f148143r1;
                    if (o1Var != null && com.tencent.mm.sdk.platformtools.x8.D0(o1Var.getReqResp().getUri(), walletErrorCodeDialogClickEvent.f52295g.f212894a)) {
                        if (remittanceNewBaseUI.f148143r1.f147614r.f410208n == 1) {
                            remittanceNewBaseUI.finish();
                        }
                    }
                } else {
                    com.tencent.mm.plugin.remittance.model.q0 q0Var = remittanceNewBaseUI.f148141q1;
                    if (q0Var != null && com.tencent.mm.sdk.platformtools.x8.D0(q0Var.getUri(), walletErrorCodeDialogClickEvent.f52295g.f212894a)) {
                        if (remittanceNewBaseUI.f148141q1.T == 1) {
                            remittanceNewBaseUI.finish();
                        }
                    }
                }
                return false;
            }
        };
        this.Y1 = false;
        this.Z1 = false;
        this.f148117a2 = false;
        this.f148118b2 = false;
        this.f148119c2 = new IListener<RemittanceLargeMoneyPayEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.27
            public AnonymousClass27(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -84556123;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                sq sqVar;
                RemittanceLargeMoneyPayEvent remittanceLargeMoneyPayEvent = (RemittanceLargeMoneyPayEvent) iEvent;
                if (remittanceLargeMoneyPayEvent == null || (sqVar = remittanceLargeMoneyPayEvent.f52023g) == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "event == null || event.data == null", null);
                    return false;
                }
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "LargeMoney callback\uff0cmPlaceOrderAttach\uff1a%s event:%s", remittanceNewBaseUI.f148158y0, sqVar.f214119a);
                if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.f148158y0)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "carsonhe mPlaceOrderAttach is null ", null);
                    return false;
                }
                if (!remittanceNewBaseUI.f148158y0.equals(sqVar.f214119a)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "mPlaceOrderAttach not equals ", null);
                    return false;
                }
                remittanceNewBaseUI.f148123f = sqVar.f214120b;
                remittanceNewBaseUI.Q6(remittanceNewBaseUI.f148158y0);
                remittanceNewBaseUI.f148119c2.dead();
                return false;
            }
        };
        this.f148120d2 = null;
        this.f148122e2 = new IListener<F2fDynamicStartPayEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.38
            public AnonymousClass38(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1113934945;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                F2fDynamicStartPayEvent f2fDynamicStartPayEvent = (F2fDynamicStartPayEvent) iEvent;
                if (f2fDynamicStartPayEvent.f51570g.f212915c == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 4, 1);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 5, 1);
                }
                dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
                String str = g9Var.f212913a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "receive dynamic req: %s, %s", Integer.valueOf(g9Var.f212915c), str);
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                if (remittanceNewBaseUI.f148135n == 33) {
                    String str2 = remittanceNewBaseUI.H;
                    int i16 = remittanceNewBaseUI.f148136o;
                    remittanceNewBaseUI.getClass();
                    remittanceNewBaseUI.S6(str2, i16, null, null, remittanceNewBaseUI.I, remittanceNewBaseUI.f148116J, str, f2fDynamicStartPayEvent);
                    return false;
                }
                String str3 = remittanceNewBaseUI.H;
                int i17 = remittanceNewBaseUI.f148136o;
                remittanceNewBaseUI.getClass();
                remittanceNewBaseUI.S6(str3, i17, null, null, remittanceNewBaseUI.I, null, str, f2fDynamicStartPayEvent);
                return false;
            }
        };
        this.f148124f2 = 0;
        this.f148126g2 = 0.0d;
        this.f148128h2 = "";
        this.f148130i2 = "";
        this.f148131j2 = "";
        this.f148132k2 = new IListener<F2fPayCheckEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.42
            public AnonymousClass42(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1822922800;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                F2fPayCheckEvent f2fPayCheckEvent = (F2fPayCheckEvent) iEvent;
                dl.i9 i9Var = f2fPayCheckEvent.f51572g;
                String str = i9Var.f213133a;
                boolean z16 = i9Var.f213135c;
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.RemittanceNewBaseUI", "F2fPayCheckEvent is from kinda", null);
                    remittanceNewBaseUI.f148139p1 = false;
                    com.tencent.mm.sdk.platformtools.x3.i(remittanceNewBaseUI.W1, 300L);
                    dl.i9 i9Var2 = f2fPayCheckEvent.f51572g;
                    int i16 = i9Var2.f213136d;
                    boolean z17 = true;
                    if (i16 == 1) {
                        remittanceNewBaseUI.P6(str, i9Var2.f213134b);
                        if (i9Var2.f213137e != remittanceNewBaseUI.getContext().hashCode()) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceNewBaseUI", "callback to wrong page: %s, %s", Integer.valueOf(i9Var2.f213137e), Integer.valueOf(remittanceNewBaseUI.getContext().hashCode()));
                        } else if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.X)) {
                            rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148127h, "");
                        } else {
                            rk3.p.da().ga().d(remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.X, remittanceNewBaseUI.f148127h);
                        }
                        if (remittanceNewBaseUI.f148156x1 > 0) {
                            if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.X)) {
                                com.tencent.mm.plugin.remittance.model.h.f147537b.a(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                            } else {
                                com.tencent.mm.plugin.remittance.model.h.f147537b.a(remittanceNewBaseUI.X, remittanceNewBaseUI.f148156x1, remittanceNewBaseUI.f148159y1, remittanceNewBaseUI.f148155x0, remittanceNewBaseUI.f148161z1);
                            }
                        }
                    } else if (i16 == 2) {
                        int i17 = remittanceNewBaseUI.f148134m;
                        if (i17 != 2 && i17 != 5) {
                            z17 = false;
                        }
                        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.f148127h) || z17) {
                            remittanceNewBaseUI.finish();
                        } else {
                            Intent intent = new Intent();
                            intent.putExtra("Chat_User", remittanceNewBaseUI.f148127h);
                            intent.putExtra("finish_direct", false);
                            oq4.l.u(remittanceNewBaseUI, ".ui.chatting.ChattingUI", intent, null);
                        }
                    }
                } else {
                    String str2 = i9Var.f213134b;
                    int i18 = RemittanceNewBaseUI.f148115l2;
                    remittanceNewBaseUI.P6(str, str2);
                }
                return false;
            }
        };
    }

    public static void N6(RemittanceNewBaseUI remittanceNewBaseUI) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceNewBaseUI.H)) {
            remittanceNewBaseUI.f148150v.setVisibility(8);
            if (remittanceNewBaseUI.f148134m == 1) {
                remittanceNewBaseUI.d7(remittanceNewBaseUI.getString(R.string.hyd));
            } else {
                remittanceNewBaseUI.d7(remittanceNewBaseUI.getString(R.string.hyc));
            }
            remittanceNewBaseUI.f148152w.setVisibility(0);
            return;
        }
        String string = remittanceNewBaseUI.getString(R.string.i05);
        String string2 = remittanceNewBaseUI.getString(R.string.b9z, remittanceNewBaseUI.H, string);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(remittanceNewBaseUI, string2);
        com.tencent.mm.wallet_core.ui.r1.y0(remittanceNewBaseUI.f148150v, spannableStringI.toString(), spannableStringI.length() - string.length(), spannableStringI.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new com.tencent.mm.wallet_core.ui.z() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.10
            public AnonymousClass10() {
            }

            @Override // com.tencent.mm.wallet_core.ui.z
            public void onClick(View view) {
                RemittanceNewBaseUI.O6(RemittanceNewBaseUI.this);
            }
        }, true), remittanceNewBaseUI.getContext());
        remittanceNewBaseUI.f148152w.setVisibility(8);
        remittanceNewBaseUI.f148150v.setVisibility(0);
    }

    public static void O6(RemittanceNewBaseUI remittanceNewBaseUI) {
        remittanceNewBaseUI.showCircleStWcKb();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(12689, 9, 1);
        int i16 = remittanceNewBaseUI.f148134m;
        if (i16 == 1 || i16 == 6) {
            String string = remittanceNewBaseUI.getString(R.string.hyd);
            String string2 = remittanceNewBaseUI.getString(R.string.hz8);
            g0Var.c(14074, 1);
            xf4.l.b(remittanceNewBaseUI, string, remittanceNewBaseUI.H, string2, true, 20, new tw4.a1() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.44
                public AnonymousClass44() {
                }

                @Override // tw4.a1
                public boolean onFinish(CharSequence charSequence) {
                    boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString());
                    RemittanceNewBaseUI remittanceNewBaseUI2 = RemittanceNewBaseUI.this;
                    if (zK0) {
                        remittanceNewBaseUI2.H = null;
                    } else {
                        remittanceNewBaseUI2.H = charSequence.toString();
                    }
                    RemittanceNewBaseUI.N6(remittanceNewBaseUI2);
                    return true;
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.45

                /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI$45$1 */
                class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        RemittanceNewBaseUI.this.hideVKB();
                    }
                }

                public AnonymousClass45() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i162) {
                    com.tencent.mm.sdk.platformtools.x3.i(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.45.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            RemittanceNewBaseUI.this.hideVKB();
                        }
                    }, 500L);
                }
            });
            return;
        }
        if (remittanceNewBaseUI.f148153w1 == null) {
            remittanceNewBaseUI.f148153w1 = new RemittanceRemarkInputHalfPage(remittanceNewBaseUI, 60, remittanceNewBaseUI.Y, f7.f148410d);
        }
        remittanceNewBaseUI.f148153w1.a(remittanceNewBaseUI.H, remittanceNewBaseUI.getString(R.string.i0x), new g7() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.46
            public AnonymousClass46() {
            }

            @Override // com.tencent.mm.plugin.remittance.ui.g7
            public void onResult(boolean z16, String str, String str2) {
                RemittanceNewBaseUI remittanceNewBaseUI2 = RemittanceNewBaseUI.this;
                if (!z16) {
                    remittanceNewBaseUI2.H = str;
                    remittanceNewBaseUI2.I += str2;
                    RemittanceNewBaseUI.N6(remittanceNewBaseUI2);
                }
                remittanceNewBaseUI2.f148142r.p();
                remittanceNewBaseUI2.showNormalStWcKb();
            }
        });
    }

    public final void P6(String str, String str2) {
        Map map = this.f148138p0;
        PayCheckStrut payCheckStrut = (PayCheckStrut) ((HashMap) map).get(str);
        ((HashMap) map).size();
        if (payCheckStrut == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "no data for: %s", str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "pay check: %d", Integer.valueOf(this.f148135n));
            if (com.tencent.mm.sdk.platformtools.x8.K0(payCheckStrut.f148239g)) {
                payCheckStrut.f148239g = str2;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(payCheckStrut.f148234b)) {
                payCheckStrut.f148234b = str2;
            }
            if (this.f148135n != 31) {
                rg0.j1.d().g(new com.tencent.mm.plugin.remittance.model.w(payCheckStrut.f148233a, payCheckStrut.f148234b, payCheckStrut.f148235c, payCheckStrut.f148236d, payCheckStrut.f148237e));
            } else if (this.A1) {
                rg0.j1.d().g(new com.tencent.mm.plugin.remittance.model.n1(payCheckStrut.f148234b, this.X));
            } else {
                rg0.j1.d().g(new com.tencent.mm.plugin.remittance.model.k0(str, payCheckStrut.f148238f, payCheckStrut.f148239g, payCheckStrut.f148240h, payCheckStrut.f148241i, payCheckStrut.f148235c));
            }
        }
        ((HashMap) map).clear();
    }

    public void Q6(String str) {
        if (this.f148135n == 33) {
            if (this.A1) {
                return;
            }
            T6(this.H, this.f148136o, null, null, this.I, this.f148116J, "", null, str);
        } else if (this.A1) {
            V6(this.H, this.I);
        } else {
            T6(this.H, this.f148136o, null, null, this.I, null, "", null, str);
        }
    }

    public abstract void R6();

    public abstract void S6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent);

    public abstract void T6(String str, int i16, String str2, String str3, String str4, String str5, String str6, F2fDynamicStartPayEvent f2fDynamicStartPayEvent, String str7);

    @Override // rt.e0
    public void U(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onGet", null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if ((str == null ? "" : str).length() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", "notifyChanged: user = " + str, null);
        } else if (str.equals(this.f148127h)) {
            n7();
        }
    }

    public abstract void U6();

    public abstract void V6(String str, String str2);

    public Context W6() {
        g2.b();
        Context context = (Context) f2.f148391a.f148418a.get();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceControlLogic", "getContext() == null", null);
            context = null;
        }
        return context != null ? context : this;
    }

    public final String X6(String str, String str2, boolean z16) {
        String strI0;
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        if (!z16 || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.F0())) {
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(str);
            strI0 = e2VarG0 != null ? e2VarG0.I0(d3VarN.h1()) : null;
        } else {
            strI0 = d3VarN.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.F0();
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strI0)) {
            strI0 = d3VarN.k2();
        }
        return com.tencent.mm.sdk.platformtools.x8.K0(strI0) ? d3VarN.h1() : strI0;
    }

    public final boolean Y6(com.tencent.mm.plugin.remittance.model.o1 o1Var) {
        if (com.tencent.mm.plugin.wallet_core.utils.k0.e(o1Var.f147614r.f410203f)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "should intercept", null);
            new com.tencent.mm.plugin.wallet_core.utils.k0(this).c(o1Var.f147614r.f410203f, new com.tencent.mm.plugin.wallet_core.utils.j0() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.22

                /* renamed from: a */
                public final /* synthetic */ com.tencent.mm.plugin.remittance.model.o1 f148178a;

                public AnonymousClass22(com.tencent.mm.plugin.remittance.model.o1 o1Var2) {
                    o1Var = o1Var2;
                }

                @Override // com.tencent.mm.plugin.wallet_core.utils.j0
                public void a(kt3 kt3Var) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "click intercept button %s %s", Integer.valueOf(kt3Var.f403434e), kt3Var.f403433d);
                    int i16 = kt3Var.f403434e;
                    com.tencent.mm.plugin.remittance.model.o1 o1Var2 = o1Var;
                    RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                    if (i16 == 0) {
                        String str = o1Var2.f147614r.f410205h;
                        int i17 = RemittanceNewBaseUI.f148115l2;
                        remittanceNewBaseUI.b7(2, 2, str);
                    } else {
                        if (i16 == 1) {
                            String str2 = o1Var2.f147614r.f410205h;
                            int i18 = RemittanceNewBaseUI.f148115l2;
                            remittanceNewBaseUI.b7(2, 2, str2);
                            remittanceNewBaseUI.finish();
                            return;
                        }
                        if (i16 == 2) {
                            String str3 = o1Var2.f147614r.f410205h;
                            int i19 = RemittanceNewBaseUI.f148115l2;
                            remittanceNewBaseUI.b7(2, 3, str3);
                            if (((WalletBaseUI) remittanceNewBaseUI).mKindaEnable) {
                                remittanceNewBaseUI.showLoading();
                            }
                            remittanceNewBaseUI.l7(o1Var2);
                        }
                    }
                }
            });
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(o1Var2.f147614r.f410206i)) {
            return false;
        }
        String strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(this.f148127h), 10);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.M)) {
            strK = getString(R.string.hyz, strK, this.M);
        }
        String str = strK;
        sv svVar = o1Var2.f147614r;
        j7(svVar.f410207m, svVar.f410206i, str, o1Var2.f147615s + "", null, o1Var2);
        return true;
    }

    public final void Z6(boolean z16, Intent intent) {
        if (z16) {
            if (this.f148133l1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 3, 1);
            }
            String stringExtra = intent.getStringExtra("key_trans_id");
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f148155x0)) {
                this.f148155x0 = stringExtra;
            }
            int i16 = this.f148135n;
            if (i16 != 33 && i16 != 32) {
                com.tencent.mm.plugin.remittance.model.u1.a(this.f148127h);
            }
            if (this.f148134m == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 17, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 8, 1);
            }
            finish();
        } else if (com.tencent.mm.wallet_core.model.b2.b(intent)) {
            finish();
            return;
        } else {
            if (com.tencent.mm.wallet_core.model.b2.c(intent)) {
                return;
            }
            if (this.f148134m == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 16, 1);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 7, 1);
            }
        }
        int i17 = this.f148136o;
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 0) {
            if (z16) {
                this.f148124f2 = 1;
            } else {
                if (intent == null) {
                    return;
                }
                this.f148124f2 = intent.getIntExtra("key_pay_reslut_type", 3);
                this.f148126g2 = this.f148123f;
                this.f148128h2 = this.H;
                this.f148130i2 = this.I;
                this.f148131j2 = this.f148155x0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "savePayInfoInReRemittanceUI() mLastPayResult:%s mlastTotalFee:%s mLastDesc:%s mLastAddress:%s mLastTransferId:%s", Integer.valueOf(this.f148124f2), Double.valueOf(this.f148126g2), this.f148128h2, this.f148130i2, this.f148131j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x0425  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a7() {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.a7():void");
    }

    public final void b7(int i16, int i17, String str) {
        WCPayLargeAmountTransferReportStruct wCPayLargeAmountTransferReportStruct = new WCPayLargeAmountTransferReportStruct();
        this.f148145s1 = wCPayLargeAmountTransferReportStruct;
        wCPayLargeAmountTransferReportStruct.f59177d = i16;
        wCPayLargeAmountTransferReportStruct.f59178e = i17;
        wCPayLargeAmountTransferReportStruct.f59179f = wCPayLargeAmountTransferReportStruct.b("OrderId", str, true);
        this.f148145s1.k();
    }

    public final void c7(String str) {
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", "msgxml is null", null);
            return;
        }
        String strDecode = URLDecoder.decode(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "helios:" + strDecode, null);
        String str2 = (String) da.c(strDecode, "msg", null).get(".msg.appmsg.wcpayinfo.transferid");
        if (TextUtils.isEmpty(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceNewBaseUI", "paymsgid count't be null in appmsg", null);
            return;
        }
        com.tencent.mm.plugin.remittance.model.t1 t1VarGa = rk3.p.da().ga();
        t1VarGa.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(strDecode)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceLocalMsgMgr", "saveMsgContent param error", null);
        } else {
            t1VarGa.f147715b.put(str2, strDecode);
        }
    }

    public final void d7(String str) {
        com.tencent.mm.wallet_core.ui.r1.y0(this.f148152w, str, 0, str.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new com.tencent.mm.wallet_core.ui.z() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.43
            public AnonymousClass43() {
            }

            @Override // com.tencent.mm.wallet_core.ui.z
            public void onClick(View view) {
                RemittanceNewBaseUI.O6(RemittanceNewBaseUI.this);
            }
        }, true), getContext());
    }

    public final boolean e7(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        rf4.a aVar = q0Var.f147673z;
        if (aVar == null || !aVar.a()) {
            return false;
        }
        this.f148118b2 = true;
        Context contextW6 = W6();
        rf4.a aVar2 = q0Var.f147673z;
        tw4.e1.z(contextW6, aVar2.f344966a, "", aVar2.f344968c, aVar2.f344967b, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.23

            /* renamed from: d */
            public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148180d;

            public AnonymousClass23(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                q0Var = q0Var2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                com.tencent.mm.plugin.remittance.model.q0 q0Var2 = q0Var;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "goto h5: %s", q0Var2.f147673z.f344969d);
                com.tencent.mm.wallet_core.ui.r1.Y(RemittanceNewBaseUI.this.getContext(), q0Var2.f147673z.f344969d, false);
            }
        }, new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.24
            public AnonymousClass24(RemittanceNewBaseUI this) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
            }
        });
        return true;
    }

    public final Boolean f7(com.tencent.mm.plugin.remittance.model.q0 q0Var) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "showAmountReInputPage", null);
        if (q0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "scene == null", null);
            return Boolean.FALSE;
        }
        if (q0Var.f147657g == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "scene.amountReInputPageInfo == null", null);
            return Boolean.FALSE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "goto large moneny ui", null);
        hideLoading();
        this.f148119c2.alive();
        Intent intent = new Intent();
        String strF0 = com.tencent.mm.wallet_core.ui.r1.F0(com.tencent.mm.wallet_core.ui.r1.z(this.f148127h), 10);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.M)) {
            strF0 = getString(R.string.hyz, strF0, this.M);
        }
        intent.putExtra("key_amount_remind_bit", this.S);
        intent.putExtra("key_title", q0Var.f147657g.f147612a);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f147657g.f147613b) && !com.tencent.mm.sdk.platformtools.x8.K0(strF0)) {
            intent.putExtra("key_desc", q0Var.f147657g.f147613b.replace("${receiver_name}", strF0));
        }
        intent.putExtra("key_display_name", strF0);
        intent.putExtra("key_place_attach", this.f148158y0);
        intent.setClass(this, WalletPayUBalanceResultUI.class);
        startActivityForResult(intent, 7);
        return Boolean.TRUE;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        g2.b();
        f2.f148391a.a(0);
        super.finish();
    }

    @Override // v95.v
    public void g4(float f16) {
    }

    public void g7(MMActivity mMActivity, String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            str = mMActivity.getString(R.string.l0g);
        }
        tw4.e1.F(mMActivity, str, null, false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.20

            /* renamed from: d */
            public final /* synthetic */ boolean f148175d;

            public AnonymousClass20(boolean z162) {
                z = z162;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                dialogInterface.dismiss();
                if (z) {
                    RemittanceNewBaseUI.this.finish();
                }
            }
        });
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ced;
    }

    public abstract void h7();

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public void hideLoading() {
        super.hideLoading();
        g2.b();
        g2 g2Var = f2.f148391a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceControlLogic", "hideProgress()", null);
        Context context = (Context) g2Var.f148418a.get();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceControlLogic", "getContext() == null", null);
        } else if (!(context instanceof RemittanceUI) && (context instanceof WalletBaseUI)) {
            ((WalletBaseUI) context).hideProgress();
        }
    }

    public final boolean i7(com.tencent.mm.plugin.remittance.model.q0 q0Var) {
        boolean zE7;
        boolean z16 = false;
        if (this.Y1 || com.tencent.mm.sdk.platformtools.x8.K0(q0Var.f147659i)) {
            zE7 = false;
        } else {
            this.Y1 = true;
            b7(2, 1, q0Var.D);
            tw4.e1.z(W6(), q0Var.f147659i, "", getString(R.string.hz5), getString(R.string.i04), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.25

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148182d;

                public AnonymousClass25(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                    q0Var = q0Var2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
                    com.tencent.mm.plugin.remittance.model.q0 q0Var2 = q0Var;
                    String str = q0Var2.D;
                    int i17 = RemittanceNewBaseUI.f148115l2;
                    RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                    remittanceNewBaseUI.b7(2, 3, str);
                    if (remittanceNewBaseUI.i7(q0Var2)) {
                        return;
                    }
                    if (remittanceNewBaseUI.f7(q0Var2).booleanValue()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "showAmountReInputPage success", null);
                    } else {
                        remittanceNewBaseUI.showLoading();
                        remittanceNewBaseUI.m7(q0Var2.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var2);
                    }
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.26

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148184d;

                public AnonymousClass26(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                    q0Var = q0Var2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
                    String str = q0Var.D;
                    int i17 = RemittanceNewBaseUI.f148115l2;
                    RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                    remittanceNewBaseUI.b7(2, 2, str);
                    int i18 = remittanceNewBaseUI.f148134m;
                    if (i18 == 1 || i18 == 6) {
                        com.tencent.mm.plugin.remittance.model.l0 l0Var = new com.tencent.mm.plugin.remittance.model.l0(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148137p);
                        l0Var.setProcessName("RemittanceProcess");
                        remittanceNewBaseUI.doSceneProgress(l0Var);
                        remittanceNewBaseUI.finish();
                        return;
                    }
                    if (i18 == 2 || i18 == 5) {
                        remittanceNewBaseUI.finish();
                        return;
                    }
                    Intent intent = new Intent();
                    intent.putExtra("recent_remittance_contact_list", com.tencent.mm.plugin.remittance.model.u1.b());
                    intent.setClass(remittanceNewBaseUI.getContext(), SelectRemittanceContactUI.class);
                    remittanceNewBaseUI.startActivityForResult(intent, 2);
                }
            });
            zE7 = true;
        }
        if (!zE7 && !this.Z1) {
            if (q0Var2.f147655e > 0) {
                this.Z1 = true;
                if (q0Var2.f147656f != null) {
                    k7(W6(), com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.f147656f.f147642a) ? getString(R.string.i0z, Integer.valueOf(q0Var2.f147655e)) : q0Var2.f147656f.f147642a, getString(R.string.i1b), getString(R.string.hz5), com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.f147656f.f147643b) ? getString(R.string.i0o) : q0Var2.f147656f.f147643b, new com.tencent.mm.ui.widget.dialog.l3() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.28

                        /* renamed from: a */
                        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148187a;

                        public AnonymousClass28(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                            q0Var = q0Var2;
                        }

                        @Override // com.tencent.mm.ui.widget.dialog.l3
                        public void a() throws ClassNotFoundException {
                            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
                            if (o3Var != null) {
                                o3Var.z();
                                remittanceNewBaseUI.f148151v1 = null;
                            }
                            com.tencent.mm.plugin.remittance.model.q0 q0Var2 = q0Var;
                            if (remittanceNewBaseUI.i7(q0Var2)) {
                                return;
                            }
                            if (((WalletBaseUI) remittanceNewBaseUI).mKindaEnable) {
                                remittanceNewBaseUI.showLoading();
                            }
                            remittanceNewBaseUI.m7(q0Var2.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var2);
                        }
                    }, new com.tencent.mm.ui.widget.dialog.l3() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.29

                        /* renamed from: a */
                        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148189a;

                        public AnonymousClass29(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                            q0Var = q0Var2;
                        }

                        @Override // com.tencent.mm.ui.widget.dialog.l3
                        public void a() {
                            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
                            if (o3Var != null) {
                                o3Var.z();
                                remittanceNewBaseUI.f148151v1 = null;
                            }
                            com.tencent.mm.plugin.remittance.model.q0 q0Var2 = q0Var;
                            if (com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.f147656f.f147644c)) {
                                com.tencent.mm.wallet_core.a.k(remittanceNewBaseUI, "order", "ShowOrdersInfoProcess", null, null);
                                return;
                            }
                            dr.c0 c0Var = (dr.c0) bv4.n0.c(dr.c0.class);
                            String str = q0Var2.f147656f.f147644c;
                            ((cr.a) c0Var).getClass();
                            c01.b.c(remittanceNewBaseUI, str, 5, true);
                        }
                    });
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "scene.zaituMessage == null", null);
                    k7(W6(), getString(R.string.i0z, Integer.valueOf(q0Var2.f147655e)), getString(R.string.i1b), getString(R.string.hz5), getString(R.string.i0o), new com.tencent.mm.ui.widget.dialog.l3() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.30

                        /* renamed from: a */
                        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148192a;

                        public AnonymousClass30(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                            q0Var = q0Var2;
                        }

                        @Override // com.tencent.mm.ui.widget.dialog.l3
                        public void a() throws ClassNotFoundException {
                            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
                            if (o3Var != null) {
                                o3Var.z();
                                remittanceNewBaseUI.f148151v1 = null;
                            }
                            com.tencent.mm.plugin.remittance.model.q0 q0Var2 = q0Var;
                            if (remittanceNewBaseUI.i7(q0Var2)) {
                                return;
                            }
                            remittanceNewBaseUI.showLoading();
                            remittanceNewBaseUI.m7(q0Var2.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var2);
                        }
                    }, new com.tencent.mm.ui.widget.dialog.l3() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.31
                        public AnonymousClass31() {
                        }

                        @Override // com.tencent.mm.ui.widget.dialog.l3
                        public void a() {
                            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                            com.tencent.mm.ui.widget.dialog.o3 o3Var = remittanceNewBaseUI.f148151v1;
                            if (o3Var != null) {
                                o3Var.z();
                                remittanceNewBaseUI.f148151v1 = null;
                            }
                            com.tencent.mm.wallet_core.a.k(remittanceNewBaseUI, "order", "ShowOrdersInfoProcess", null, null);
                        }
                    });
                }
                zE7 = true;
            } else {
                zE7 = false;
            }
        }
        if (!zE7 && !this.f148117a2) {
            if (q0Var2.f147663p) {
                this.f148117a2 = true;
                a2.d(W6(), this.f148134m, this.f148123f, q0Var2.f147665r / 100.0d, null, q0Var2.f147664q / 100.0d, q0Var2.f147661n / 100.0d, q0Var2.f147662o, new View.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.33

                    /* renamed from: d */
                    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148196d;

                    public AnonymousClass33(com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                        q0Var = q0Var2;
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) throws ClassNotFoundException {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                        remittanceNewBaseUI.showLoading();
                        com.tencent.mm.plugin.remittance.model.q0 q0Var2 = q0Var;
                        remittanceNewBaseUI.m7(q0Var2.f147654d, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var2);
                        if (remittanceNewBaseUI.f148134m == 1) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 12, 1);
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12689, 3, 1);
                        }
                        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$33", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
                z16 = true;
            }
            zE7 = z16;
        }
        if (!zE7 && !this.f148118b2) {
            zE7 = e7(q0Var2);
        }
        if (zE7 || com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.B) || com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.C)) {
            return zE7;
        }
        String strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(this.f148127h), 10);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.M)) {
            strK = getString(R.string.hyz, strK, this.M);
        }
        j7(q0Var2.f147654d, q0Var2.C, strK, q0Var2.B, q0Var2, null);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        hideActionbarLine();
        int i16 = this.f148135n;
        if (i16 == 33 || i16 == 32) {
            setMMTitle(R.string.hys);
        } else {
            setMMTitle("");
        }
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.2
            public AnonymousClass2() {
            }

            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                int i162 = remittanceNewBaseUI.f148134m;
                if (i162 == 1 || i162 == 6) {
                    com.tencent.mm.plugin.remittance.model.l0 l0Var = new com.tencent.mm.plugin.remittance.model.l0(remittanceNewBaseUI.f148127h, remittanceNewBaseUI.f148137p);
                    l0Var.setProcessName("RemittanceProcess");
                    remittanceNewBaseUI.doSceneProgress(l0Var);
                    remittanceNewBaseUI.finish();
                } else if (i162 == 2 || i162 == 5) {
                    remittanceNewBaseUI.finish();
                } else {
                    Intent intent = new Intent();
                    intent.putExtra("recent_remittance_contact_list", com.tencent.mm.plugin.remittance.model.u1.b());
                    intent.setClass(remittanceNewBaseUI.getContext(), SelectRemittanceContactUI.class);
                    remittanceNewBaseUI.startActivityForResult(intent, 2);
                }
                return true;
            }
        });
        this.mKeyboard = (MyKeyboardWindow) findViewById(R.id.tenpay_num_keyboard);
        this.mKBLayout = findViewById(R.id.o1v);
        this.A = (ScrollView) findViewById(R.id.root_view);
        this.f148144s = (ImageView) findViewById(R.id.lwn);
        this.f148146t = (TextView) findViewById(R.id.lwo);
        TextView textView = (TextView) findViewById(R.id.lwp);
        this.f148148u = textView;
        textView.setVisibility(8);
        this.C = (LinearLayout) findViewById(R.id.lw0);
        this.B = (LinearLayout) findViewById(R.id.lw5);
        this.f148157y = (TextView) findViewById(R.id.lw3);
        this.f148160z = (TextView) findViewById(R.id.lw4);
        this.f148154x = (TextView) findViewById(R.id.lw2);
        this.L1 = (TextView) findViewById(R.id.lx6);
        this.M1 = (LinearLayout) findViewById(R.id.gyr);
        this.N1 = (LinearLayout) findViewById(R.id.osa);
        TextView textView2 = (TextView) findViewById(R.id.osf);
        this.O1 = textView2;
        com.tencent.mm.wallet_core.ui.r1.d(textView2);
        this.P1 = (TextView) findViewById(R.id.ose);
        this.Q1 = (TextView) findViewById(R.id.osd);
        this.R1 = (ProgressBar) findViewById(R.id.osc);
        this.S1 = (TextView) findViewById(R.id.osb);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lwf);
        this.G1 = linearLayout;
        this.H1 = (LinearLayout) linearLayout.findViewById(R.id.lx9);
        this.I1 = (TextView) this.G1.findViewById(R.id.lxb);
        this.J1 = (CdnImageView) this.G1.findViewById(R.id.lx_);
        this.K1 = (CdnImageView) this.G1.findViewById(R.id.lxa);
        this.L1 = (TextView) findViewById(R.id.lx6);
        a7();
        WalletFormView walletFormView = (WalletFormView) findViewById(R.id.jq4);
        this.f148142r = walletFormView;
        if (this.f148135n == 33) {
            this.f148157y.setText(com.tencent.mm.wallet_core.ui.r1.o(this.f148123f));
            this.f148160z.setText(com.tencent.mm.wallet_core.model.c2.b());
            String stringExtra = getIntent().getStringExtra("desc");
            this.f148116J = stringExtra;
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                this.f148154x.setVisibility(8);
            } else {
                TextView textView3 = this.f148154x;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity context = getContext();
                String str = this.f148116J;
                float textSize = this.f148154x.getTextSize();
                ((w90.e) xVar).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
                this.f148154x.setVisibility(0);
            }
            this.B.setVisibility(0);
            this.C.setVisibility(8);
        } else {
            walletFormView.getTitleTv().setText(String.format(getString(R.string.i09), "\u00a5"));
            this.f148142r.b(new TextWatcher() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.16
                public AnonymousClass16() {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    int i162 = RemittanceNewBaseUI.f148115l2;
                    RemittanceNewBaseUI.this.f148140q.e(true);
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i162, int i17, int i18) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i162, int i17, int i18) {
                }
            });
            this.f148142r.r(7, 2);
            WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
            this.f148140q = wcPayKeyboard;
            wcPayKeyboard.e(true);
            setWPKeyboard(this.f148142r.getContentEt(), true, false);
            this.f148142r.post(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.17
                public AnonymousClass17() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    RemittanceNewBaseUI.this.f148142r.getContentEt().requestFocus();
                }
            });
            setWcKbHeightListener(this);
            this.f148140q.setActionText(getString(R.string.i0n));
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("keyboard_title_key", getString(R.string.i0n));
            ((RelativeLayout.LayoutParams) this.f148140q.getLayoutParams()).addRule(12);
            View viewFindViewById = findViewById(R.id.lwe);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initFeeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initFeeView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.B.setVisibility(8);
            this.C.setVisibility(0);
            setTenpayKBStateListener(new com.tencent.mm.wallet_core.ui.m(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.18
                public AnonymousClass18(RemittanceNewBaseUI this) {
                }

                @Override // com.tencent.mm.wallet_core.ui.m
                public void onVisibleStateChange(boolean z16) {
                }
            });
        }
        ImageView imageView = (ImageView) findViewById(R.id.pck);
        if (oj.C()) {
            View viewFindViewById2 = findViewById(R.id.pcp);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = findViewById(R.id.pcm);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chv);
        } else {
            View viewFindViewById4 = findViewById(R.id.pcp);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById5 = findViewById(R.id.pcm);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chu);
        }
        this.f148142r.getContentEt().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.4

            /* renamed from: d */
            public final /* synthetic */ View.OnClickListener f148211d;

            public AnonymousClass4(RemittanceNewBaseUI this, View.OnClickListener onClickListener) {
                onClickListener = onClickListener;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView4, int i162, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "click enter", null);
                    onClickListener.onClick(null);
                }
                return true;
            }
        });
        this.f148142r.setmContentAbnormalMoneyCheck(true);
        this.f148142r.getContentEt().setTextSize(1, 56.0f);
        this.f148142r.getTitleTv().setTextSize(1, 56.0f);
        this.f148150v = (TextView) findViewById(R.id.lv4);
        this.f148152w = (TextView) findViewById(R.id.lu);
        this.f148150v.setClickable(true);
        this.f148152w.setClickable(true);
        com.tencent.mm.wallet_core.ui.r1.k(this.f148150v, 50);
        com.tencent.mm.wallet_core.ui.r1.k(this.f148152w, 50);
        int i17 = this.f148134m;
        if (i17 == 1 || i17 == 6) {
            d7(getString(R.string.hyd));
        } else {
            d7(getString(R.string.hyc));
        }
        if (!nt0.w1.J()) {
            int i18 = this.f148136o;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i18 == 0) {
                this.G = (RelativeLayout) findViewById(R.id.pcl);
                if (com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK")) {
                    this.E = (RelativeLayout) findViewById(R.id.pcn);
                    this.F = (TextView) findViewById(R.id.pcq);
                    this.E.post(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.5
                        public AnonymousClass5() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                            remittanceNewBaseUI.T = remittanceNewBaseUI.E.getWidth();
                            remittanceNewBaseUI.G.setVisibility(8);
                            int i162 = remittanceNewBaseUI.T;
                        }
                    });
                    this.f148142r.setmWalletFormViewListener(new z95.k0() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.6
                        public AnonymousClass6() {
                        }

                        @Override // z95.k0
                        public void a(CharSequence charSequence) {
                            RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                            int i162 = remittanceNewBaseUI.S;
                            boolean z162 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                            if (i162 == 0) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "mAmountRemindBit == 0", null);
                                remittanceNewBaseUI.G.setVisibility(8);
                                return;
                            }
                            long jLongValue = new Double(com.tencent.mm.sdk.platformtools.x8.F(charSequence.toString(), 0.0d)).longValue();
                            int i172 = 0;
                            int i182 = 0;
                            while (jLongValue != 0) {
                                int i19 = (int) (jLongValue % 10);
                                jLongValue /= 10;
                                i172++;
                                i182 = i19;
                            }
                            if (i172 < remittanceNewBaseUI.S) {
                                remittanceNewBaseUI.G.setVisibility(8);
                                return;
                            }
                            int iK = remittanceNewBaseUI.f148142r.k(charSequence, remittanceNewBaseUI.T, i182);
                            if (iK == 0) {
                                remittanceNewBaseUI.G.setVisibility(8);
                                return;
                            }
                            remittanceNewBaseUI.G.setVisibility(0);
                            remittanceNewBaseUI.F.setText(com.tencent.mm.wallet_core.model.b2.a(i172));
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceNewBaseUI.E.getLayoutParams();
                            layoutParams.leftMargin = iK;
                            remittanceNewBaseUI.E.setLayoutParams(layoutParams);
                        }
                    });
                } else {
                    this.G.setVisibility(8);
                }
            }
        }
        if (this.f148134m == 1) {
            rg0.j1.i();
            if (((String) rg0.j1.u().d().l(327732, "0")).equals("0")) {
                tw4.e1.m(getContext(), R.string.i0b, R.string.i0c, new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.7
                    public AnonymousClass7(RemittanceNewBaseUI this) {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i162) {
                    }
                });
                rg0.j1.i();
                rg0.j1.u().d().w(327732, "1");
                rg0.j1.i();
                rg0.j1.u().d().i(true);
            }
        }
        this.D = (LinearLayout) findViewById(R.id.lwe);
        s7();
        o7();
        p7();
        int i19 = this.f148135n;
        if (i19 == 33 || i19 == 32) {
            return;
        }
        this.A.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.8
            public AnonymousClass8() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(view);
                arrayList6.add(motionEvent);
                Object[] array = arrayList6.toArray();
                arrayList6.clear();
                ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                RemittanceNewBaseUI.this.handleKeyboardTouchEvent(motionEvent);
                ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$8", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return false;
            }
        });
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        return this.mKindaEnable ? !this.f148139p1 && this.f148140q.o() : this.f148140q.o();
    }

    public boolean j7(String str, String str2, String str3, String str4, com.tencent.mm.plugin.remittance.model.q0 q0Var, com.tencent.mm.plugin.remittance.model.o1 o1Var) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.ceh, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.m8a);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.m8_);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.m89);
        textView.setText(str2);
        if (!this.A1) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = textView2.getTextSize();
            ((w90.e) xVar).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str3, textSize));
        } else if (textView2.getWidth() > 0) {
            q7(textView2);
        } else {
            textView2.post(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.39

                /* renamed from: d */
                public final /* synthetic */ TextView f148209d;

                public AnonymousClass39(TextView textView22) {
                    textView = textView22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int i16 = RemittanceNewBaseUI.f148115l2;
                    RemittanceNewBaseUI.this.q7(textView);
                }
            });
        }
        textView3.setText(String.format("%s%.2f", com.tencent.mm.wallet_core.model.c2.b(), Double.valueOf(Double.valueOf(com.tencent.mm.sdk.platformtools.x8.F(str4, 0.0d)).doubleValue() / 100.0d)));
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(W6());
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.A = false;
        f0Var.g(R.string.i1b);
        aVar.L = viewInflate;
        f0Var.f(R.string.hz5);
        f0Var.e(R.string.apj);
        aVar.F = new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.40
            public AnonymousClass40() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23749, 2);
                RemittanceNewBaseUI.this.showNormalStWcKb();
            }
        };
        aVar.E = new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.41

            /* renamed from: d */
            public final /* synthetic */ com.tencent.mm.plugin.remittance.model.o1 f148213d;

            /* renamed from: e */
            public final /* synthetic */ String f148214e;

            /* renamed from: f */
            public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q0 f148215f;

            public AnonymousClass41(com.tencent.mm.plugin.remittance.model.o1 o1Var2, String str5, com.tencent.mm.plugin.remittance.model.q0 q0Var2) {
                o1Var = o1Var2;
                str = str5;
                q0Var = q0Var2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) throws ClassNotFoundException {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23749, 3);
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                remittanceNewBaseUI.showLoading();
                if (remittanceNewBaseUI.A1) {
                    remittanceNewBaseUI.l7(o1Var);
                    return;
                }
                remittanceNewBaseUI.m7(str, remittanceNewBaseUI.f148127h, remittanceNewBaseUI.M, q0Var);
            }
        };
        f0Var.a().show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23749, 1);
        return true;
    }

    public void k7(Context context, String str, String str2, String str3, String str4, com.tencent.mm.ui.widget.dialog.l3 l3Var, com.tencent.mm.ui.widget.dialog.l3 l3Var2) {
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f148151v1;
        if (o3Var != null) {
            o3Var.z();
            this.f148151v1 = null;
        }
        com.tencent.mm.ui.widget.dialog.o3 o3Var2 = new com.tencent.mm.ui.widget.dialog.o3(context, 1, 3);
        this.f148151v1 = o3Var2;
        o3Var2.m(str4, str3);
        com.tencent.mm.ui.widget.dialog.o3 o3Var3 = this.f148151v1;
        o3Var3.D = l3Var2;
        o3Var3.E = l3Var;
        View viewInflate = View.inflate(context, R.layout.cec, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.gwd);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(str2);
        ((WeImageView) viewInflate.findViewById(R.id.gw7)).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.32
            public AnonymousClass32() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                com.tencent.mm.ui.widget.dialog.o3 o3Var4 = RemittanceNewBaseUI.this.f148151v1;
                if (o3Var4 != null) {
                    o3Var4.z();
                }
                ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceNewBaseUI$32", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f148151v1.r(viewInflate);
        View viewInflate2 = View.inflate(context, R.layout.ceb, null);
        TextView textView2 = (TextView) viewInflate2.findViewById(R.id.gw8);
        oj.o0(textView2.getPaint(), 0.8f);
        textView2.setText(str);
        this.f148151v1.j(viewInflate2);
        this.f148151v1.A();
    }

    public void l7(com.tencent.mm.plugin.remittance.model.o1 o1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "startPay prepayId:%s", o1Var.f147614r.f410207m);
        c7(this.K);
        Bundle bundle = new Bundle();
        bundle.putString("prepayId", o1Var.f147614r.f410207m);
        bundle.putInt("payScene", 82);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.X)) {
            bundle.putInt("payChannel", 57);
        } else {
            bundle.putInt("payChannel", 58);
        }
        bundle.putString("payee_enterprise_name", this.B1);
        bundle.putString("payee_salesperson_nickname", com.tencent.mm.wallet_core.ui.r1.z(this.f148127h));
        bundle.putInt("chatType", this.D1);
        bundle.putInt("sendType", this.E1);
        bundle.putString("qrcodeSenderName", getIntent().getStringExtra("qrcode_sender_username"));
        bundle.putString("qrcodeSenderMsgId", getIntent().getStringExtra("msg_svr_id"));
        ((mq4.p) bv4.n0.c(mq4.p.class)).startInWxAppPayUseCase(this, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0336  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7(java.lang.String r19, java.lang.String r20, java.lang.String r21, com.tencent.mm.plugin.remittance.model.q0 r22) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 984
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.m7(java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.plugin.remittance.model.q0):void");
    }

    public final void n7() {
        AnonymousClass14 anonymousClass14 = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.14
            public AnonymousClass14() {
            }

            @Override // java.lang.Runnable
            public void run() {
                rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
                RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                ((com.tencent.mm.feature.avatar.w) zVar).ma(remittanceNewBaseUI.f148144s, remittanceNewBaseUI.f148127h, 0.1f);
            }
        };
        if (com.tencent.mm.sdk.platformtools.x3.e()) {
            anonymousClass14.run();
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new Runnable(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.15

                /* renamed from: d */
                public final /* synthetic */ Runnable f148170d;

                public AnonymousClass15(RemittanceNewBaseUI this, Runnable anonymousClass142) {
                    runnable = anonymousClass142;
                }

                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            });
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needLockPage() {
        int i16 = this.f148135n;
        return i16 == 33 || i16 == 32;
    }

    public abstract void o7();

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "reqcode=" + i16 + ", resultCode=" + i17 + ", username=" + this.f148127h, null);
        g2.b();
        f2.f148391a.c(this);
        if (i16 == 1) {
            Z6(i17 == -1, intent);
        } else if (i16 != 2) {
            if (i16 == 5) {
                Z6(i17 == -1, intent);
            } else if (i16 == 7 && i17 == -1 && intent != null) {
                int intExtra = intent.getIntExtra("key_close_scene", 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "closeScene is: %s", Integer.valueOf(intExtra));
                if (intExtra == 1) {
                    showLoading();
                } else if (intExtra != 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "normal close", null);
                } else {
                    this.f148142r.getContentEt().setText("");
                }
            }
        } else if (i17 != -1 || intent == null) {
            finish();
        } else {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                finish();
            } else {
                this.f148127h = stringExtra;
                a7();
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f148134m = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f148135n = getIntent().getIntExtra("pay_scene", 31);
        int i16 = this.f148134m;
        if (!(i16 == 0 || i16 == 2)) {
            String string = UUID.randomUUID().toString();
            this.f148149u1 = string;
            qe4.b.d(string);
        }
        if (this instanceof RemittanceUI) {
            this.f148136o = 0;
        }
        super.onCreate(bundle);
        addSceneEndListener(NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE);
        addSceneEndListener(2548);
        this.f148121e = ee4.a.d(getIntent());
        this.f148137p = getIntent().getStringExtra("scan_remittance_id");
        this.f148123f = getIntent().getDoubleExtra("fee", 0.0d);
        this.f148127h = getIntent().getStringExtra("receiver_name");
        getIntent().getStringExtra("receiver_nick_name");
        this.M = getIntent().getStringExtra("receiver_true_name");
        this.f148125g = getIntent().getStringExtra("mch_name");
        this.f148129i = getIntent().getStringExtra("mch_info");
        this.L = getIntent().getIntExtra("pay_channel", 0);
        String stringExtra = getIntent().getStringExtra("rcvr_open_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.U = stringExtra;
        this.X = getIntent().getStringExtra("key_group_name");
        this.A1 = com.tencent.mm.storage.d3.d4(this.f148127h);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_TRANSFER_SHOW_ALIAS_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        this.Z = ((Boolean) r2VarD.m(y2Var, bool)).booleanValue();
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.X)) {
            this.L = 11;
            if (this.A1) {
                this.D1 = 2;
            } else {
                this.D1 = 1;
            }
        } else if (nt0.b2.C(this.X)) {
            this.L = 58;
            this.D1 = 4;
        } else {
            this.L = 14;
            this.D1 = 3;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " mUserName:%s mSendType:%s mChatType:%s", this.f148127h, Integer.valueOf(this.E1), Integer.valueOf(this.D1));
        rg0.j1.i();
        long jLongValue = ((Long) rg0.j1.u().d().l(147457, 0L)).longValue();
        if ((16 & jLongValue) != 0) {
            this.R = 1;
        } else if ((jLongValue & 32) != 0) {
            this.R = 2;
        } else {
            this.R = 0;
        }
        if (this.A1) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f148127h, true);
            String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
            this.B1 = strNa;
            if (strNa == null) {
                this.B1 = "";
            }
            U6();
        } else {
            com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WALLET_GROUP_TRANSFER_KEYBOARD_TIPS_FIRST_SHOWN_BOOLEAN_SYNC;
            boolean zBooleanValue = ((Boolean) r2VarD2.m(y2Var2, Boolean.TRUE)).booleanValue();
            this.F1 = zBooleanValue;
            if (zBooleanValue) {
                rg0.j1.u().d().x(y2Var2, bool);
            }
            R6();
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().a(this);
        initView();
        this.f148132k2.alive();
        com.tencent.mm.wallet_core.b.a().getClass();
        this.mKindaEnable = true;
        this.V1 = 1;
        g2.b();
        f2.f148391a.c(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", " onDestroy()", null);
        com.tencent.mm.sdk.platformtools.x3.l(this.W1);
        this.X1.dead();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.da().n(this);
        this.f148132k2.dead();
        this.f148122e2.dead();
        this.f148119c2.dead();
        qe4.b.c(this.f148149u1);
        removeSceneEndListener(NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE);
        removeSceneEndListener(2548);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onDialogDismiss()", null);
        com.tencent.mm.sdk.platformtools.x3.i(this.W1, 300L);
        this.U1 = false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.f148140q;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onPause()", null);
        if (!this.f148140q.p()) {
            this.V1 = 3;
        }
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onResume()", null);
        g2.b();
        f2.f148391a.c(this);
        if (this.V1 == 3 && isHandleAutoShowNormalStWcKb()) {
            showNormalStWcKb();
            this.f148142r.requestFocus();
        }
        this.V1 = 2;
        ((a15.c0) ((vr.b2) bv4.n0.c(vr.b2.class))).aa(getContext(), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws ClassNotFoundException {
        int i18;
        this.W = "";
        if (i16 != 0 || i17 != 0) {
            if (n1Var instanceof jf4.k0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "net error, use hardcode wording", null);
                this.mWcKeyboard.h();
            } else {
                boolean z16 = n1Var instanceof com.tencent.mm.plugin.remittance.model.q0;
                IListener iListener = this.X1;
                if (z16) {
                    if (this.mKindaEnable) {
                        hideLoading();
                    }
                    com.tencent.mm.plugin.remittance.model.q0 q0Var = (com.tencent.mm.plugin.remittance.model.q0) n1Var;
                    this.f148141q1 = q0Var;
                    iListener.alive();
                    com.tencent.mm.wallet_core.model.a2.b(this.f148135n, "", i17);
                    this.U1 = true;
                    if (e7(q0Var)) {
                        return true;
                    }
                    if (W6() instanceof RemittanceLargeMoneyUI) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "Remittance LargeMoneyUI error process", null);
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(W6());
                        r1Var.g(com.tencent.mm.sdk.platformtools.x8.K0(str) ? getContext().getString(R.string.l0g) : str);
                        r1Var.l(new com.tencent.mm.ui.widget.dialog.t1(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.19

                            /* renamed from: a */
                            public final /* synthetic */ com.tencent.mm.modelbase.n1 f148173a;

                            public AnonymousClass19(RemittanceNewBaseUI this, com.tencent.mm.modelbase.n1 n1Var2) {
                                n1Var = n1Var2;
                            }

                            @Override // com.tencent.mm.ui.widget.dialog.t1
                            public void a(boolean z162, String str2) {
                                int i162 = ((com.tencent.mm.plugin.remittance.model.q0) n1Var).W;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "error_retcode: %s", Integer.valueOf(i162));
                                g2 g2Var = f2.f148391a;
                                if (i162 == 268491141) {
                                    g2.b();
                                    g2Var.a(2);
                                } else {
                                    g2.b();
                                    g2Var.a(0);
                                }
                            }
                        });
                        r1Var.n(getContext().getString(R.string.ke6));
                        r1Var.o();
                        return true;
                    }
                } else if (n1Var2 instanceof com.tencent.mm.plugin.remittance.model.o1) {
                    if (this.mKindaEnable) {
                        hideLoading();
                    }
                    com.tencent.mm.plugin.remittance.model.o1 o1Var = (com.tencent.mm.plugin.remittance.model.o1) n1Var2;
                    this.f148143r1 = o1Var;
                    iListener.alive();
                    com.tencent.mm.wallet_core.model.a2.b(this.f148135n, "", i17);
                    if (!Y6(o1Var)) {
                        g7(this, str, false);
                    }
                }
            }
            return false;
        }
        boolean z17 = n1Var2 instanceof com.tencent.mm.plugin.remittance.model.q0;
        Map map = this.f148138p0;
        if (z17) {
            com.tencent.mm.plugin.remittance.model.q0 q0Var2 = (com.tencent.mm.plugin.remittance.model.q0) n1Var2;
            com.tencent.mm.wallet_core.model.a2.b(this.f148135n, q0Var2.f147654d, i17);
            this.K = q0Var2.f147660m;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(q0Var2.f147666s)) {
                this.M = q0Var2.f147666s;
            }
            int i19 = this.f148135n;
            if (i19 == 32 || i19 == 33) {
                this.f148155x0 = q0Var2.f147668u;
            } else {
                this.f148155x0 = q0Var2.D;
            }
            this.f148158y0 = q0Var2.f147658h;
            ee4.a aVar = this.f148121e;
            if (aVar != null) {
                aVar.b(10000, Integer.valueOf(i19), this.f148127h, Double.valueOf(q0Var2.f147672y));
            }
            uy uyVar = q0Var2.R;
            this.V = uyVar == null ? "" : com.tencent.mm.sdk.platformtools.x8.K0(uyVar.f412080g) ? this.V : q0Var2.R.f412080g;
            if (!i7(q0Var2)) {
                m7(q0Var2.f147654d, this.f148127h, this.M, q0Var2);
            } else if (this.mKindaEnable) {
                hideLoading();
            }
            ((HashMap) map).put(q0Var2.f147654d, new PayCheckStrut(q0Var2.f147667t, q0Var2.f147668u, q0Var2.f147669v, q0Var2.f147670w, q0Var2.f147671x, q0Var2.D, q0Var2.E, q0Var2.F, com.tencent.mm.sdk.platformtools.x8.U(q0Var2.B, 0L)));
            long j16 = q0Var2.V;
            if (j16 <= 0 || j16 > 1800) {
                this.f148156x1 = 0L;
                this.f148159y1 = "";
                this.f148161z1 = 0L;
                return true;
            }
            this.f148156x1 = j16;
            this.f148159y1 = q0Var2.U;
            this.f148161z1 = com.tencent.mm.sdk.platformtools.x8.U(q0Var2.B, 0L);
            return true;
        }
        if (!(n1Var2 instanceof com.tencent.mm.plugin.remittance.model.o1)) {
            if (!(n1Var2 instanceof jf4.k0)) {
                return true;
            }
            jf4.k0 k0Var = (jf4.k0) n1Var2;
            this.N = k0Var.f279703d;
            this.P = k0Var.f279708i;
            this.Q = k0Var.f279709m;
            s7();
            p7();
            return true;
        }
        com.tencent.mm.plugin.remittance.model.o1 o1Var2 = (com.tencent.mm.plugin.remittance.model.o1) n1Var2;
        sv svVar = o1Var2.f147614r;
        com.tencent.mm.wallet_core.model.a2.b(this.f148135n, svVar.f410207m, i17);
        if (svVar.f410201d != 0) {
            hideLoading();
            g7(this, svVar.f410202e, false);
            return true;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(svVar.f410207m)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "UnionTransferPlaceOrder prepay_id is null", null);
        }
        this.K = svVar.f410204g;
        this.f148155x0 = svVar.f410205h;
        ee4.a aVar2 = this.f148121e;
        double d16 = o1Var2.f147615s;
        if (aVar2 != null) {
            aVar2.b(10000, Integer.valueOf(this.f148135n), this.f148127h, Double.valueOf(d16));
        }
        if (!Y6(o1Var2)) {
            l7(o1Var2);
        } else if (this.mKindaEnable) {
            hideLoading();
        }
        String str2 = svVar.f410205h;
        String str3 = this.f148127h;
        ((HashMap) map).put(svVar.f410207m, new PayCheckStrut("", str2, "", str3, 0, str2, str2, str3, 0L));
        re6 re6Var = svVar.f410209o;
        if (re6Var == null || (i18 = re6Var.f408999d) <= 0 || i18 > 1800) {
            this.f148156x1 = 0L;
            this.f148159y1 = "";
            this.f148161z1 = 0L;
            return true;
        }
        this.f148156x1 = i18;
        this.f148159y1 = re6Var.f409000e.i();
        this.f148161z1 = Math.round(d16 * 100.0d);
        return true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onWindowFocusChanged", null);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f148151v1;
        if (o3Var != null && !o3Var.h()) {
            this.f148151v1.z();
            this.f148151v1 = null;
            Runnable runnable = this.W1;
            if (runnable != null) {
                com.tencent.mm.sdk.platformtools.x3.i(runnable, 300L);
            }
        }
        super.onWindowFocusChanged(z16);
    }

    public final void p7() {
        int i16 = this.f148134m;
        if (!(i16 == 0 || i16 == 2) || com.tencent.mm.sdk.platformtools.x8.K0(this.P) || this.R == 0 || this.Q != 1) {
            removeAllOptionMenu();
        } else {
            addIconOptionMenu(0, R.drawable.chy, new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.9
                public AnonymousClass9() {
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    RemittanceNewBaseUI remittanceNewBaseUI = RemittanceNewBaseUI.this;
                    com.tencent.mm.wallet_core.ui.r1.Y(remittanceNewBaseUI.getContext(), remittanceNewBaseUI.P, false);
                    return false;
                }
            });
        }
    }

    public final void q7(TextView textView) {
        r7(textView, com.tencent.mm.wallet_core.ui.r1.z(this.f148127h), this.M, vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.f148127h, true)));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r7(android.widget.TextView r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            android.text.TextPaint r0 = r10.getPaint()
            int r1 = r10.getWidth()
            float r2 = r10.getTextSize()
            int r6 = (int) r2
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            java.lang.String r3 = ""
            if (r2 == 0) goto L16
            r11 = r3
        L16:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r2 == 0) goto L1e
            r12 = r3
            goto L31
        L1e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "("
            r2.<init>(r4)
            r2.append(r12)
            java.lang.String r12 = ")"
            r2.append(r12)
            java.lang.String r12 = r2.toString()
        L31:
            if (r13 != 0) goto L34
            r13 = r3
        L34:
            float r2 = r0.measureText(r11)
            float r3 = r0.measureText(r12)
            float r4 = r0.measureText(r13)
            float r2 = r2 + r3
            float r4 = r4 + r2
            int r5 = r1 * 2
            float r5 = (float) r5
            int r5 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r5 > 0) goto L52
            float r5 = (float) r1
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L72
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L72
        L52:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "\n"
            r2.<init>(r4)
            float r1 = (float) r1
            android.text.TextUtils$TruncateAt r4 = android.text.TextUtils.TruncateAt.END
            java.lang.CharSequence r13 = android.text.TextUtils.ellipsize(r13, r0, r1, r4)
            r2.append(r13)
            java.lang.String r13 = r2.toString()
            float r1 = r1 - r3
            android.text.TextUtils$TruncateAt r2 = android.text.TextUtils.TruncateAt.END
            java.lang.CharSequence r11 = android.text.TextUtils.ellipsize(r11, r0, r1, r2)
            java.lang.String r11 = r11.toString()
        L72:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            r0.append(r12)
            java.lang.String r11 = r0.toString()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.Class<x90.x> r13 = x90.x.class
            bv4.m r13 = bv4.n0.c(r13)
            x90.x r13 = (x90.x) r13
            w90.e r13 = (w90.e) r13
            r13.getClass()
            android.text.SpannableString r13 = com.tencent.mm.pluginsdk.ui.span.a0.i(r9, r12)
            r0 = 2131100027(0x7f06017b, float:1.7812424E38)
            android.content.res.ColorStateList r8 = is4.a.e(r9, r0)
            android.text.style.TextAppearanceSpan r0 = new android.text.style.TextAppearanceSpan
            r4 = 0
            r5 = 0
            r3 = r0
            r7 = r8
            r3.<init>(r4, r5, r6, r7, r8)
            int r11 = r11.length()
            int r12 = r12.length()
            r1 = 33
            r13.setSpan(r0, r11, r12, r1)
            android.widget.TextView$BufferType r11 = android.widget.TextView.BufferType.SPANNABLE
            r10.setText(r13, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceNewBaseUI.r7(android.widget.TextView, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x00dd -> B:84:0x0128). Please report as a decompilation issue!!! */
    public void s7() {
        int i16;
        if (this.A1) {
            boolean zBooleanValue = ((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_UNION_TRANSFER_KEYBOARD_TIPS_DISABLE_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue();
            boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_union_transfer_keyboard_tip_disable_android, false);
            if (zBooleanValue || zNa) {
                this.f148140q.h();
                return;
            } else {
                this.f148140q.setTipText(getString(R.string.k2w));
                return;
            }
        }
        int i17 = this.L;
        boolean z16 = i17 == 14 || i17 == 58;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.N) || (i16 = this.R) == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "mComfirmWording: %s", this.N);
            if (this.F1 && z16) {
                this.f148140q.setTipText(getString(R.string.i0f));
                return;
            } else {
                this.f148140q.h();
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "has resp, update placeholdertv, mComfirmWording: %s  mDelayMode: %s, flag: %s", this.N, Integer.valueOf(i16), Boolean.valueOf(this.F1));
        int i18 = this.R == 1 ? 2 : 24;
        try {
            if (this.F1 && z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "first group transfer", null);
                LinearLayout linearLayout = (LinearLayout) View.inflate(getContext(), R.layout.d6r, null);
                ((TextView) linearLayout.findViewById(R.id.pcf)).setText(getString(R.string.i0f));
                ((TextView) linearLayout.findViewById(R.id.pce)).setText(String.format(this.N, Integer.valueOf(i18)));
                this.f148140q.setToolBarContent(linearLayout);
            } else {
                this.f148140q.setTipText(String.format(this.N, Integer.valueOf(i18)));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "updatePlaceHolderTv() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            WcPayKeyboard wcPayKeyboard = this.f148140q;
            Object[] objArr = {Integer.valueOf(i18)};
            i18 = R.string.i0g;
            wcPayKeyboard.setTipText(getString(R.string.i0g, objArr));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.remittance.model.r1.class);
        hashSet.add(x6.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        com.tencent.mm.plugin.remittance.model.q0 q0Var;
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "onScreenShot", null);
        if (((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).Ia() || !this.U1 || (q0Var = this.f148141q1) == null || (i16 = q0Var.W) == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceNewBaseUI", "[onScreenShot] error_retcode: %s", Integer.valueOf(i16));
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_transfer_interrupt_page", null, i16);
    }
}
