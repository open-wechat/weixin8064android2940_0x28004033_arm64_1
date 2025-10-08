package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.UseCaseCallback;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BusiF2fPaySuccEvent;
import com.tencent.mm.autogen.events.F2fDynamicResultEvent;
import com.tencent.mm.autogen.events.F2fDynamicStartPayEvent;
import com.tencent.mm.autogen.events.F2fLargeMoneyPayEvent;
import com.tencent.mm.autogen.events.RemittanceBusiUIF2fDynamicActivityResultEvent;
import com.tencent.mm.autogen.events.WalletRealNameResultNotifyEvent;
import com.tencent.mm.autogen.mmdata.rpt.F2FMoneyRemindStruct;
import com.tencent.mm.autogen.mmdata.rpt.WCPayLargeAmountTransferReportStruct;
import com.tencent.mm.plugin.remittance.model.BusiRemittanceResp;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tenpay.android.wechat.TenpaySecureEditText;
import dl.rq;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.an;
import wq4.au6;
import wq4.bu6;
import wq4.cu6;
import wq4.et5;
import wq4.fn;
import wq4.gn;
import wq4.jj0;
import wq4.kj0;
import wq4.mm0;
import wq4.nm0;
import wq4.p96;
import wq4.xm;

/* loaded from: classes10.dex */
public class RemittanceBusiUI extends WalletBaseUI implements v95.v {
    public static final /* synthetic */ int M2 = 0;
    public WalletFormView A;
    public String A1;
    public LinearLayout B;
    public int B1;
    public final IListener B2;
    public LinearLayout C;
    public int C1;
    public boolean C2;
    public LinearLayout D;
    public String D1;
    public int D2;
    public LinearLayout E;
    public p96 E1;
    public double E2;
    public EditText F;
    public String F1;
    public String F2;
    public TextView G;
    public String G2;
    public View H;
    public final IListener H2;
    public TextView I;
    public final IListener I2;

    /* renamed from: J */
    public TextView f147881J;
    public final IListener J2;
    public Button K;
    public String K1;
    public final IListener K2;
    public RelativeLayout L;
    public int L1;
    public final IListener L2;
    public TextView M;
    public String M1;
    public RelativeLayout N;
    public String O1;
    public RelativeLayout P;
    public RemittanceRemarkInputHalfPage P1;
    public WcPayKeyboard Q;
    public BusiRemittanceResp Q1;
    public ScrollView R;
    public int S;
    public String T;
    public double U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public WCPayLargeAmountTransferReportStruct Y1;
    public String Z;
    public MoneyFontSize Z1;

    /* renamed from: a2 */
    public MoneyFontSize f147882a2;

    /* renamed from: e */
    public TextView f147886e;

    /* renamed from: e2 */
    public String f147887e2;

    /* renamed from: f */
    public TextView f147888f;

    /* renamed from: g */
    public TextView f147890g;

    /* renamed from: h */
    public TextView f147892h;

    /* renamed from: i */
    public TextView f147894i;

    /* renamed from: j2 */
    public int f147896j2;

    /* renamed from: l1 */
    public String f147898l1;

    /* renamed from: l2 */
    public int f147899l2;

    /* renamed from: m */
    public TextView f147900m;

    /* renamed from: m2 */
    public com.tencent.mm.plugin.remittance.model.q f147901m2;

    /* renamed from: n */
    public View f147902n;

    /* renamed from: n2 */
    public String f147903n2;

    /* renamed from: o */
    public View f147904o;

    /* renamed from: p */
    public TextView f147906p;

    /* renamed from: p0 */
    public int f147907p0;

    /* renamed from: p1 */
    public String f147908p1;

    /* renamed from: p2 */
    public LinearLayout f147909p2;

    /* renamed from: q */
    public View f147910q;

    /* renamed from: q1 */
    public String f147911q1;

    /* renamed from: q2 */
    public LinearLayout f147912q2;

    /* renamed from: r */
    public View f147913r;

    /* renamed from: r2 */
    public LinearLayout f147915r2;

    /* renamed from: s */
    public TextView f147916s;

    /* renamed from: s1 */
    public int f147917s1;

    /* renamed from: s2 */
    public TextView f147918s2;

    /* renamed from: t */
    public View f147919t;

    /* renamed from: t1 */
    public boolean f147920t1;

    /* renamed from: t2 */
    public CdnImageView f147921t2;

    /* renamed from: u */
    public View f147922u;

    /* renamed from: u1 */
    public boolean f147923u1;

    /* renamed from: u2 */
    public CdnImageView f147924u2;

    /* renamed from: v */
    public LinearLayout f147925v;

    /* renamed from: v1 */
    public String f147926v1;

    /* renamed from: v2 */
    public TextView f147927v2;

    /* renamed from: w */
    public TextView f147928w;

    /* renamed from: w1 */
    public String f147929w1;

    /* renamed from: x */
    public CheckBox f147931x;

    /* renamed from: x0 */
    public String f147932x0;

    /* renamed from: x1 */
    public String f147933x1;

    /* renamed from: y */
    public View f147935y;

    /* renamed from: y0 */
    public int f147936y0;

    /* renamed from: y1 */
    public String f147937y1;

    /* renamed from: z */
    public CdnImageView f147939z;

    /* renamed from: z1 */
    public String f147940z1;

    /* renamed from: r1 */
    public int f147914r1 = 4;
    public int G1 = 0;
    public int H1 = 0;
    public int I1 = 0;
    public int J1 = 0;
    public boolean N1 = false;
    public final i R1 = new i();
    public c S1 = new c();
    public String T1 = "";
    public String U1 = "";
    public boolean V1 = false;
    public double W1 = -1.0d;
    public com.tencent.mm.plugin.remittance.model.n X1 = null;

    /* renamed from: b2 */
    public boolean f147883b2 = false;

    /* renamed from: c2 */
    public boolean f147884c2 = false;

    /* renamed from: d2 */
    public int f147885d2 = 0;

    /* renamed from: f2 */
    public final Map f147889f2 = new HashMap();

    /* renamed from: g2 */
    public RemittanceF2fDynamicCodeUI f147891g2 = null;

    /* renamed from: h2 */
    public boolean f147893h2 = false;

    /* renamed from: i2 */
    public boolean f147895i2 = false;

    /* renamed from: k2 */
    public boolean f147897k2 = false;

    /* renamed from: o2 */
    public boolean f147905o2 = false;

    /* renamed from: w2 */
    public int f147930w2 = 0;

    /* renamed from: x2 */
    public final Runnable f147934x2 = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.2
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.f147930w2 == 2 && remittanceBusiUI.isHandleAutoShowNormalStWcKb() && !remittanceBusiUI.N1) {
                remittanceBusiUI.showNormalStWcKb();
            }
        }
    };

    /* renamed from: y2 */
    public final Runnable f147938y2 = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.29
        public AnonymousClass29() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.Q1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "busi_resp is null", null);
                com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
                if (nVar != null) {
                    nVar.f147598n = true;
                    return;
                }
                return;
            }
            double dF7 = remittanceBusiUI.f7();
            remittanceBusiUI.U = dF7;
            int iRound = (int) Math.round(dF7 * 100.0d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "update updateBilling %s", Integer.valueOf(iRound));
            if (iRound > 0) {
                remittanceBusiUI.f147906p.setText(R.string.hyn);
                com.tencent.mm.plugin.remittance.model.n nVar2 = remittanceBusiUI.X1;
                remittanceBusiUI.doSceneProgress(nVar2, nVar2.f147594g != null);
            } else {
                remittanceBusiUI.X1.f147598n = true;
                remittanceBusiUI.Z6(remittanceBusiUI.Q1.f147448f);
                com.tencent.mm.plugin.remittance.model.n nVar3 = remittanceBusiUI.X1;
                if (nVar3 != null) {
                    nVar3.f147598n = true;
                }
            }
        }
    };

    /* renamed from: z2 */
    public final w95.c f147941z2 = new w95.c() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.35
        public AnonymousClass35() {
        }

        @Override // w95.c
        public void a(w95.d dVar) {
            if (dVar instanceof com.tencent.mm.plugin.remittance.model.t) {
                String str = ((com.tencent.mm.plugin.remittance.model.t) dVar).f147709i;
                int i16 = RemittanceBusiUI.M2;
                RemittanceBusiUI.this.b7(true, str);
            }
        }

        @Override // w95.c
        public boolean b(int i16, int i17, w95.d dVar) {
            com.tencent.mm.plugin.remittance.model.t tVar = (com.tencent.mm.plugin.remittance.model.t) dVar;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            int i18 = remittanceBusiUI.H1;
            if (i18 != 0) {
                int i19 = remittanceBusiUI.J1;
                if (i19 >= i18) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mZero_start_time %s >= mZero_try_time %s say bye bye", Integer.valueOf(i19), Integer.valueOf(remittanceBusiUI.H1));
                } else {
                    ZeroCallBack zeroCallBack = remittanceBusiUI.A2;
                    zeroCallBack.f148026d = tVar;
                    if (i16 != 0 || i17 != 0) {
                        int i26 = i19 + 1;
                        remittanceBusiUI.J1 = i26;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mZero_try_interval_ms  mZero_start_time %s mZero_try_interval_ms %s", Integer.valueOf(i26), Integer.valueOf(remittanceBusiUI.I1));
                        com.tencent.mm.sdk.platformtools.x3.l(zeroCallBack);
                        int i27 = remittanceBusiUI.I1;
                        com.tencent.mm.sdk.platformtools.x3.i(zeroCallBack, i27 >= 0 ? i27 : 0L);
                        return true;
                    }
                    int i28 = tVar.f147705e.f405039d;
                    if (i28 != 0 && i28 != 0 && tVar.f147707g) {
                        int i29 = i19 + 1;
                        remittanceBusiUI.J1 = i29;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mZero_try_interval_ms  mZero_start_time %s mZero_try_interval_ms %s", Integer.valueOf(i29), Integer.valueOf(remittanceBusiUI.I1));
                        com.tencent.mm.sdk.platformtools.x3.l(zeroCallBack);
                        int i36 = remittanceBusiUI.I1;
                        com.tencent.mm.sdk.platformtools.x3.i(zeroCallBack, i36 >= 0 ? i36 : 0L);
                        return true;
                    }
                }
            }
            return false;
        }
    };
    public final ZeroCallBack A2 = new ZeroCallBack();

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$1 */
    class AnonymousClass1 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass1() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do cancel pay", null);
            remittanceBusiUI.doSceneProgress(new com.tencent.mm.plugin.remittance.model.l0(remittanceBusiUI.V, remittanceBusiUI.T, remittanceBusiUI.f147932x0, remittanceBusiUI.f147940z1), false);
            if (remittanceBusiUI.getIntent().getIntExtra("pay_channel", 0) == 56) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19821, 5, remittanceBusiUI.f147903n2, 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "callBackCancel()", null);
                BusiF2fPaySuccEvent busiF2fPaySuccEvent = new BusiF2fPaySuccEvent();
                busiF2fPaySuccEvent.f51362g.f212890f = 4;
                busiF2fPaySuccEvent.e();
            } else if (remittanceBusiUI.getIntent().getIntExtra("pay_channel", 0) == 71) {
                r1.d();
                q1.f148592a.e(remittanceBusiUI.getString(R.string.hyx), null, remittanceBusiUI.getString(R.string.hyw), remittanceBusiUI.getString(R.string.hyt), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.49
                    public AnonymousClass49() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i17) {
                        int i18 = RemittanceBusiUI.M2;
                        RemittanceBusiUI remittanceBusiUI2 = RemittanceBusiUI.this;
                        remittanceBusiUI2.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "callBackCancel()", null);
                        BusiF2fPaySuccEvent busiF2fPaySuccEvent2 = new BusiF2fPaySuccEvent();
                        busiF2fPaySuccEvent2.f51362g.f212890f = 4;
                        busiF2fPaySuccEvent2.e();
                        remittanceBusiUI2.finish();
                    }
                }, new DialogInterface.OnClickListener(remittanceBusiUI) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.50
                    public AnonymousClass50(RemittanceBusiUI remittanceBusiUI2) {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i17) {
                    }
                });
                return false;
            }
            remittanceBusiUI2.finish();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$10 */
    class AnonymousClass10 implements com.tencent.mm.wallet_core.ui.m {
        public AnonymousClass10() {
        }

        @Override // com.tencent.mm.wallet_core.ui.m
        public void onVisibleStateChange(boolean z16) {
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.getClass();
            if (z16) {
                return;
            }
            remittanceBusiUI.R.scrollTo(0, 0);
            WalletFormView walletFormView = remittanceBusiUI.A;
            if (walletFormView == null || walletFormView.getVisibility() != 0) {
                return;
            }
            remittanceBusiUI.A.setFocusable(false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$11 */
    class AnonymousClass11 implements Runnable {
        public AnonymousClass11() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.f147917s1 = remittanceBusiUI.L.getWidth();
            remittanceBusiUI.N.setVisibility(8);
            int i16 = remittanceBusiUI.f147917s1;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$12 */
    class AnonymousClass12 implements z95.k0 {
        public AnonymousClass12() {
        }

        @Override // z95.k0
        public void a(CharSequence charSequence) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            int i16 = remittanceBusiUI.f147914r1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mAmountRemindBit == 0", null);
                remittanceBusiUI.N.setVisibility(8);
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
            if (i17 < remittanceBusiUI.f147914r1) {
                remittanceBusiUI.N.setVisibility(8);
                return;
            }
            int iK = remittanceBusiUI.A.k(charSequence, remittanceBusiUI.f147917s1, i18);
            if (iK == 0) {
                remittanceBusiUI.N.setVisibility(8);
                return;
            }
            remittanceBusiUI.N.setVisibility(0);
            remittanceBusiUI.M.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceBusiUI.L.getLayoutParams();
            layoutParams.leftMargin = iK;
            remittanceBusiUI.L.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$13 */
    class AnonymousClass13 implements Runnable {
        public AnonymousClass13() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            String strK;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.f147886e.setText(remittanceBusiUI.M1);
            BusiRemittanceResp busiRemittanceResp = remittanceBusiUI.Q1;
            if (busiRemittanceResp == null || com.tencent.mm.sdk.platformtools.x8.K0(busiRemittanceResp.f147457r)) {
                strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(remittanceBusiUI.V), 10);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(remittanceBusiUI.W)) {
                    strK = remittanceBusiUI.getString(R.string.hyz, strK, remittanceBusiUI.W);
                }
            } else {
                strK = remittanceBusiUI.Q1.f147457r;
            }
            TextView textView = remittanceBusiUI.f147888f;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            float textSize = remittanceBusiUI.f147888f.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(remittanceBusiUI, strK, textSize));
            BusiRemittanceResp busiRemittanceResp2 = remittanceBusiUI.Q1;
            if (busiRemittanceResp2 == null) {
                remittanceBusiUI.f147939z.setVisibility(8);
                return;
            }
            if (busiRemittanceResp2.f147446d != 1) {
                remittanceBusiUI.f147939z.setVisibility(8);
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(busiRemittanceResp2.f147447e)) {
                if (remittanceBusiUI.Q1.f147456q == 1) {
                    remittanceBusiUI.f147939z.setRoundCorner(true);
                } else {
                    remittanceBusiUI.f147939z.setRoundCorner(false);
                }
                int iD = com.tencent.mm.sdk.platformtools.j.d(remittanceBusiUI, 36.0f);
                remittanceBusiUI.f147939z.b(remittanceBusiUI.Q1.f147447e, iD, iD, -1);
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBusiUI.V)) {
                remittanceBusiUI.f147939z.setVisibility(8);
                return;
            }
            if (remittanceBusiUI.Q1.f147456q == 1) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(remittanceBusiUI.f147939z, remittanceBusiUI.V);
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(remittanceBusiUI.f147939z, remittanceBusiUI.V);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$14 */
    /* loaded from: classes.dex */
    class AnonymousClass14 implements View.OnTouchListener {
        public AnonymousClass14() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
            /*
                r6 = this;
                java.lang.String r0 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$14"
                java.lang.String r1 = "android/view/View$OnTouchListener"
                java.lang.String r2 = "onTouch"
                java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                r4.add(r7)
                r4.add(r8)
                java.lang.Object[] r5 = r4.toArray()
                r4.clear()
                r4 = r6
                ie0.a.b(r0, r1, r2, r3, r4, r5)
                int r7 = r8.getAction()
                com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI r8 = com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.this
                if (r7 == 0) goto L38
                r0 = 1
                if (r7 == r0) goto L30
                r0 = 2
                if (r7 == r0) goto L38
                r0 = 3
                if (r7 == r0) goto L30
                goto L3f
            L30:
                android.widget.TextView r7 = r8.f147906p
                r8 = 1065353216(0x3f800000, float:1.0)
                r7.setAlpha(r8)
                goto L3f
            L38:
                android.widget.TextView r7 = r8.f147906p
                r8 = 1056964608(0x3f000000, float:0.5)
                r7.setAlpha(r8)
            L3f:
                java.lang.String r2 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$14"
                java.lang.String r3 = "android/view/View$OnTouchListener"
                java.lang.String r4 = "onTouch"
                java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                r0 = 0
                r1 = r6
                ie0.a.i(r0, r1, r2, r3, r4, r5)
                r7 = 0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.AnonymousClass14.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$15 */
    /* loaded from: classes6.dex */
    class AnonymousClass15 implements View.OnClickListener {
        public AnonymousClass15() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(15235, 3);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.f147907p0 == 56) {
                g0Var.c(19821, 7, remittanceBusiUI.f147903n2, 0);
            }
            RemittanceBusiUI.M6(remittanceBusiUI);
            ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$16 */
    class AnonymousClass16 implements View.OnClickListener {

        /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$16$1 */
        public class AnonymousClass1 implements DialogInterface.OnClickListener {
            public AnonymousClass1(AnonymousClass16 anonymousClass16) {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
            }
        }

        public AnonymousClass16() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
            if (nVar != null && !nVar.f147596i) {
                ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            boolean zIsEnabled = remittanceBusiUI.f147931x.isEnabled();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "clicked extrabuy favor view, enabled=%b", Boolean.valueOf(zIsEnabled));
            if (zIsEnabled) {
                remittanceBusiUI.f147931x.setChecked(!r13.isChecked());
            } else {
                String str = ((jj0) remittanceBusiUI.S1.b().f403179f.getFirst()).f402431n;
                r1.d();
                q1.f148592a.e(str, null, remittanceBusiUI.getContext().getString(R.string.fz1), null, new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.16.1
                    public AnonymousClass1(AnonymousClass16 this) {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i16) {
                    }
                }, null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$17 */
    /* loaded from: classes.dex */
    class AnonymousClass17 implements View.OnTouchListener {
        public AnonymousClass17() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r25, android.view.MotionEvent r26) {
            /*
                r24 = this;
                java.lang.String r0 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                java.lang.String r1 = "android/view/View$OnTouchListener"
                java.lang.String r2 = "onTouch"
                java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                r5 = r25
                r4.add(r5)
                r6 = r26
                r4.add(r6)
                java.lang.Object[] r5 = r4.toArray()
                r4.clear()
                r4 = r24
                ie0.a.b(r0, r1, r2, r3, r4, r5)
                int r0 = r26.getAction()
                r7 = r24
                com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI r1 = com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.this
                r8 = 0
                if (r0 == 0) goto L80
                r2 = 1
                if (r0 == r2) goto L39
                r2 = 2
                if (r0 == r2) goto L80
                r2 = 3
                if (r0 == r2) goto L39
                goto Lc8
            L39:
                android.view.View r0 = r1.f147922u
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.lang.ThreadLocal r2 = je0.c.f279565a
                r2 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                r1.add(r2)
                java.util.Collections.reverse(r1)
                java.lang.Object[] r10 = r1.toArray()
                java.lang.String r11 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                java.lang.String r12 = "onTouch"
                java.lang.String r13 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.lang.String r14 = "android/view/View_EXEC_"
                java.lang.String r15 = "setAlpha"
                java.lang.String r16 = "(F)V"
                r9 = r0
                ie0.a.d(r9, r10, r11, r12, r13, r14, r15, r16)
                java.lang.Object r1 = r1.get(r8)
                java.lang.Float r1 = (java.lang.Float) r1
                float r1 = r1.floatValue()
                r0.setAlpha(r1)
                java.lang.String r10 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                java.lang.String r11 = "onTouch"
                java.lang.String r12 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.lang.String r13 = "android/view/View_EXEC_"
                java.lang.String r14 = "setAlpha"
                java.lang.String r15 = "(F)V"
                r9 = r0
                ie0.a.f(r9, r10, r11, r12, r13, r14, r15)
                goto Lc8
            L80:
                android.view.View r0 = r1.f147922u
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.lang.ThreadLocal r2 = je0.c.f279565a
                r2 = 1056964608(0x3f000000, float:0.5)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                r1.add(r2)
                java.util.Collections.reverse(r1)
                java.lang.Object[] r17 = r1.toArray()
                java.lang.String r18 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                java.lang.String r19 = "onTouch"
                java.lang.String r20 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.lang.String r21 = "android/view/View_EXEC_"
                java.lang.String r22 = "setAlpha"
                java.lang.String r23 = "(F)V"
                r16 = r0
                ie0.a.d(r16, r17, r18, r19, r20, r21, r22, r23)
                java.lang.Object r1 = r1.get(r8)
                java.lang.Float r1 = (java.lang.Float) r1
                float r1 = r1.floatValue()
                r0.setAlpha(r1)
                java.lang.String r17 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                java.lang.String r18 = "onTouch"
                java.lang.String r19 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.lang.String r20 = "android/view/View_EXEC_"
                java.lang.String r21 = "setAlpha"
                java.lang.String r22 = "(F)V"
                r16 = r0
                ie0.a.f(r16, r17, r18, r19, r20, r21, r22)
            Lc8:
                java.lang.String r3 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                java.lang.String r4 = "android/view/View$OnTouchListener"
                java.lang.String r5 = "onTouch"
                java.lang.String r6 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                r1 = 0
                r2 = r24
                ie0.a.i(r1, r2, r3, r4, r5, r6)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.AnonymousClass17.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$18 */
    /* loaded from: classes6.dex */
    class AnonymousClass18 implements View.OnClickListener {
        public AnonymousClass18() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            RemittanceBusiUI.N6(RemittanceBusiUI.this);
            ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$19 */
    class AnonymousClass19 implements CompoundButton.OnCheckedChangeListener {
        public AnonymousClass19() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            c cVar = remittanceBusiUI.S1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "set %d selected: %b", Long.valueOf(((jj0) cVar.b().f403179f.getFirst()).f402424d), Boolean.valueOf(z16));
            kj0 kj0Var = cVar.f148331b;
            if (kj0Var != null) {
                ((jj0) kj0Var.f403179f.getFirst()).f402432o = z16;
            }
            kj0 kj0Var2 = cVar.f148332c;
            if (kj0Var2 != null) {
                ((jj0) kj0Var2.f403179f.getFirst()).f402432o = z16;
            }
            remittanceBusiUI.q7(null, null, 0);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$2 */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.f147930w2 == 2 && remittanceBusiUI.isHandleAutoShowNormalStWcKb() && !remittanceBusiUI.N1) {
                remittanceBusiUI.showNormalStWcKb();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$20 */
    /* loaded from: classes.dex */
    class AnonymousClass20 implements View.OnTouchListener {
        public AnonymousClass20() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
            /*
                r6 = this;
                java.lang.String r0 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$20"
                java.lang.String r1 = "android/view/View$OnTouchListener"
                java.lang.String r2 = "onTouch"
                java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                r4.add(r7)
                r4.add(r8)
                java.lang.Object[] r5 = r4.toArray()
                r4.clear()
                r4 = r6
                ie0.a.b(r0, r1, r2, r3, r4, r5)
                int r7 = r8.getAction()
                com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI r8 = com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.this
                if (r7 == 0) goto L38
                r0 = 1
                if (r7 == r0) goto L30
                r0 = 2
                if (r7 == r0) goto L38
                r0 = 3
                if (r7 == r0) goto L30
                goto L3f
            L30:
                android.widget.TextView r7 = r8.f147928w
                r8 = 1065353216(0x3f800000, float:1.0)
                r7.setAlpha(r8)
                goto L3f
            L38:
                android.widget.TextView r7 = r8.f147928w
                r8 = 1056964608(0x3f000000, float:0.5)
                r7.setAlpha(r8)
            L3f:
                java.lang.String r2 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$20"
                java.lang.String r3 = "android/view/View$OnTouchListener"
                java.lang.String r4 = "onTouch"
                java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                r0 = 0
                r1 = r6
                ie0.a.i(r0, r1, r2, r3, r4, r5)
                r7 = 0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.AnonymousClass20.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$21 */
    /* loaded from: classes6.dex */
    class AnonymousClass21 implements View.OnClickListener {
        public AnonymousClass21() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
            if (nVar != null && !nVar.f147596i) {
                ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            } else {
                RemittanceBusiUI.N6(remittanceBusiUI);
                ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$22 */
    class AnonymousClass22 implements UseCaseCallback {
        public AnonymousClass22() {
        }

        @Override // com.tencent.kinda.gen.UseCaseCallback
        public void call(ITransmitKvData iTransmitKvData) {
            ArrayList<Long> longList = iTransmitKvData.getLongList("selected_items_id_list");
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            c cVar = remittanceBusiUI.S1;
            cVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "set %s selected", TextUtils.join(", ", longList));
            kj0 kj0Var = cVar.f148331b;
            if (kj0Var != null) {
                Iterator it = kj0Var.f403179f.iterator();
                while (it.hasNext()) {
                    jj0 jj0Var = (jj0) it.next();
                    jj0Var.f402432o = longList.contains(Long.valueOf(jj0Var.f402424d));
                }
            }
            kj0 kj0Var2 = cVar.f148332c;
            if (kj0Var2 != null) {
                Iterator it5 = kj0Var2.f403179f.iterator();
                while (it5.hasNext()) {
                    jj0 jj0Var2 = (jj0) it5.next();
                    jj0Var2.f402432o = longList.contains(Long.valueOf(jj0Var2.f402424d));
                }
            }
            remittanceBusiUI.q7(null, null, 0);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$23 */
    class AnonymousClass23 implements com.tencent.mm.plugin.remittance.model.e {
        public AnonymousClass23() {
        }

        @Override // com.tencent.mm.plugin.remittance.model.e
        public void a(List list) {
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI.this.n7(list);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$24 */
    class AnonymousClass24 implements com.tencent.mm.plugin.remittance.model.e {
        public AnonymousClass24() {
        }

        @Override // com.tencent.mm.plugin.remittance.model.e
        public void a(List list) {
            if (list.size() > 0) {
                int i16 = RemittanceBusiUI.M2;
                RemittanceBusiUI.this.n7(list);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$25 */
    class AnonymousClass25 implements com.tencent.mm.plugin.remittance.model.f {
        public AnonymousClass25() {
        }

        public void a(int i16, int i17, com.tencent.mm.plugin.remittance.model.n nVar) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (i16 != 0 || i17 != 0) {
                tw4.u7.makeText(remittanceBusiUI.getContext(), remittanceBusiUI.getString(R.string.kkk), 0).show();
            } else if (nVar.f147592e.f396578d != 0) {
                tw4.u7.makeText(remittanceBusiUI.getContext(), nVar.f147592e.f396579e, 0).show();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$26 */
    class AnonymousClass26 implements tw4.o4 {

        /* renamed from: d */
        public final /* synthetic */ List f147961d;

        /* renamed from: e */
        public final /* synthetic */ HashSet f147962e;

        public AnonymousClass26(List list, HashSet hashSet) {
            list = list;
            hashSet = hashSet;
        }

        @Override // tw4.o4
        public void onCreateMMMenu(tw4.g4 g4Var) {
            LinkedList linkedList;
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.U = remittanceBusiUI.f7();
            an anVar = remittanceBusiUI.R1.f148439b;
            int i17 = 0;
            boolean z16 = (anVar == null || (linkedList = anVar.f394907d) == null || linkedList.size() <= 0) ? false : true;
            HashSet hashSet = hashSet;
            List<nm0> list = list;
            if (!z16 || remittanceBusiUI.U <= 0.0d) {
                for (nm0 nm0Var : list) {
                    g4Var.s(i17, nm0Var.f405759i, nm0Var.f405761n, null, true);
                    hashSet.add(Integer.valueOf(i17));
                    i17++;
                }
                return;
            }
            int i18 = 0;
            for (nm0 nm0Var2 : list) {
                if (nm0Var2.f405767t == 1) {
                    g4Var.s(i18, nm0Var2.f405759i, nm0Var2.f405761n, null, true);
                    hashSet.add(Integer.valueOf(i18));
                } else {
                    g4Var.p(i18, nm0Var2.f405759i, nm0Var2.f405761n, 0);
                }
                i18++;
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$27 */
    class AnonymousClass27 implements tw4.t4 {

        /* renamed from: d */
        public final /* synthetic */ HashSet f147964d;

        /* renamed from: e */
        public final /* synthetic */ List f147965e;

        /* renamed from: f */
        public final /* synthetic */ com.tencent.mm.ui.widget.picker.o0 f147966f;

        public AnonymousClass27(HashSet hashSet, List list, com.tencent.mm.ui.widget.picker.o0 o0Var) {
            hashSet = hashSet;
            list = list;
            o0Var = o0Var;
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
            int i17;
            boolean z16;
            if (hashSet.contains(Integer.valueOf(i16))) {
                return;
            }
            List list = list;
            if (i16 < list.size()) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15235, 4);
                nm0 nm0Var = (nm0) list.get(i16);
                com.tencent.mm.ui.widget.picker.o0 o0Var = o0Var;
                com.tencent.mm.ui.widget.picker.m0 m0Var = o0Var.f198915n;
                ArrayList arrayListA = m0Var != null ? m0Var.a() : new ArrayList();
                boolean zContains = arrayListA.contains(Integer.valueOf(i16));
                boolean z17 = !zContains;
                LinkedList linkedList = new LinkedList();
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    if (iIntValue < list.size() && (z17 || i16 != iIntValue)) {
                        linkedList.add((nm0) list.get(iIntValue));
                    }
                }
                if (z17) {
                    linkedList.add(nm0Var);
                }
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                i iVar = remittanceBusiUI.R1;
                if (!z17) {
                    nm0Var = null;
                }
                if (iVar.f148439b == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavorInfoPicked", "error setFavorInfoList currentFavorResp is null", null);
                    i17 = 0;
                } else {
                    String string = nm0Var != null ? new BigInteger(Long.toBinaryString(nm0Var.f405758h), 2).toString() : null;
                    LinkedList<mm0> linkedList2 = new LinkedList();
                    Iterator it5 = iVar.f148439b.f394908e.iterator();
                    while (it5.hasNext()) {
                        mm0 mm0Var = (mm0) it5.next();
                        if (nm0Var == null || (!com.tencent.mm.sdk.platformtools.x8.K0(string) && mm0Var.f405019d.contains(string))) {
                            linkedList2.add(mm0Var);
                        }
                    }
                    LinkedList linkedList3 = new LinkedList();
                    for (mm0 mm0Var2 : linkedList2) {
                        if (mm0Var2.f405020e.size() == 0) {
                            z16 = false;
                            break;
                        }
                        HashSet hashSet = new HashSet();
                        Iterator it6 = linkedList.iterator();
                        while (it6.hasNext()) {
                            hashSet.add(Long.valueOf(((nm0) it6.next()).f405758h));
                        }
                        Iterator it7 = mm0Var2.f405020e.iterator();
                        while (it7.hasNext()) {
                            if (!hashSet.contains(Long.valueOf(((nm0) it7.next()).f405758h))) {
                                z16 = false;
                                break;
                            }
                        }
                        z16 = true;
                        if (z16) {
                            linkedList3.add(mm0Var2);
                        }
                    }
                    if (linkedList3.size() > 0) {
                        Collections.sort(linkedList3, new h(iVar));
                        i17 = 0;
                        iVar.f148438a = (mm0) linkedList3.get(0);
                    } else {
                        i17 = 0;
                        iVar.f148438a = null;
                    }
                }
                mm0 mm0Var3 = remittanceBusiUI.R1.f148438a;
                HashSet hashSet2 = new HashSet();
                if (mm0Var3 != null) {
                    Iterator it8 = mm0Var3.f405020e.iterator();
                    while (it8.hasNext()) {
                        hashSet2.add(Long.valueOf(((nm0) it8.next()).f405758h));
                    }
                }
                HashMap map = new HashMap();
                Iterator it9 = list.iterator();
                int i18 = i17;
                while (it9.hasNext()) {
                    if (hashSet2.contains(Long.valueOf(((nm0) it9.next()).f405758h))) {
                        map.put(Integer.valueOf(i18), Boolean.TRUE);
                    } else {
                        map.put(Integer.valueOf(i18), Boolean.FALSE);
                    }
                    if (i18 == i16) {
                        map.put(Integer.valueOf(i18), Boolean.valueOf(zContains));
                    }
                    i18++;
                }
                com.tencent.mm.ui.widget.picker.m0 m0Var2 = o0Var.f198915n;
                if (m0Var2 != null) {
                    m0Var2.f198890e = map;
                    m0Var2.notifyDataSetChanged();
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$28 */
    class AnonymousClass28 implements com.tencent.mm.ui.widget.picker.n0 {
        public AnonymousClass28() {
        }

        @Override // com.tencent.mm.ui.widget.picker.n0
        public void a(boolean z16, ArrayList arrayList) {
            if (z16) {
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                mm0 mm0Var = remittanceBusiUI.R1.f148438a;
                Object[] objArr = new Object[1];
                objArr[0] = mm0Var == null ? "" : com.tencent.mm.plugin.remittance.model.a.c(mm0Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onFavorSelected %s ", objArr);
                remittanceBusiUI.p7();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$29 */
    public class AnonymousClass29 implements Runnable {
        public AnonymousClass29() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.Q1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "busi_resp is null", null);
                com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
                if (nVar != null) {
                    nVar.f147598n = true;
                    return;
                }
                return;
            }
            double dF7 = remittanceBusiUI.f7();
            remittanceBusiUI.U = dF7;
            int iRound = (int) Math.round(dF7 * 100.0d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "update updateBilling %s", Integer.valueOf(iRound));
            if (iRound > 0) {
                remittanceBusiUI.f147906p.setText(R.string.hyn);
                com.tencent.mm.plugin.remittance.model.n nVar2 = remittanceBusiUI.X1;
                remittanceBusiUI.doSceneProgress(nVar2, nVar2.f147594g != null);
            } else {
                remittanceBusiUI.X1.f147598n = true;
                remittanceBusiUI.Z6(remittanceBusiUI.Q1.f147448f);
                com.tencent.mm.plugin.remittance.model.n nVar3 = remittanceBusiUI.X1;
                if (nVar3 != null) {
                    nVar3.f147598n = true;
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$3 */
    class AnonymousClass3 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (!remittanceBusiUI.needConfirmFinish()) {
                remittanceBusiUI.finish();
                return true;
            }
            remittanceBusiUI.hideVKB();
            remittanceBusiUI.showDialog(1000);
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$30 */
    class AnonymousClass30 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.modelbase.n1 f147971d;

        public AnonymousClass30(com.tencent.mm.modelbase.n1 n1Var) {
            n1Var = n1Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            int i17 = ((com.tencent.mm.plugin.remittance.model.q) n1Var).f147648e.H;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (i17 == 1) {
                r1.d();
                if (q1.f148592a.b()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceBusiUI", "finish finishRemitF2fDCodeAndLMRemindUI", null);
                }
                RemittanceBusiUI.this.finish();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$31 */
    class AnonymousClass31 implements DialogInterface.OnClickListener {
        public AnonymousClass31(RemittanceBusiUI remittanceBusiUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$32 */
    class AnonymousClass32 implements DialogInterface.OnClickListener {
        public AnonymousClass32(RemittanceBusiUI remittanceBusiUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$33 */
    class AnonymousClass33 extends IRemitBusiJumpItemCallback<Double> {

        /* renamed from: b */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147973b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass33(com.tencent.mm.plugin.remittance.model.q qVar) {
            super();
            qVar = qVar;
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public void a(Object obj) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "amount_remind_win dialog onClick!", null);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (!remittanceBusiUI.f147920t1) {
                remittanceBusiUI.A.setText("");
                remittanceBusiUI.U = 0.0d;
            }
            r1.d();
            r1 r1Var = q1.f148592a;
            if (r1Var.c() != null) {
                r1.d();
                boolean z16 = r1Var.c() instanceof RemittanceBusiUI;
                com.tencent.mm.plugin.remittance.model.q qVar = qVar;
                if (z16) {
                    remittanceBusiUI.k7(3, qVar);
                    remittanceBusiUI.f147895i2 = true;
                } else {
                    r1.d();
                    if (r1Var.c() instanceof RemittanceF2fLargeMoneyUI) {
                        remittanceBusiUI.k7(11, qVar);
                    }
                }
            }
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public /* bridge */ /* synthetic */ void c(Object obj) {
        }

        @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.IRemitBusiJumpItemCallback, com.tencent.mm.wallet_core.model.e0
        public void d(Object obj) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "amount_remind_win dialog close and reset!", null);
        }

        @Override // com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.IRemitBusiJumpItemCallback, com.tencent.mm.wallet_core.model.e0
        public void e(Object obj) {
            r1.d();
            r1 r1Var = q1.f148592a;
            Context contextC = r1Var.c();
            if (contextC == null || (contextC instanceof RemittanceBusiUI)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "finish RemittanceBusiUI", null);
                RemittanceBusiUI.this.finish();
            } else {
                r1.d();
                if (r1Var.b()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceBusiUI", "finish finishRemitF2fDCodeAndLMRemindUI", null);
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$34 */
    class AnonymousClass34 extends IRemitBusiJumpItemCallback<Double> {

        /* renamed from: b */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147975b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass34(com.tencent.mm.plugin.remittance.model.q qVar) {
            super();
            qVar = qVar;
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public /* bridge */ /* synthetic */ void a(Object obj) {
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public void c(Object obj) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            long jRound = Math.round(remittanceBusiUI.U * 100.0d);
            Long lValueOf = Long.valueOf(jRound);
            com.tencent.mm.plugin.remittance.model.q qVar = qVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "amount_remind_win dialog continue ! (oriTotalAmt:%s newAmt:%s)", lValueOf, Integer.valueOf(qVar.f147652i));
            r1.d();
            r1 r1Var = q1.f148592a;
            Context contextC = r1Var.c();
            if (contextC != null && (contextC instanceof RemittanceF2fLargeMoneyUI)) {
                int i16 = qVar.f147652i;
                if (!com.tencent.mm.sdk.platformtools.x8.B0(jRound, i16)) {
                    remittanceBusiUI.U = i16 / 100.0d;
                    remittanceBusiUI.A.setText(remittanceBusiUI.U + "");
                }
            }
            if (((WalletBaseUI) remittanceBusiUI).mKindaEnable) {
                RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = remittanceBusiUI.f147891g2;
                if (remittanceF2fDynamicCodeUI != null) {
                    remittanceF2fDynamicCodeUI.showSafeProgress();
                } else {
                    remittanceBusiUI.showLoading();
                }
            }
            r1.d();
            if (r1Var.c() != null) {
                r1.d();
                if (r1Var.c() instanceof RemittanceBusiUI) {
                    remittanceBusiUI.k7(2, qVar);
                } else {
                    r1.d();
                    if (r1Var.c() instanceof RemittanceF2fLargeMoneyUI) {
                        remittanceBusiUI.k7(10, qVar);
                    }
                }
            }
            remittanceBusiUI.o7(qVar);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$35 */
    public class AnonymousClass35 extends w95.c {
        public AnonymousClass35() {
        }

        @Override // w95.c
        public void a(w95.d dVar) {
            if (dVar instanceof com.tencent.mm.plugin.remittance.model.t) {
                String str = ((com.tencent.mm.plugin.remittance.model.t) dVar).f147709i;
                int i16 = RemittanceBusiUI.M2;
                RemittanceBusiUI.this.b7(true, str);
            }
        }

        @Override // w95.c
        public boolean b(int i16, int i17, w95.d dVar) {
            com.tencent.mm.plugin.remittance.model.t tVar = (com.tencent.mm.plugin.remittance.model.t) dVar;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            int i18 = remittanceBusiUI.H1;
            if (i18 != 0) {
                int i19 = remittanceBusiUI.J1;
                if (i19 >= i18) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mZero_start_time %s >= mZero_try_time %s say bye bye", Integer.valueOf(i19), Integer.valueOf(remittanceBusiUI.H1));
                } else {
                    ZeroCallBack zeroCallBack = remittanceBusiUI.A2;
                    zeroCallBack.f148026d = tVar;
                    if (i16 != 0 || i17 != 0) {
                        int i26 = i19 + 1;
                        remittanceBusiUI.J1 = i26;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mZero_try_interval_ms  mZero_start_time %s mZero_try_interval_ms %s", Integer.valueOf(i26), Integer.valueOf(remittanceBusiUI.I1));
                        com.tencent.mm.sdk.platformtools.x3.l(zeroCallBack);
                        int i27 = remittanceBusiUI.I1;
                        com.tencent.mm.sdk.platformtools.x3.i(zeroCallBack, i27 >= 0 ? i27 : 0L);
                        return true;
                    }
                    int i28 = tVar.f147705e.f405039d;
                    if (i28 != 0 && i28 != 0 && tVar.f147707g) {
                        int i29 = i19 + 1;
                        remittanceBusiUI.J1 = i29;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mZero_try_interval_ms  mZero_start_time %s mZero_try_interval_ms %s", Integer.valueOf(i29), Integer.valueOf(remittanceBusiUI.I1));
                        com.tencent.mm.sdk.platformtools.x3.l(zeroCallBack);
                        int i36 = remittanceBusiUI.I1;
                        com.tencent.mm.sdk.platformtools.x3.i(zeroCallBack, i36 >= 0 ? i36 : 0L);
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$36 */
    public class AnonymousClass36 extends IListener<BusiF2fPaySuccEvent> {
        public AnonymousClass36(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1359897903;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            BusiF2fPaySuccEvent busiF2fPaySuccEvent = (BusiF2fPaySuccEvent) iEvent;
            if (!(busiF2fPaySuccEvent instanceof BusiF2fPaySuccEvent) || !busiF2fPaySuccEvent.f51362g.f212887c) {
                return false;
            }
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.f147893h2 = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode", null);
            remittanceBusiUI.f147884c2 = false;
            com.tencent.mm.sdk.platformtools.x3.i(remittanceBusiUI.f147934x2, 300L);
            int i16 = remittanceBusiUI.f147885d2;
            dl.g1 g1Var = busiF2fPaySuccEvent.f51362g;
            if (i16 == 3) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode and mRequestCode is REQUEST_CODE_PAY_DYNAMIC_CODE", null);
                RemittanceBusiUI.P6(RemittanceBusiUI.this, g1Var.f212888d == 1, g1Var.f212886b, g1Var.f212889e, g1Var.f212885a, g1Var.f212891g, busiF2fPaySuccEvent);
            } else if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode and mRequestCode is REQUEST_CODE_PAY", null);
                RemittanceBusiUI.P6(RemittanceBusiUI.this, g1Var.f212888d == 1, g1Var.f212886b, g1Var.f212889e, g1Var.f212885a, g1Var.f212891g, busiF2fPaySuccEvent);
            } else if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode and mRequestCode is REQUEST_CODE_ZERO_PAY", null);
            }
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$37 */
    class AnonymousClass37 implements Runnable {
        public AnonymousClass37() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "click kinda finish button", null);
            RemittanceBusiUI.this.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$38 */
    class AnonymousClass38 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147980d;

        public AnonymousClass38(com.tencent.mm.plugin.remittance.model.q qVar) {
            qVar = qVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.plugin.remittance.model.q qVar = qVar;
            String str = qVar.f147648e.f400074i;
            int i17 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.j7(1, 3, str);
            if (remittanceBusiUI.m7(qVar)) {
                remittanceBusiUI.r7();
                return;
            }
            if (((WalletBaseUI) remittanceBusiUI).mKindaEnable) {
                RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = remittanceBusiUI.f147891g2;
                if (remittanceF2fDynamicCodeUI != null) {
                    remittanceF2fDynamicCodeUI.showSafeProgress();
                } else {
                    remittanceBusiUI.showLoading();
                }
            }
            remittanceBusiUI.o7(qVar);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$39 */
    class AnonymousClass39 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147982d;

        public AnonymousClass39(com.tencent.mm.plugin.remittance.model.q qVar) {
            qVar = qVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            int i17 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.r7();
            remittanceBusiUI.j7(1, 2, qVar.f147648e.f400074i);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$4 */
    class AnonymousClass4 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ boolean f147984d;

        public AnonymousClass4(boolean z16) {
            z = z16;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (z) {
                RemittanceBusiUI.this.A.getContentEt().requestFocus();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$40 */
    class AnonymousClass40 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147986d;

        public AnonymousClass40(com.tencent.mm.plugin.remittance.model.q qVar) {
            qVar = qVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            com.tencent.mm.plugin.remittance.model.q qVar = qVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "goto h5: %s", qVar.f147648e.f400073h.f398507f);
            com.tencent.mm.wallet_core.ui.r1.Y(RemittanceBusiUI.this.getContext(), qVar.f147648e.f400073h.f398507f, false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$41 */
    class AnonymousClass41 implements DialogInterface.OnClickListener {
        public AnonymousClass41(RemittanceBusiUI remittanceBusiUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$42 */
    public class AnonymousClass42 extends IListener<F2fDynamicStartPayEvent> {
        public AnonymousClass42(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1113934945;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            String strL2;
            F2fDynamicStartPayEvent f2fDynamicStartPayEvent = (F2fDynamicStartPayEvent) iEvent;
            if (f2fDynamicStartPayEvent.f51570g.f212915c == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 4, 2);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 5, 2);
            }
            dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
            String str = g9Var.f212913a;
            RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = (RemittanceF2fDynamicCodeUI) g9Var.f212916d;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.f147891g2 = remittanceF2fDynamicCodeUI;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do place order %s", str);
            if (remittanceBusiUI.Q1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "doPlaceOrder busi_resp is null", null);
                return false;
            }
            if (remittanceBusiUI.f147893h2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "is under payment, skip busif2fplaceorder", null);
                return false;
            }
            if (!remittanceBusiUI.f147920t1) {
                remittanceBusiUI.hideWcKb();
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBusiUI.V)) {
                strL2 = "";
            } else {
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(remittanceBusiUI.V);
                if (d3VarQ != null) {
                    strL2 = d3VarQ.l2();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "can not found contact for user::" + remittanceBusiUI.V + "", null);
                    strL2 = "";
                }
            }
            remittanceBusiUI.c7((int) Math.round(remittanceBusiUI.U * 100.0d), remittanceBusiUI.R1.f148439b, true, f2fDynamicStartPayEvent, str, strL2, "");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$43 */
    public class AnonymousClass43 extends IListener<RemittanceBusiUIF2fDynamicActivityResultEvent> {
        public AnonymousClass43(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1974892094;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            rq rqVar;
            RemittanceBusiUIF2fDynamicActivityResultEvent remittanceBusiUIF2fDynamicActivityResultEvent = (RemittanceBusiUIF2fDynamicActivityResultEvent) iEvent;
            if (remittanceBusiUIF2fDynamicActivityResultEvent != null && (rqVar = remittanceBusiUIF2fDynamicActivityResultEvent.f52022g) != null) {
                boolean z16 = rqVar.f214011a;
                int i16 = rqVar.f214012b;
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.C2 = false;
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "savePayInfo isOk = true", null);
                    remittanceBusiUI.D2 = 1;
                } else {
                    remittanceBusiUI.D2 = i16;
                    remittanceBusiUI.E2 = remittanceBusiUI.U;
                    remittanceBusiUI.F2 = remittanceBusiUI.Y;
                    remittanceBusiUI.G2 = remittanceBusiUI.f147926v1;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "savePayInfoByDynamic() mLastPayResult:%s mLastTotalAmt:%s mLastPayerDesc:%s mLastF2fId:%s", Double.valueOf(remittanceBusiUI.E2), Double.valueOf(remittanceBusiUI.E2), remittanceBusiUI.F2, remittanceBusiUI.G2);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$44 */
    public class AnonymousClass44 extends IListener<F2fDynamicResultEvent> {
        public AnonymousClass44(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1015124600;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI.this.r7();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$45 */
    public class AnonymousClass45 extends IListener<WalletRealNameResultNotifyEvent> {
        public AnonymousClass45(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 323604482;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            EditText editText;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.K2.dead();
            if (((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a != -1 || (editText = ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.f200464y) == null) {
                return false;
            }
            editText.dispatchKeyEvent(new KeyEvent(1, 66));
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$46 */
    public class AnonymousClass46 extends IListener<F2fLargeMoneyPayEvent> {
        public AnonymousClass46(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1303135487;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.k7(7, remittanceBusiUI.f147901m2);
            dl.h9 h9Var = ((F2fLargeMoneyPayEvent) iEvent).f51571g;
            int i16 = h9Var.f213012b;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do place order by large money remind ui mQrcodeId\uff1a%s\uff0cevent.data.qrCode\uff1a%s", remittanceBusiUI.T, h9Var.f213013c);
            if (remittanceBusiUI.Q1 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "doPlaceOrder busi_resp is null", null);
                return false;
            }
            if (!remittanceBusiUI.f147920t1) {
                remittanceBusiUI.hideWcKb();
            }
            if (!remittanceBusiUI.T.equals(h9Var.f213013c)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "mQrcodeId != event.data.qrCode,return", null);
                return false;
            }
            remittanceBusiUI.c7(h9Var.f213012b, remittanceBusiUI.R1.f148439b, false, null, "", "", h9Var.f213011a);
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$47 */
    class AnonymousClass47 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass47() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(15235, 3);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.f147907p0 == 56) {
                g0Var.c(19821, 7, remittanceBusiUI.f147903n2, 0);
            }
            RemittanceBusiUI.M6(remittanceBusiUI);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$48 */
    class AnonymousClass48 implements z {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147994a;

        /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$48$1 */
        class AnonymousClass1 extends al3.a {

            /* renamed from: a */
            public final /* synthetic */ String f147996a;

            public AnonymousClass1(String str) {
                str = str;
            }

            @Override // com.tencent.mm.wallet_core.model.e0
            public void c(Object obj) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog right button click jumpItem.action:continue", null);
                AnonymousClass48 anonymousClass48 = AnonymousClass48.this;
                RemittanceBusiUI.T6(RemittanceBusiUI.this, str, qVar.f147648e.L.f400407i);
            }

            @Override // al3.a, com.tencent.mm.wallet_core.model.e0
            public void d(Object obj) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog right button click jumpItem.action:close", null);
            }

            @Override // com.tencent.mm.wallet_core.model.e0
            public void f(Object obj) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog right button click jumpItem.action:exit", null);
                RemittanceBusiUI.S6(RemittanceBusiUI.this);
            }
        }

        /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$48$2 */
        class AnonymousClass2 extends al3.a {
            public AnonymousClass2() {
            }

            @Override // com.tencent.mm.wallet_core.model.e0
            public void c(Object obj) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog left button click jumpItem.action\uff1acontinue", null);
            }

            @Override // al3.a, com.tencent.mm.wallet_core.model.e0
            public void d(Object obj) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog left button click jumpItem.action\uff1aclose", null);
            }

            @Override // com.tencent.mm.wallet_core.model.e0
            public void f(Object obj) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog left button click jumpItem.action:exit", null);
                RemittanceBusiUI.S6(RemittanceBusiUI.this);
            }
        }

        public AnonymousClass48(com.tencent.mm.plugin.remittance.model.q qVar) {
            qVar = qVar;
        }

        @Override // com.tencent.mm.plugin.remittance.ui.z
        public void onCancel() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "showNameVerifyDialog onCancel()", null);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.hideVKB();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            com.tencent.mm.plugin.remittance.model.q qVar = qVar;
            g0Var.c(19229, 1, Integer.valueOf(qVar.f147648e.L.f400408m), 0, remittanceBusiUI.T);
            com.tencent.mm.wallet_core.model.f0.c(remittanceBusiUI, qVar.f147648e.L.f400404f, null, new al3.a() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.48.2
                public AnonymousClass2() {
                }

                @Override // com.tencent.mm.wallet_core.model.e0
                public void c(Object obj) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog left button click jumpItem.action\uff1acontinue", null);
                }

                @Override // al3.a, com.tencent.mm.wallet_core.model.e0
                public void d(Object obj) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog left button click jumpItem.action\uff1aclose", null);
                }

                @Override // com.tencent.mm.wallet_core.model.e0
                public void f(Object obj) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog left button click jumpItem.action:exit", null);
                    RemittanceBusiUI.S6(RemittanceBusiUI.this);
                }
            });
        }

        @Override // com.tencent.mm.plugin.remittance.ui.z
        public void onINputName(String str) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "showNameVerifyDialog onINputName() name:%s", str);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.hideVKB();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            com.tencent.mm.plugin.remittance.model.q qVar = qVar;
            g0Var.c(19229, 0, Integer.valueOf(qVar.f147648e.L.f400408m), 0, remittanceBusiUI.T);
            com.tencent.mm.wallet_core.model.f0.c(remittanceBusiUI, qVar.f147648e.L.f400405g, null, new al3.a() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.48.1

                /* renamed from: a */
                public final /* synthetic */ String f147996a;

                public AnonymousClass1(String str2) {
                    str = str2;
                }

                @Override // com.tencent.mm.wallet_core.model.e0
                public void c(Object obj) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog right button click jumpItem.action:continue", null);
                    AnonymousClass48 anonymousClass48 = AnonymousClass48.this;
                    RemittanceBusiUI.T6(RemittanceBusiUI.this, str, qVar.f147648e.L.f400407i);
                }

                @Override // al3.a, com.tencent.mm.wallet_core.model.e0
                public void d(Object obj) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog right button click jumpItem.action:close", null);
                }

                @Override // com.tencent.mm.wallet_core.model.e0
                public void f(Object obj) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " showNameVerifyDialog right button click jumpItem.action:exit", null);
                    RemittanceBusiUI.S6(RemittanceBusiUI.this);
                }
            });
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$49 */
    class AnonymousClass49 implements DialogInterface.OnClickListener {
        public AnonymousClass49() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i17) {
            int i18 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI2 = RemittanceBusiUI.this;
            remittanceBusiUI2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "callBackCancel()", null);
            BusiF2fPaySuccEvent busiF2fPaySuccEvent2 = new BusiF2fPaySuccEvent();
            busiF2fPaySuccEvent2.f51362g.f212890f = 4;
            busiF2fPaySuccEvent2.e();
            remittanceBusiUI2.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$5 */
    class AnonymousClass5 implements View.OnFocusChangeListener {
        public AnonymousClass5() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            if (z16) {
                RemittanceBusiUI.this.showNormalStWcKb();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$50 */
    class AnonymousClass50 implements DialogInterface.OnClickListener {
        public AnonymousClass50(RemittanceBusiUI remittanceBusiUI2) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i17) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$51 */
    class AnonymousClass51 implements Runnable {
        public AnonymousClass51() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceBusiUI.f147915r2.getLayoutParams();
            layoutParams.width = remittanceBusiUI.f147924u2.getRight() + is4.a.b(remittanceBusiUI.getContext(), 8);
            layoutParams.height = is4.a.b(remittanceBusiUI.getContext(), 36);
            remittanceBusiUI.f147915r2.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) remittanceBusiUI.f147909p2.getLayoutParams();
            layoutParams2.addRule(3, R.id.lv0);
            layoutParams2.topMargin = is4.a.b(remittanceBusiUI.getContext(), 16);
            remittanceBusiUI.f147909p2.setLayoutParams(layoutParams2);
            remittanceBusiUI.l7(0);
            remittanceBusiUI.f147918s2.setMaxWidth((((remittanceBusiUI.f147912q2.getWidth() - is4.a.b(remittanceBusiUI.getContext(), 20)) - is4.a.b(remittanceBusiUI.getContext(), 8)) - is4.a.b(remittanceBusiUI.getContext(), 12)) - is4.a.b(remittanceBusiUI.getContext(), 16));
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$52 */
    /* loaded from: classes4.dex */
    class AnonymousClass52 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ cu6 f148002d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass52(cu6 cu6Var) {
            super(false);
            cu6Var = cu6Var;
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            cu6 cu6Var = cu6Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " click option item : %s ,type:%s", cu6Var.f396781d, Integer.valueOf(cu6Var.f396782e.f395113d));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 2, 2);
            au6 au6Var = cu6Var.f396782e;
            int i16 = au6Var.f395113d;
            if (i16 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " textInfo.jumpInfo.url \uff1a%s", au6Var.f395114e);
                com.tencent.mm.wallet_core.ui.r1.Y(RemittanceBusiUI.this.getContext(), cu6Var.f396782e.f395114e, false);
            } else if (i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " textInfo.jumpInfo.username \uff1a%s", au6Var.f395115f);
                au6 au6Var2 = cu6Var.f396782e;
                com.tencent.mm.wallet_core.ui.r1.d0(au6Var2.f395115f, au6Var2.f395116g, 0, 1000);
            } else if (i16 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "unknow text info type", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", " text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$53 */
    class AnonymousClass53 implements TextWatcher {
        public AnonymousClass53() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (!remittanceBusiUI.N1 || remittanceBusiUI.K.getVisibility() != 0 || editable.length() <= 0 || remittanceBusiUI.U <= 0.0d) {
                remittanceBusiUI.K.setEnabled(false);
            } else {
                remittanceBusiUI.K.setEnabled(true);
            }
            if (editable.length() > 0) {
                remittanceBusiUI.Y = editable.toString();
            } else {
                remittanceBusiUI.Y = "";
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$54 */
    /* loaded from: classes6.dex */
    class AnonymousClass54 implements View.OnFocusChangeListener {
        public AnonymousClass54() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            boolean zIsFocused = view.isFocused();
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (zIsFocused) {
                remittanceBusiUI.F.setHint("");
                ((InputMethodManager) remittanceBusiUI.getContext().getSystemService("input_method")).showSoftInput(remittanceBusiUI.F, 0);
            } else {
                if (remittanceBusiUI.F.getText().length() > 0) {
                    return;
                }
                remittanceBusiUI.F.setHint(remittanceBusiUI.O1);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$55 */
    class AnonymousClass55 implements com.tencent.mm.wallet_core.ui.z {
        public AnonymousClass55() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z
        public void onClick(View view) {
            RemittanceBusiUI.U6(RemittanceBusiUI.this);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$56 */
    class AnonymousClass56 implements com.tencent.mm.wallet_core.ui.z {
        public AnonymousClass56() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z
        public void onClick(View view) {
            RemittanceBusiUI.U6(RemittanceBusiUI.this);
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$57 */
    class AnonymousClass57 implements g7 {
        public AnonymousClass57() {
        }

        @Override // com.tencent.mm.plugin.remittance.ui.g7
        public void onResult(boolean z16, String str, String str2) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (!z16) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    remittanceBusiUI.Y = "";
                } else {
                    remittanceBusiUI.Y = str;
                }
                int i16 = RemittanceBusiUI.M2;
                remittanceBusiUI.s7();
            }
            remittanceBusiUI.A.p();
            remittanceBusiUI.showNormalStWcKb();
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$58 */
    class AnonymousClass58 implements View.OnTouchListener {

        /* renamed from: d */
        public final /* synthetic */ boolean f148009d;

        public AnonymousClass58(boolean z16) {
            z = z16;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            boolean z16 = z;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (z16) {
                remittanceBusiUI.handleKeyboardTouchEvent(motionEvent);
            } else if (((WalletBaseUI) remittanceBusiUI).mWcKeyboard != null && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.isShown() && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.q()) {
                ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.i();
            }
            remittanceBusiUI.hideTenpayKB();
            remittanceBusiUI.hideVKB();
            remittanceBusiUI.A.getContentEt().clearFocus();
            if (remittanceBusiUI.N1) {
                remittanceBusiUI.F.clearFocus();
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$6 */
    class AnonymousClass6 implements TextWatcher {
        public AnonymousClass6() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.f147906p.setTextColor(remittanceBusiUI.getContext().getResources().getColor(R.color.FG_2));
            remittanceBusiUI.u7();
            if (remittanceBusiUI.S == 32) {
                BusiRemittanceResp busiRemittanceResp = remittanceBusiUI.Q1;
                remittanceBusiUI.q7(null, null, busiRemittanceResp == null ? 400 : busiRemittanceResp.f147459t);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$7 */
    class AnonymousClass7 implements nt0.y7 {
        public AnonymousClass7() {
        }

        @Override // nt0.y7
        public void a(String str, boolean z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "getContact %s", Boolean.valueOf(z16));
            int i16 = RemittanceBusiUI.M2;
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            remittanceBusiUI.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(remittanceBusiUI.new AnonymousClass13());
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$8 */
    class AnonymousClass8 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$8$1 */
        class AnonymousClass1 implements com.tencent.mm.plugin.remittance.model.e {
            public AnonymousClass1() {
            }

            @Override // com.tencent.mm.plugin.remittance.model.e
            public void a(List list) {
                RemittanceBusiUI.L6(RemittanceBusiUI.this);
            }
        }

        /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$8$2 */
        class AnonymousClass2 implements com.tencent.mm.plugin.remittance.model.e {
            public AnonymousClass2() {
            }

            @Override // com.tencent.mm.plugin.remittance.model.e
            public void a(List list) {
                RemittanceBusiUI.L6(RemittanceBusiUI.this);
            }
        }

        public AnonymousClass8() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(15235, 5);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            if (remittanceBusiUI.f147907p0 == 56) {
                g0Var.c(19821, 8, remittanceBusiUI.f147903n2, 0);
            }
            if (!remittanceBusiUI.f147920t1) {
                remittanceBusiUI.U = remittanceBusiUI.f7();
            }
            if (remittanceBusiUI.U <= 0.0d) {
                tw4.u7.makeText(remittanceBusiUI.getContext(), R.string.kfm, 0).show();
                return;
            }
            long jE7 = remittanceBusiUI.e7();
            Object[] objArr = new Object[3];
            com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
            objArr[0] = nVar;
            String str = "";
            if (nVar != null) {
                str = remittanceBusiUI.X1.f147596i + "";
            }
            objArr[1] = str;
            objArr[2] = Boolean.valueOf(remittanceBusiUI.V1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mPayBtn onClick %s  isFinish:%s getFavorFlag: %s", objArr);
            if (remittanceBusiUI.S != 32) {
                RemittanceBusiUI.L6(remittanceBusiUI);
                return;
            }
            if (!remittanceBusiUI.V1) {
                RemittanceBusiUI.L6(remittanceBusiUI);
                return;
            }
            com.tencent.mm.plugin.remittance.model.n nVar2 = remittanceBusiUI.X1;
            if (nVar2 == null || nVar2.f147599o != ((int) jE7)) {
                remittanceBusiUI.q7(new com.tencent.mm.plugin.remittance.model.e() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.8.2
                    public AnonymousClass2() {
                    }

                    @Override // com.tencent.mm.plugin.remittance.model.e
                    public void a(List list) {
                        RemittanceBusiUI.L6(RemittanceBusiUI.this);
                    }
                }, null, 0);
                return;
            }
            if (nVar2 != null && nVar2.f147596i) {
                RemittanceBusiUI.L6(remittanceBusiUI);
            } else if (nVar2 != null) {
                nVar2.f147594g = new com.tencent.mm.plugin.remittance.model.e() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.8.1
                    public AnonymousClass1() {
                    }

                    @Override // com.tencent.mm.plugin.remittance.model.e
                    public void a(List list) {
                        RemittanceBusiUI.L6(RemittanceBusiUI.this);
                    }
                };
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$9 */
    class AnonymousClass9 implements TextView.OnEditorActionListener {

        /* renamed from: d */
        public final /* synthetic */ View.OnClickListener f148016d;

        public AnonymousClass9(View.OnClickListener onClickListener) {
            onClickListener = onClickListener;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
            if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "click enter", null);
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                if (remittanceBusiUI.N1) {
                    remittanceBusiUI.hideWcKb();
                    remittanceBusiUI.F.requestFocus();
                    InputMethodManager inputMethodManager = (InputMethodManager) remittanceBusiUI.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(remittanceBusiUI.F, 0);
                    }
                } else {
                    onClickListener.onClick(null);
                }
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public abstract class IRemitBusiJumpItemCallback<InputType> implements com.tencent.mm.wallet_core.model.e0 {
        public IRemitBusiJumpItemCallback() {
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public int b() {
            return 1072;
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public void d(Object obj) {
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public void e(Object obj) {
        }

        @Override // com.tencent.mm.wallet_core.model.e0
        public void f(Object obj) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.ui.LauncherUI"));
            intent.addFlags(67108864);
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(remittanceBusiUI, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$IRemitBusiJumpItemCallback", "onExit", "(Ljava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            remittanceBusiUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(remittanceBusiUI, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$IRemitBusiJumpItemCallback", "onExit", "(Ljava/lang/Object;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    public class MoneyFontSize {

        /* renamed from: a */
        public final float f148019a;

        /* renamed from: b */
        public final float f148020b;

        /* renamed from: c */
        public TenpaySecureEditText f148021c;

        /* renamed from: d */
        public TextView f148022d;

        /* renamed from: e */
        public View f148023e;

        /* renamed from: f */
        public RelativeLayout f148024f;

        public MoneyFontSize(int i16, int i17, float f16) {
            this.f148019a = i16;
            this.f148020b = i17;
        }

        public void a() {
            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
            TextView textView = remittanceBusiUI.f147892h;
            float f16 = this.f148020b;
            textView.setTextSize(1, f16);
            TextView textView2 = remittanceBusiUI.G;
            float f17 = this.f148019a;
            textView2.setTextSize(1, f17);
            if (this.f148022d == null) {
                this.f148022d = (TextView) remittanceBusiUI.A.findViewById(R.id.pf5);
            }
            TextView textView3 = this.f148022d;
            if (textView3 != null) {
                textView3.setTextSize(f17);
            }
            if (this.f148021c == null) {
                this.f148021c = (TenpaySecureEditText) remittanceBusiUI.A.findViewById(R.id.pbn);
            }
            TenpaySecureEditText tenpaySecureEditText = this.f148021c;
            if (tenpaySecureEditText != null) {
                tenpaySecureEditText.setTextSize(f16);
            }
            if (this.f148023e == null) {
                this.f148023e = this.f148021c.findViewById(R.id.jq3);
            }
            View view = this.f148023e;
            if (view != null) {
                view.setMinimumHeight(com.tencent.mm.sdk.platformtools.j.d(remittanceBusiUI, remittanceBusiUI.Z1.f148020b));
            }
            if (this.f148024f == null) {
                this.f148024f = (RelativeLayout) remittanceBusiUI.findViewById(R.id.pco);
            }
            RelativeLayout relativeLayout = this.f148024f;
            if (relativeLayout != null) {
                ((LinearLayout.LayoutParams) relativeLayout.getLayoutParams()).topMargin = com.tencent.mm.sdk.platformtools.j.d(remittanceBusiUI, 8.0f);
            }
        }
    }

    public class ZeroCallBack implements Runnable {

        /* renamed from: d */
        public w95.d f148026d;

        public ZeroCallBack() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w95.c cVar = RemittanceBusiUI.this.f147941z2;
            w95.d dVar = this.f148026d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IDelayQueryOrder", "doScene rtType %s", Integer.valueOf(cVar.f390008e));
            rg0.j1.i();
            rg0.j1.n().f345592b.a(cVar.f390008e, cVar);
            cVar.a(dVar);
        }
    }

    public RemittanceBusiUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.B2 = new IListener<BusiF2fPaySuccEvent>(b0Var) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.36
            public AnonymousClass36(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1359897903;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BusiF2fPaySuccEvent busiF2fPaySuccEvent = (BusiF2fPaySuccEvent) iEvent;
                if (!(busiF2fPaySuccEvent instanceof BusiF2fPaySuccEvent) || !busiF2fPaySuccEvent.f51362g.f212887c) {
                    return false;
                }
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.f147893h2 = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode", null);
                remittanceBusiUI.f147884c2 = false;
                com.tencent.mm.sdk.platformtools.x3.i(remittanceBusiUI.f147934x2, 300L);
                int i16 = remittanceBusiUI.f147885d2;
                dl.g1 g1Var = busiF2fPaySuccEvent.f51362g;
                if (i16 == 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode and mRequestCode is REQUEST_CODE_PAY_DYNAMIC_CODE", null);
                    RemittanceBusiUI.P6(RemittanceBusiUI.this, g1Var.f212888d == 1, g1Var.f212886b, g1Var.f212889e, g1Var.f212885a, g1Var.f212891g, busiF2fPaySuccEvent);
                } else if (i16 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode and mRequestCode is REQUEST_CODE_PAY", null);
                    RemittanceBusiUI.P6(RemittanceBusiUI.this, g1Var.f212888d == 1, g1Var.f212886b, g1Var.f212889e, g1Var.f212885a, g1Var.f212891g, busiF2fPaySuccEvent);
                } else if (i16 == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "BusiF2fPaySuccEvent and isKindaScanQRCode and mRequestCode is REQUEST_CODE_ZERO_PAY", null);
                }
                return true;
            }
        };
        this.C2 = true;
        this.D2 = 0;
        this.E2 = 0.0d;
        this.G2 = "";
        this.H2 = new IListener<F2fDynamicStartPayEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.42
            public AnonymousClass42(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1113934945;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String strL2;
                F2fDynamicStartPayEvent f2fDynamicStartPayEvent = (F2fDynamicStartPayEvent) iEvent;
                if (f2fDynamicStartPayEvent.f51570g.f212915c == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 4, 2);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 5, 2);
                }
                dl.g9 g9Var = f2fDynamicStartPayEvent.f51570g;
                String str = g9Var.f212913a;
                RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = (RemittanceF2fDynamicCodeUI) g9Var.f212916d;
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.f147891g2 = remittanceF2fDynamicCodeUI;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do place order %s", str);
                if (remittanceBusiUI.Q1 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "doPlaceOrder busi_resp is null", null);
                    return false;
                }
                if (remittanceBusiUI.f147893h2) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "is under payment, skip busif2fplaceorder", null);
                    return false;
                }
                if (!remittanceBusiUI.f147920t1) {
                    remittanceBusiUI.hideWcKb();
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBusiUI.V)) {
                    strL2 = "";
                } else {
                    rg0.j1.i();
                    com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().q(remittanceBusiUI.V);
                    if (d3VarQ != null) {
                        strL2 = d3VarQ.l2();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "can not found contact for user::" + remittanceBusiUI.V + "", null);
                        strL2 = "";
                    }
                }
                remittanceBusiUI.c7((int) Math.round(remittanceBusiUI.U * 100.0d), remittanceBusiUI.R1.f148439b, true, f2fDynamicStartPayEvent, str, strL2, "");
                return false;
            }
        };
        this.I2 = new IListener<RemittanceBusiUIF2fDynamicActivityResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.43
            public AnonymousClass43(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1974892094;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                rq rqVar;
                RemittanceBusiUIF2fDynamicActivityResultEvent remittanceBusiUIF2fDynamicActivityResultEvent = (RemittanceBusiUIF2fDynamicActivityResultEvent) iEvent;
                if (remittanceBusiUIF2fDynamicActivityResultEvent != null && (rqVar = remittanceBusiUIF2fDynamicActivityResultEvent.f52022g) != null) {
                    boolean z16 = rqVar.f214011a;
                    int i16 = rqVar.f214012b;
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    remittanceBusiUI.C2 = false;
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "savePayInfo isOk = true", null);
                        remittanceBusiUI.D2 = 1;
                    } else {
                        remittanceBusiUI.D2 = i16;
                        remittanceBusiUI.E2 = remittanceBusiUI.U;
                        remittanceBusiUI.F2 = remittanceBusiUI.Y;
                        remittanceBusiUI.G2 = remittanceBusiUI.f147926v1;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "savePayInfoByDynamic() mLastPayResult:%s mLastTotalAmt:%s mLastPayerDesc:%s mLastF2fId:%s", Double.valueOf(remittanceBusiUI.E2), Double.valueOf(remittanceBusiUI.E2), remittanceBusiUI.F2, remittanceBusiUI.G2);
                }
                return false;
            }
        };
        this.J2 = new IListener<F2fDynamicResultEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.44
            public AnonymousClass44(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1015124600;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i16 = RemittanceBusiUI.M2;
                RemittanceBusiUI.this.r7();
                return false;
            }
        };
        this.K2 = new IListener<WalletRealNameResultNotifyEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.45
            public AnonymousClass45(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 323604482;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EditText editText;
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.K2.dead();
                if (((WalletRealNameResultNotifyEvent) iEvent).f52314g.f214693a != -1 || (editText = ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.f200464y) == null) {
                    return false;
                }
                editText.dispatchKeyEvent(new KeyEvent(1, 66));
                return false;
            }
        };
        this.L2 = new IListener<F2fLargeMoneyPayEvent>(b0Var2) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.46
            public AnonymousClass46(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1303135487;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.k7(7, remittanceBusiUI.f147901m2);
                dl.h9 h9Var = ((F2fLargeMoneyPayEvent) iEvent).f51571g;
                int i16 = h9Var.f213012b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do place order by large money remind ui mQrcodeId\uff1a%s\uff0cevent.data.qrCode\uff1a%s", remittanceBusiUI.T, h9Var.f213013c);
                if (remittanceBusiUI.Q1 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "doPlaceOrder busi_resp is null", null);
                    return false;
                }
                if (!remittanceBusiUI.f147920t1) {
                    remittanceBusiUI.hideWcKb();
                }
                if (!remittanceBusiUI.T.equals(h9Var.f213013c)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "mQrcodeId != event.data.qrCode,return", null);
                    return false;
                }
                remittanceBusiUI.c7(h9Var.f213012b, remittanceBusiUI.R1.f148439b, false, null, "", "", h9Var.f213011a);
                return false;
            }
        };
    }

    public static void L6(RemittanceBusiUI remittanceBusiUI) {
        remittanceBusiUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do place order", null);
        if (remittanceBusiUI.Q1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "doPlaceOrder busi_resp is null", null);
            return;
        }
        if (!remittanceBusiUI.f147920t1) {
            remittanceBusiUI.hideWcKb();
        }
        if (remittanceBusiUI.N1) {
            remittanceBusiUI.hideVKB();
            remittanceBusiUI.F.clearFocus();
        }
        remittanceBusiUI.c7((int) Math.round(remittanceBusiUI.U * 100.0d), remittanceBusiUI.R1.f148439b, false, null, "", "", "");
    }

    public static void M6(RemittanceBusiUI remittanceBusiUI) {
        List linkedList;
        int i16 = remittanceBusiUI.S;
        i iVar = remittanceBusiUI.R1;
        if (i16 == 33) {
            an anVar = remittanceBusiUI.Q1.f147453n;
            linkedList = anVar != null ? anVar.f394907d : null;
        } else {
            an anVar2 = iVar.f148439b;
            if (anVar2 != null) {
                linkedList = anVar2 != null ? anVar2.f394907d : new LinkedList();
                if (linkedList.size() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "can not find favor %s", Integer.valueOf(linkedList.size()));
                    return;
                }
            } else {
                linkedList = remittanceBusiUI.Q1.f147452m;
            }
        }
        double dF7 = remittanceBusiUI.f7();
        remittanceBusiUI.U = dF7;
        if (((int) Math.round(dF7 * 100.0d)) <= 0) {
            remittanceBusiUI.n7(linkedList);
            return;
        }
        if (!(iVar.f148439b != null)) {
            remittanceBusiUI.q7(new com.tencent.mm.plugin.remittance.model.e() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.24
                public AnonymousClass24() {
                }

                @Override // com.tencent.mm.plugin.remittance.model.e
                public void a(List list) {
                    if (list.size() > 0) {
                        int i162 = RemittanceBusiUI.M2;
                        RemittanceBusiUI.this.n7(list);
                    }
                }
            }, remittanceBusiUI.new AnonymousClass25(), 0);
            return;
        }
        com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
        if (nVar == null) {
            remittanceBusiUI.n7(linkedList);
        } else if (nVar.f147596i) {
            remittanceBusiUI.n7(linkedList);
        } else {
            nVar.f147594g = new com.tencent.mm.plugin.remittance.model.e() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.23
                public AnonymousClass23() {
                }

                @Override // com.tencent.mm.plugin.remittance.model.e
                public void a(List list) {
                    int i162 = RemittanceBusiUI.M2;
                    RemittanceBusiUI.this.n7(list);
                }
            };
        }
    }

    public static void N6(RemittanceBusiUI remittanceBusiUI) {
        remittanceBusiUI.getClass();
        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
        kj0 kj0VarB = remittanceBusiUI.S1.b();
        try {
            boolean z16 = true;
            if (remittanceBusiUI.S1.b().f403179f.size() <= 1) {
                z16 = false;
            }
            if (z16) {
                iTransmitKvDataCreate.putBinary("extra_buy_info_data", kj0VarB.toByteArray());
            } else {
                iTransmitKvDataCreate.putBinary("extra_buy_detail_info_data", ((jj0) kj0VarB.f403179f.getFirst()).toByteArray());
                iTransmitKvDataCreate.putString("extra_buy_detail_title", kj0VarB.f403178e);
            }
            ((mq4.p) bv4.n0.c(mq4.p.class)).startUseCase("F2FPayExtraBuyUseCase", iTransmitKvDataCreate, new UseCaseCallback() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.22
                public AnonymousClass22() {
                }

                @Override // com.tencent.kinda.gen.UseCaseCallback
                public void call(ITransmitKvData iTransmitKvData) {
                    ArrayList<Long> longList = iTransmitKvData.getLongList("selected_items_id_list");
                    RemittanceBusiUI remittanceBusiUI2 = RemittanceBusiUI.this;
                    c cVar = remittanceBusiUI2.S1;
                    cVar.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "set %s selected", TextUtils.join(", ", longList));
                    kj0 kj0Var = cVar.f148331b;
                    if (kj0Var != null) {
                        Iterator it = kj0Var.f403179f.iterator();
                        while (it.hasNext()) {
                            jj0 jj0Var = (jj0) it.next();
                            jj0Var.f402432o = longList.contains(Long.valueOf(jj0Var.f402424d));
                        }
                    }
                    kj0 kj0Var2 = cVar.f148332c;
                    if (kj0Var2 != null) {
                        Iterator it5 = kj0Var2.f403179f.iterator();
                        while (it5.hasNext()) {
                            jj0 jj0Var2 = (jj0) it5.next();
                            jj0Var2.f402432o = longList.contains(Long.valueOf(jj0Var2.f402424d));
                        }
                    }
                    remittanceBusiUI2.q7(null, null, 0);
                }
            });
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "failed set extra buy info data: " + e16.getLocalizedMessage(), null);
        }
    }

    public static void P6(RemittanceBusiUI remittanceBusiUI, boolean z16, String str, double d16, String str2, int i16, BusiF2fPaySuccEvent busiF2fPaySuccEvent) {
        if (!z16) {
            remittanceBusiUI.getClass();
            if (busiF2fPaySuccEvent.f51362g.f212890f == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do busi f2f cancel pay", null);
                xm xmVar = new xm();
                xmVar.f414464d = remittanceBusiUI.T;
                xmVar.f414465e = remittanceBusiUI.f147940z1;
                xmVar.f414466f = remittanceBusiUI.f147926v1;
                xmVar.f414467g = 1L;
                remittanceBusiUI.doSceneProgress(new com.tencent.mm.plugin.remittance.model.l(xmVar), false);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do NetSceneBusiF2fUnlockFavor", null);
            remittanceBusiUI.r7();
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(remittanceBusiUI.f147929w1)) {
            remittanceBusiUI.f147929w1 = str;
        }
        if (d16 >= 0.0d) {
            remittanceBusiUI.W1 = d16;
        }
        if (remittanceBusiUI.f147883b2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 3, 2);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onBusiF2fPaySucc successAction\uff1a%s", Integer.valueOf(i16));
        if (i16 == 1) {
            remittanceBusiUI.d7(str2);
            return;
        }
        if (i16 != 2) {
            remittanceBusiUI.g7();
            remittanceBusiUI.d7(str2);
            return;
        }
        r1.d();
        if (q1.f148592a.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "finish finishRemitF2fDCodeAndLMRemindUI", null);
        } else if (remittanceBusiUI.f147891g2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "force finish remittanceF2fDynamicCodeUI", null);
            remittanceBusiUI.f147891g2.finish();
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        AnonymousClass37 anonymousClass37 = new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.37
            public AnonymousClass37() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "click kinda finish button", null);
                RemittanceBusiUI.this.finish();
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(anonymousClass37, 100L, false);
    }

    public static void S6(RemittanceBusiUI remittanceBusiUI) {
        remittanceBusiUI.getClass();
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.ui.LauncherUI"));
        intent.addFlags(67108864);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(remittanceBusiUI, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "finishRemitProcess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        remittanceBusiUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(remittanceBusiUI, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "finishRemitProcess", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static void T6(RemittanceBusiUI remittanceBusiUI, String str, String str2) {
        int i16;
        remittanceBusiUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "doPlaceOrderByNameCheck ", null);
        if (remittanceBusiUI.Q1 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "doPlaceOrder busi_resp is null", null);
            return;
        }
        if (!remittanceBusiUI.f147920t1) {
            remittanceBusiUI.hideWcKb();
        }
        int iRound = (int) Math.round(remittanceBusiUI.U * 100.0d);
        i iVar = remittanceBusiUI.R1;
        an anVar = iVar.f148439b;
        if (remittanceBusiUI.C2) {
            i16 = 0;
        } else {
            boolean zC0 = com.tencent.mm.sdk.platformtools.x8.C0(Double.valueOf(remittanceBusiUI.E2), Double.valueOf(remittanceBusiUI.U));
            boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(remittanceBusiUI.F2, remittanceBusiUI.Y);
            i16 = !zC0 ? 1 : 0;
            if (!zD0) {
                i16 |= 2;
            }
        }
        com.tencent.mm.plugin.remittance.model.p pVar = new com.tencent.mm.plugin.remittance.model.p();
        pVar.f147616a = remittanceBusiUI.f147940z1;
        pVar.f147617b = remittanceBusiUI.T;
        pVar.f147618c = remittanceBusiUI.S;
        pVar.f147619d = remittanceBusiUI.X;
        pVar.f147620e = remittanceBusiUI.Y;
        pVar.f147621f = ((int) remittanceBusiUI.S1.c()) + iRound;
        pVar.f147622g = remittanceBusiUI.f147907p0;
        pVar.f147623h = remittanceBusiUI.f147932x0;
        pVar.f147624i = remittanceBusiUI.f147937y1;
        pVar.f147625j = remittanceBusiUI.C1;
        pVar.f147626k = remittanceBusiUI.B1;
        pVar.f147627l = remittanceBusiUI.V;
        pVar.f147628m = iVar.f148438a;
        pVar.f147629n = anVar == null ? "" : anVar.f394910g;
        pVar.f147630o = remittanceBusiUI.Q1.f147449g;
        pVar.f147631p = "";
        pVar.f147632q = remittanceBusiUI.f147898l1;
        pVar.f147633r = "";
        pVar.f147634s = remittanceBusiUI.W;
        pVar.f147635t = remittanceBusiUI.G2;
        pVar.f147636u = remittanceBusiUI.D2;
        pVar.f147637v = i16;
        pVar.f147638w = "";
        pVar.f147641z = iRound;
        if (remittanceBusiUI.S1.d()) {
            pVar.B = remittanceBusiUI.S1.b().f403179f;
        }
        pVar.f147639x = str;
        pVar.f147640y = str2;
        pVar.E = remittanceBusiUI.Z;
        com.tencent.mm.plugin.remittance.model.q qVar = new com.tencent.mm.plugin.remittance.model.q(pVar);
        if (!remittanceBusiUI.mKindaEnable) {
            r1.d();
            remittanceBusiUI.doSceneProgress(qVar, !q1.f148592a.g());
            return;
        }
        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = remittanceBusiUI.f147891g2;
        if (remittanceF2fDynamicCodeUI != null) {
            remittanceF2fDynamicCodeUI.showSafeProgress();
        } else {
            remittanceBusiUI.showLoading();
        }
        remittanceBusiUI.doSceneProgress(qVar, false);
    }

    public static void U6(RemittanceBusiUI remittanceBusiUI) {
        if (!remittanceBusiUI.f147920t1) {
            remittanceBusiUI.showCircleStWcKb();
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(15235, 6);
        if (remittanceBusiUI.f147907p0 == 56) {
            g0Var.c(19821, 6, remittanceBusiUI.f147903n2, 0);
        }
        remittanceBusiUI.A.clearFocus();
        if (remittanceBusiUI.P1 == null) {
            remittanceBusiUI.P1 = new RemittanceRemarkInputHalfPage(remittanceBusiUI, 60, "", f7.f148412f);
        }
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = remittanceBusiUI.P1;
        String title = remittanceBusiUI.getContext().getString(R.string.hyf);
        remittanceRemarkInputHalfPage.getClass();
        kotlin.jvm.internal.o.g(title, "title");
        remittanceRemarkInputHalfPage.f148254n = title;
        remittanceBusiUI.P1.a(remittanceBusiUI.Y, com.tencent.mm.sdk.platformtools.x8.K0(remittanceBusiUI.O1) ? "" : remittanceBusiUI.O1, new g7() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.57
            public AnonymousClass57() {
            }

            @Override // com.tencent.mm.plugin.remittance.ui.g7
            public void onResult(boolean z16, String str, String str2) {
                RemittanceBusiUI remittanceBusiUI2 = RemittanceBusiUI.this;
                if (!z16) {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        remittanceBusiUI2.Y = "";
                    } else {
                        remittanceBusiUI2.Y = str;
                    }
                    int i16 = RemittanceBusiUI.M2;
                    remittanceBusiUI2.s7();
                }
                remittanceBusiUI2.A.p();
                remittanceBusiUI2.showNormalStWcKb();
            }
        });
    }

    public final void Z6(String str) {
        i iVar = this.R1;
        iVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavorInfoPicked", "cleanBusiF2FFavor", null);
        iVar.f148439b = null;
        iVar.f148438a = null;
        this.f147906p.setTextColor(getContext().getResources().getColor(R.color.tk));
        this.f147906p.setText(str);
        if (this.S1.d()) {
            c cVar = this.S1;
            kj0 kj0Var = cVar.f148331b;
            if (kj0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "clear response info", null);
                cVar.f148332c = null;
                Iterator it = kj0Var.f403179f.iterator();
                while (it.hasNext()) {
                    ((jj0) it.next()).f402432o = false;
                }
            }
            t7();
        }
    }

    public final wq4.z5 a7(int i16) {
        wq4.z5 z5Var = new wq4.z5();
        z5Var.f415742f = this.f147907p0;
        z5Var.f415740d = this.f147926v1;
        z5Var.f415741e = this.f147929w1;
        z5Var.f415743g = this.Q1.f147449g;
        z5Var.f415744h = this.S;
        z5Var.f415745i = this.f147933x1;
        z5Var.f415746m = this.R1.f148438a;
        z5Var.f415747n = this.V;
        z5Var.f415748o = this.f147940z1;
        z5Var.f415749p = i16;
        if (this.S1.d()) {
            z5Var.f415750q = this.S1.b().f403179f;
        }
        return z5Var;
    }

    public final void b7(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "doBusiZeroCallback %s", Boolean.valueOf(z16));
        wq4.z5 z5Var = (wq4.z5) ((HashMap) this.f147889f2).get(str);
        if (z5Var == null) {
            return;
        }
        com.tencent.mm.plugin.remittance.model.t tVar = new com.tencent.mm.plugin.remittance.model.t(this.E1, z5Var, this.D1, z16 ? 1 : 0, this.F1, str);
        if (!z16) {
            this.J1 = 0;
            doSceneForceProgress(tVar);
        } else {
            tVar.f147708h = true;
            rg0.j1.i();
            rg0.j1.n().f345592b.g(tVar);
        }
    }

    public final void c7(int i16, an anVar, boolean z16, F2fDynamicStartPayEvent f2fDynamicStartPayEvent, String str, String str2, String str3) {
        int i17;
        if (this.C2) {
            i17 = 0;
        } else {
            boolean zC0 = com.tencent.mm.sdk.platformtools.x8.C0(Double.valueOf(this.E2), Double.valueOf(this.U));
            boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(this.F2, this.Y);
            i17 = !zC0 ? 1 : 0;
            if (!zD0) {
                i17 |= 2;
            }
        }
        int iC = ((int) this.S1.c()) + i16;
        com.tencent.mm.plugin.remittance.model.p pVar = new com.tencent.mm.plugin.remittance.model.p();
        pVar.f147616a = this.f147940z1;
        pVar.f147617b = this.T;
        pVar.f147618c = this.S;
        pVar.f147619d = this.X;
        pVar.f147620e = this.Y;
        pVar.f147621f = iC;
        pVar.f147622g = this.f147907p0;
        pVar.f147623h = this.f147932x0;
        pVar.f147624i = this.f147937y1;
        pVar.f147625j = this.C1;
        pVar.f147626k = this.B1;
        pVar.f147627l = this.V;
        pVar.f147628m = this.R1.f148438a;
        pVar.f147629n = anVar == null ? "" : anVar.f394910g;
        BusiRemittanceResp busiRemittanceResp = this.Q1;
        pVar.f147630o = busiRemittanceResp.f147449g;
        pVar.f147631p = str;
        pVar.f147632q = this.f147898l1;
        pVar.f147633r = str2;
        pVar.f147634s = this.W;
        pVar.f147635t = this.G2;
        pVar.f147636u = this.D2;
        pVar.f147637v = i17;
        pVar.f147638w = str3;
        pVar.f147641z = i16;
        pVar.A = this.f147911q1;
        Boolean bool = busiRemittanceResp.f147463x;
        pVar.C = bool;
        pVar.E = this.Z;
        if (bool.booleanValue()) {
            pVar.D = Boolean.valueOf(com.unionpay.a.e(com.tencent.mm.sdk.platformtools.a3.f181960a));
        }
        if (this.S1.d()) {
            pVar.B = this.S1.b().f403179f;
        }
        com.tencent.mm.plugin.remittance.model.q qVar = new com.tencent.mm.plugin.remittance.model.q(pVar);
        if (z16) {
            qVar.f147651h = f2fDynamicStartPayEvent;
            ((fn) qVar.f147647d.f66620a.f66594a).E = f2fDynamicStartPayEvent.f51570g.f212915c == 1 ? 1 : 0;
        }
        boolean z17 = this.mKindaEnable;
        r1 r1Var = q1.f148592a;
        if (z17) {
            RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = this.f147891g2;
            if (remittanceF2fDynamicCodeUI != null) {
                remittanceF2fDynamicCodeUI.showSafeProgress();
            } else {
                showLoading();
            }
            doSceneProgress(qVar, false);
        } else {
            r1.d();
            doSceneProgress(qVar, !r1Var.g());
        }
        if (this.f147895i2) {
            if (iC == this.f147896j2) {
                k7(5, this.f147901m2);
            } else {
                k7(4, this.f147901m2);
            }
        }
        r1.d();
        if (r1Var.c() != null) {
            r1.d();
            if (r1Var.c() instanceof RemittanceBusiUI) {
                if (this.f147897k2) {
                    if (iC == this.f147899l2) {
                        k7(13, this.f147901m2);
                    } else {
                        k7(12, this.f147901m2);
                    }
                }
                this.f147899l2 = iC;
            }
        }
    }

    public final void d7(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do pay check: %s", str);
        wq4.z5 z5Var = (wq4.z5) ((HashMap) this.f147889f2).get(str);
        if (z5Var == null) {
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f147929w1)) {
            z5Var.f415741e = this.f147929w1;
        }
        doSceneProgress(new com.tencent.mm.plugin.remittance.model.o(z5Var, this.T1), false);
    }

    public final long e7() {
        return Math.round(f7() * 100.0d) + this.S1.c();
    }

    public final double f7() {
        if (this.f147920t1 || this.S == 33) {
            return this.U;
        }
        double dF = com.tencent.mm.sdk.platformtools.x8.F(this.A.getText(), 0.0d);
        this.U = dF;
        return dF;
    }

    @Override // v95.v
    public void g4(float f16) {
        ScrollView scrollView = this.R;
        if (scrollView != null) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) scrollView.getLayoutParams();
            layoutParams.bottomMargin = (int) f16;
            this.R.setLayoutParams(layoutParams);
        }
    }

    public final void g7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "goto busi result", null);
        Intent intent = new Intent(this, (Class<?>) RemittanceBusiResultUI.class);
        intent.putExtra("key_pay_desc", this.Y);
        intent.putExtra("key_rcv_desc", this.X);
        BusiRemittanceResp busiRemittanceResp = this.Q1;
        if (busiRemittanceResp != null) {
            intent.putExtra("BusiRemittanceResp", busiRemittanceResp);
        }
        intent.putExtra("key_mch_name", this.f147898l1);
        intent.putExtra("key_rcver_name", this.V);
        intent.putExtra("key_rcver_true_name", this.W);
        double d16 = this.W1;
        if (d16 >= 0.0d) {
            intent.putExtra("key_money", d16);
        } else {
            intent.putExtra("key_money", this.U);
        }
        intent.putExtra("key_f2f_id", this.f147926v1);
        intent.putExtra("key_trans_id", this.f147929w1);
        intent.putExtra("key_check_sign", this.f147933x1);
        intent.putExtra("key_rcvr_open_id", this.f147940z1);
        intent.putExtra("key_channel", this.f147907p0);
        intent.putExtra("key_succ_fault_config", this.K1);
        BusiRemittanceResp busiRemittanceResp2 = this.Q1;
        if (busiRemittanceResp2 != null) {
            intent.putExtra("key_succ_show_avatar_type", busiRemittanceResp2.f147456q);
            intent.putExtra("key_succ_show_avatar_show", this.Q1.f147446d);
            intent.putExtra("key_succ_show_avatar_url", this.Q1.f147447e);
        }
        BusiRemittanceResp busiRemittanceResp3 = this.Q1;
        if (busiRemittanceResp3 != null) {
            intent.putExtra("key_scan_sceen", busiRemittanceResp3.f147449g);
        }
        intent.putExtra("key_succ_page_extend", this.U1);
        if (this.f147907p0 == 56) {
            intent.putExtra(ConstantsKinda.INTENT_LITEAPP_APPID, this.f147903n2);
        }
        this.R1.getClass();
        try {
            intent.putExtra("AfterPlaceOrderCommReq", a7((int) Math.round(this.U * 100.0d)).toByteArray());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemittanceBusiUI", e16, "", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "gotoBusiResultUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "gotoBusiResultUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
        r1.d();
        if (q1.f148592a.b()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.RemittanceBusiUI", "finish finishRemitF2fDCodeAndLMRemindUI", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ce1;
    }

    public final void h7() {
        hideLoading();
        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = this.f147891g2;
        if (remittanceF2fDynamicCodeUI != null) {
            remittanceF2fDynamicCodeUI.hideProgress();
        }
    }

    public final void i7(boolean z16, Intent intent) {
        if (z16) {
            String stringExtra = intent.getStringExtra("key_trans_id");
            double doubleExtra = intent.getDoubleExtra("key_total_fee", -1.0d);
            String stringExtra2 = intent.getStringExtra("key_reqKey");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onActivityResult _transId: %s _totalFee: %s", stringExtra, Double.valueOf(doubleExtra));
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f147929w1)) {
                this.f147929w1 = stringExtra;
            }
            if (doubleExtra >= 0.0d) {
                this.W1 = doubleExtra;
            }
            if (this.f147883b2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15386, 3, 2);
            }
            g7();
            d7(stringExtra2);
        } else if (com.tencent.mm.wallet_core.model.b2.b(intent)) {
            finish();
            return;
        } else {
            if (com.tencent.mm.wallet_core.model.b2.c(intent)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do NetSceneBusiF2fUnlockFavor", null);
            r7();
        }
        this.C2 = false;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "savePayInfo isOk = true", null);
            this.D2 = 1;
        } else {
            if (intent == null) {
                return;
            }
            this.D2 = intent.getIntExtra("key_pay_reslut_type", 3);
            this.E2 = this.U;
            this.F2 = this.Y;
            this.G2 = this.f147926v1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "savePayInfo() mLastPayResult:%s mLastTotalAmt:%s mLastPayerDesc:%s mLastF2fId:%s", Double.valueOf(this.E2), Double.valueOf(this.E2), this.F2, this.G2);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        boolean z16;
        cu6 cu6Var;
        an anVar;
        hideActionbarLine();
        this.R = (ScrollView) findViewById(R.id.root_view);
        this.f147909p2 = (LinearLayout) findViewById(R.id.lwc);
        this.f147886e = (TextView) findViewById(R.id.luv);
        this.f147888f = (TextView) findViewById(R.id.luw);
        this.f147890g = (TextView) findViewById(R.id.lus);
        this.f147892h = (TextView) findViewById(R.id.lup);
        this.f147894i = (TextView) findViewById(R.id.luh);
        this.f147900m = (TextView) findViewById(R.id.luf);
        this.f147939z = (CdnImageView) findViewById(R.id.lut);
        this.f147927v2 = (TextView) findViewById(R.id.d_k);
        this.A = (WalletFormView) findViewById(R.id.luu);
        this.B = (LinearLayout) findViewById(R.id.luq);
        this.C = (LinearLayout) findViewById(R.id.lul);
        this.P = (RelativeLayout) findViewById(R.id.pco);
        this.D = (LinearLayout) findViewById(R.id.lui);
        this.E = (LinearLayout) findViewById(R.id.luj);
        this.F = (EditText) findViewById(R.id.luk);
        this.f147902n = findViewById(R.id.lum);
        this.f147904o = findViewById(R.id.dxf);
        this.f147906p = (TextView) findViewById(R.id.dxe);
        this.f147910q = findViewById(R.id.dxp);
        this.f147913r = findViewById(R.id.dxj);
        this.f147916s = (TextView) findViewById(R.id.dxn);
        this.f147919t = findViewById(R.id.dxo);
        this.f147922u = findViewById(R.id.dxi);
        this.f147925v = (LinearLayout) findViewById(R.id.dxm);
        this.f147928w = (TextView) findViewById(R.id.dxl);
        this.f147931x = (CheckBox) findViewById(R.id.dxg);
        this.f147935y = findViewById(R.id.dxk);
        this.G = (TextView) findViewById(R.id.luo);
        this.H = findViewById(R.id.e53);
        this.I = (TextView) findViewById(R.id.e52);
        this.f147881J = (TextView) findViewById(R.id.e51);
        this.K = (Button) findViewById(R.id.lur);
        this.Q = (WcPayKeyboard) findViewById(R.id.pok);
        if (this.f147920t1) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X)) {
                TextView textView = this.f147890g;
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String str = this.X;
                float textSize = this.f147890g.getTextSize();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str, textSize));
            }
            this.f147892h.setText(com.tencent.mm.wallet_core.ui.r1.o(this.U));
            this.B.setVisibility(0);
            this.C.setVisibility(8);
            this.P.setVisibility(8);
            this.K.setVisibility(0);
            this.K.setEnabled(true);
            this.R.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.58

                /* renamed from: d */
                public final /* synthetic */ boolean f148009d;

                public AnonymousClass58(boolean z162) {
                    z = z162;
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    arrayList.add(motionEvent);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                    boolean z162 = z;
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    if (z162) {
                        remittanceBusiUI.handleKeyboardTouchEvent(motionEvent);
                    } else if (((WalletBaseUI) remittanceBusiUI).mWcKeyboard != null && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.isShown() && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.q()) {
                        ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.i();
                    }
                    remittanceBusiUI.hideTenpayKB();
                    remittanceBusiUI.hideVKB();
                    remittanceBusiUI.A.getContentEt().clearFocus();
                    if (remittanceBusiUI.N1) {
                        remittanceBusiUI.F.clearFocus();
                    }
                    ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
            });
        } else {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.X)) {
                TextView textView2 = this.f147927v2;
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                String str2 = this.X;
                float textSize2 = this.f147927v2.getTextSize();
                ((w90.e) xVar2).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str2, textSize2));
            }
            BusiRemittanceResp busiRemittanceResp = this.Q1;
            if (busiRemittanceResp != null) {
                z16 = ((LinkedList) busiRemittanceResp.f147452m).size() <= 0;
                an anVar2 = this.Q1.f147453n;
                if (anVar2 != null && anVar2.f394907d.size() > 0) {
                    z16 = false;
                }
            } else {
                z16 = true;
            }
            if (this.N1) {
                this.K.setVisibility(0);
                this.K.setEnabled(false);
                this.R.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.58

                    /* renamed from: d */
                    public final /* synthetic */ boolean f148009d;

                    public AnonymousClass58(boolean z162) {
                        z = z162;
                    }

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        arrayList.add(motionEvent);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                        boolean z162 = z;
                        RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                        if (z162) {
                            remittanceBusiUI.handleKeyboardTouchEvent(motionEvent);
                        } else if (((WalletBaseUI) remittanceBusiUI).mWcKeyboard != null && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.isShown() && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.q()) {
                            ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.i();
                        }
                        remittanceBusiUI.hideTenpayKB();
                        remittanceBusiUI.hideVKB();
                        remittanceBusiUI.A.getContentEt().clearFocus();
                        if (remittanceBusiUI.N1) {
                            remittanceBusiUI.F.clearFocus();
                        }
                        ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return false;
                    }
                });
                z16 = false;
            } else {
                this.K.setVisibility(8);
                this.R.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.58

                    /* renamed from: d */
                    public final /* synthetic */ boolean f148009d;

                    public AnonymousClass58(boolean z162) {
                        z = z162;
                    }

                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(view);
                        arrayList.add(motionEvent);
                        Object[] array = arrayList.toArray();
                        arrayList.clear();
                        ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                        boolean z162 = z;
                        RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                        if (z162) {
                            remittanceBusiUI.handleKeyboardTouchEvent(motionEvent);
                        } else if (((WalletBaseUI) remittanceBusiUI).mWcKeyboard != null && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.isShown() && ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.q()) {
                            ((WalletBaseUI) remittanceBusiUI).mWcKeyboard.i();
                        }
                        remittanceBusiUI.hideTenpayKB();
                        remittanceBusiUI.hideVKB();
                        remittanceBusiUI.A.getContentEt().clearFocus();
                        if (remittanceBusiUI.N1) {
                            remittanceBusiUI.F.clearFocus();
                        }
                        ie0.a.i(false, this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$58", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return false;
                    }
                });
            }
            setWPKeyboard(this.A.getContentEt(), z16, true);
            if (!z16) {
                this.A.getContentEt().clearFocus();
            }
            this.A.setmContentAbnormalMoneyCheck(true);
            if (eo.h.c(28)) {
                this.A.getContentEt().post(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.4

                    /* renamed from: d */
                    public final /* synthetic */ boolean f147984d;

                    public AnonymousClass4(boolean z162) {
                        z = z162;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (z) {
                            RemittanceBusiUI.this.A.getContentEt().requestFocus();
                        }
                    }
                });
            }
            if (this.N1) {
                this.Q.setActionText(getString(R.string.x1));
                AppCompatActivity activity = getContext();
                kotlin.jvm.internal.o.g(activity, "activity");
                ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("keyboard_title_key", getString(R.string.x1));
            } else {
                this.Q.setActionText(getString(R.string.hys));
                AppCompatActivity activity2 = getContext();
                kotlin.jvm.internal.o.g(activity2, "activity");
                ((com.tencent.mm.plugin.remittance.model.r1) d05.z.f207384a.a(activity2).a(com.tencent.mm.plugin.remittance.model.r1.class)).setValue("keyboard_title_key", getString(R.string.hys));
            }
            setWcKbHeightListener(this);
            ((RelativeLayout.LayoutParams) this.Q.getLayoutParams()).addRule(12);
            this.A.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.5
                public AnonymousClass5() {
                }

                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z162) {
                    if (z162) {
                        RemittanceBusiUI.this.showNormalStWcKb();
                    }
                }
            });
            this.A.b(new TextWatcher() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.6
                public AnonymousClass6() {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    remittanceBusiUI.f147906p.setTextColor(remittanceBusiUI.getContext().getResources().getColor(R.color.FG_2));
                    remittanceBusiUI.u7();
                    if (remittanceBusiUI.S == 32) {
                        BusiRemittanceResp busiRemittanceResp2 = remittanceBusiUI.Q1;
                        remittanceBusiUI.q7(null, null, busiRemittanceResp2 == null ? 400 : busiRemittanceResp2.f147459t);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                }
            });
            this.A.r(7, 2);
            this.B.setVisibility(8);
            this.C.setVisibility(0);
            this.P.setVisibility(0);
        }
        if (rg0.j1.a()) {
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(this.V, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                ((nt0.w6) nt0.x7.a()).a(this.V, "", new nt0.y7() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.7
                    public AnonymousClass7() {
                    }

                    @Override // nt0.y7
                    public void a(String str3, boolean z162) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "getContact %s", Boolean.valueOf(z162));
                        int i16 = RemittanceBusiUI.M2;
                        RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                        remittanceBusiUI.getClass();
                        com.tencent.mm.sdk.platformtools.x3.h(remittanceBusiUI.new AnonymousClass13());
                    }
                });
            }
        }
        com.tencent.mm.sdk.platformtools.x3.h(new AnonymousClass13());
        if (this.N1) {
            this.D.setVisibility(8);
            this.E.setVisibility(0);
            this.F.setHint(this.O1);
            this.F.addTextChangedListener(new TextWatcher() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.53
                public AnonymousClass53() {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    if (!remittanceBusiUI.N1 || remittanceBusiUI.K.getVisibility() != 0 || editable.length() <= 0 || remittanceBusiUI.U <= 0.0d) {
                        remittanceBusiUI.K.setEnabled(false);
                    } else {
                        remittanceBusiUI.K.setEnabled(true);
                    }
                    if (editable.length() > 0) {
                        remittanceBusiUI.Y = editable.toString();
                    } else {
                        remittanceBusiUI.Y = "";
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
                }
            });
            this.F.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.54
                public AnonymousClass54() {
                }

                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z162) {
                    boolean zIsFocused = view.isFocused();
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    if (zIsFocused) {
                        remittanceBusiUI.F.setHint("");
                        ((InputMethodManager) remittanceBusiUI.getContext().getSystemService("input_method")).showSoftInput(remittanceBusiUI.F, 0);
                    } else {
                        if (remittanceBusiUI.F.getText().length() > 0) {
                            return;
                        }
                        remittanceBusiUI.F.setHint(remittanceBusiUI.O1);
                    }
                }
            });
        } else {
            this.E.setVisibility(8);
            this.D.setVisibility(0);
            s7();
        }
        AnonymousClass8 anonymousClass8 = new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.8

            /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$8$1 */
            class AnonymousClass1 implements com.tencent.mm.plugin.remittance.model.e {
                public AnonymousClass1() {
                }

                @Override // com.tencent.mm.plugin.remittance.model.e
                public void a(List list) {
                    RemittanceBusiUI.L6(RemittanceBusiUI.this);
                }
            }

            /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$8$2 */
            class AnonymousClass2 implements com.tencent.mm.plugin.remittance.model.e {
                public AnonymousClass2() {
                }

                @Override // com.tencent.mm.plugin.remittance.model.e
                public void a(List list) {
                    RemittanceBusiUI.L6(RemittanceBusiUI.this);
                }
            }

            public AnonymousClass8() {
            }

            @Override // com.tencent.mm.wallet_core.ui.z1
            public void onRealClick(View view) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(15235, 5);
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                if (remittanceBusiUI.f147907p0 == 56) {
                    g0Var.c(19821, 8, remittanceBusiUI.f147903n2, 0);
                }
                if (!remittanceBusiUI.f147920t1) {
                    remittanceBusiUI.U = remittanceBusiUI.f7();
                }
                if (remittanceBusiUI.U <= 0.0d) {
                    tw4.u7.makeText(remittanceBusiUI.getContext(), R.string.kfm, 0).show();
                    return;
                }
                long jE7 = remittanceBusiUI.e7();
                Object[] objArr = new Object[3];
                com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
                objArr[0] = nVar;
                String str3 = "";
                if (nVar != null) {
                    str3 = remittanceBusiUI.X1.f147596i + "";
                }
                objArr[1] = str3;
                objArr[2] = Boolean.valueOf(remittanceBusiUI.V1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mPayBtn onClick %s  isFinish:%s getFavorFlag: %s", objArr);
                if (remittanceBusiUI.S != 32) {
                    RemittanceBusiUI.L6(remittanceBusiUI);
                    return;
                }
                if (!remittanceBusiUI.V1) {
                    RemittanceBusiUI.L6(remittanceBusiUI);
                    return;
                }
                com.tencent.mm.plugin.remittance.model.n nVar2 = remittanceBusiUI.X1;
                if (nVar2 == null || nVar2.f147599o != ((int) jE7)) {
                    remittanceBusiUI.q7(new com.tencent.mm.plugin.remittance.model.e() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.8.2
                        public AnonymousClass2() {
                        }

                        @Override // com.tencent.mm.plugin.remittance.model.e
                        public void a(List list) {
                            RemittanceBusiUI.L6(RemittanceBusiUI.this);
                        }
                    }, null, 0);
                    return;
                }
                if (nVar2 != null && nVar2.f147596i) {
                    RemittanceBusiUI.L6(remittanceBusiUI);
                } else if (nVar2 != null) {
                    nVar2.f147594g = new com.tencent.mm.plugin.remittance.model.e() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.8.1
                        public AnonymousClass1() {
                        }

                        @Override // com.tencent.mm.plugin.remittance.model.e
                        public void a(List list) {
                            RemittanceBusiUI.L6(RemittanceBusiUI.this);
                        }
                    };
                }
            }
        };
        this.A.getContentEt().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.9

            /* renamed from: d */
            public final /* synthetic */ View.OnClickListener f148016d;

            public AnonymousClass9(View.OnClickListener anonymousClass82) {
                onClickListener = anonymousClass82;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public boolean onEditorAction(TextView textView3, int i16, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "click enter", null);
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    if (remittanceBusiUI.N1) {
                        remittanceBusiUI.hideWcKb();
                        remittanceBusiUI.F.requestFocus();
                        InputMethodManager inputMethodManager = (InputMethodManager) remittanceBusiUI.getContext().getSystemService("input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.showSoftInput(remittanceBusiUI.F, 0);
                        }
                    } else {
                        onClickListener.onClick(null);
                    }
                }
                return true;
            }
        });
        ImageView imageView = (ImageView) findViewById(R.id.pck);
        if (oj.C()) {
            View viewFindViewById = findViewById(R.id.pcp);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = findViewById(R.id.pcm);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chv);
        } else {
            View viewFindViewById3 = findViewById(R.id.pcp);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById4 = findViewById(R.id.pcm);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setBackgroundResource(R.drawable.chu);
        }
        this.K.setOnClickListener(anonymousClass82);
        setTenpayKBStateListener(new com.tencent.mm.wallet_core.ui.m() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.10
            public AnonymousClass10() {
            }

            @Override // com.tencent.mm.wallet_core.ui.m
            public void onVisibleStateChange(boolean z162) {
                int i16 = RemittanceBusiUI.M2;
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.getClass();
                if (z162) {
                    return;
                }
                remittanceBusiUI.R.scrollTo(0, 0);
                WalletFormView walletFormView = remittanceBusiUI.A;
                if (walletFormView == null || walletFormView.getVisibility() != 0) {
                    return;
                }
                remittanceBusiUI.A.setFocusable(false);
            }
        });
        this.N = (RelativeLayout) findViewById(R.id.pcl);
        if (com.tencent.mm.sdk.platformtools.k2.d().equals("zh_CN") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_TW") || com.tencent.mm.sdk.platformtools.k2.d().equals("zh_HK")) {
            this.L = (RelativeLayout) findViewById(R.id.pcn);
            this.M = (TextView) findViewById(R.id.pcq);
            this.L.post(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.11
                public AnonymousClass11() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    remittanceBusiUI.f147917s1 = remittanceBusiUI.L.getWidth();
                    remittanceBusiUI.N.setVisibility(8);
                    int i16 = remittanceBusiUI.f147917s1;
                }
            });
            this.A.setmWalletFormViewListener(new z95.k0() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.12
                public AnonymousClass12() {
                }

                @Override // z95.k0
                public void a(CharSequence charSequence) {
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    int i16 = remittanceBusiUI.f147914r1;
                    boolean z162 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (i16 == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "mAmountRemindBit == 0", null);
                        remittanceBusiUI.N.setVisibility(8);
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
                    if (i17 < remittanceBusiUI.f147914r1) {
                        remittanceBusiUI.N.setVisibility(8);
                        return;
                    }
                    int iK = remittanceBusiUI.A.k(charSequence, remittanceBusiUI.f147917s1, i18);
                    if (iK == 0) {
                        remittanceBusiUI.N.setVisibility(8);
                        return;
                    }
                    remittanceBusiUI.N.setVisibility(0);
                    remittanceBusiUI.M.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) remittanceBusiUI.L.getLayoutParams();
                    layoutParams.leftMargin = iK;
                    remittanceBusiUI.L.setLayoutParams(layoutParams);
                }
            });
        } else {
            this.N.setVisibility(8);
        }
        BusiRemittanceResp busiRemittanceResp2 = this.Q1;
        if (busiRemittanceResp2 != null && (anVar = busiRemittanceResp2.f147453n) != null) {
            i iVar = this.R1;
            iVar.f148439b = anVar;
            iVar.a(anVar.f394909f);
        }
        if (p7()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15235, 2);
            this.A.getContentEt().setTextSize(1, 40.0f);
            this.A.getTitleTv().setTextSize(1, 40.0f);
            this.G.setTextSize(1, 40.0f);
            this.f147892h.setTextSize(1, 32.0f);
            this.f147881J.setTextSize(1, 56.0f);
            this.I.setTextSize(1, 56.0f);
        } else {
            this.A.getContentEt().setTextSize(1, 56.0f);
            this.A.getTitleTv().setTextSize(1, 56.0f);
            this.G.setTextSize(1, 56.0f);
            this.f147892h.setTextSize(1, 48.0f);
            this.f147881J.setTextSize(1, 56.0f);
            this.I.setTextSize(1, 56.0f);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lv0);
        this.f147912q2 = linearLayout;
        this.f147915r2 = (LinearLayout) linearLayout.findViewById(R.id.lx9);
        this.f147918s2 = (TextView) this.f147912q2.findViewById(R.id.lxb);
        this.f147921t2 = (CdnImageView) this.f147912q2.findViewById(R.id.lx_);
        this.f147924u2 = (CdnImageView) this.f147912q2.findViewById(R.id.lxa);
        BusiRemittanceResp busiRemittanceResp3 = this.Q1;
        if (busiRemittanceResp3 != null) {
            bu6 bu6Var = busiRemittanceResp3.f147454o;
            if (bu6Var == null || bu6Var.f395923d != 1 || (cu6Var = bu6Var.f395924e) == null || com.tencent.mm.sdk.platformtools.x8.K0(cu6Var.f396781d)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " do not show WarningView", null);
                this.f147912q2.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f147909p2.getLayoutParams();
                layoutParams.removeRule(3);
                layoutParams.topMargin = is4.a.b(getContext(), 0);
                this.f147909p2.setLayoutParams(layoutParams);
                l7(32);
            } else {
                cu6 cu6Var2 = bu6Var.f395924e;
                this.f147912q2.setVisibility(0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " warning textInfo.wording:%s", cu6Var2.f396781d);
                this.f147918s2.setText(cu6Var2.f396781d);
                if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bu6Var.f395926g)) {
                    this.f147918s2.setTextColor(com.tencent.mm.wallet_core.ui.r1.n0(bu6Var.f395925f));
                } else {
                    this.f147918s2.setTextColor(com.tencent.mm.wallet_core.ui.r1.n0(bu6Var.f395926g));
                }
                int iD = com.tencent.mm.sdk.platformtools.j.d(this, 20.0f);
                int iD2 = com.tencent.mm.sdk.platformtools.j.d(this, 8.0f);
                int iD3 = com.tencent.mm.sdk.platformtools.j.d(this, 16.0f);
                if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bu6Var.f395928i)) {
                    this.f147921t2.b(bu6Var.f395927h, iD, iD, -1);
                } else {
                    this.f147921t2.b(bu6Var.f395928i, iD, iD, -1);
                }
                if (!oj.C() || com.tencent.mm.sdk.platformtools.x8.K0(bu6Var.f395930n)) {
                    this.f147924u2.b(bu6Var.f395929m, iD2, iD3, -1);
                } else {
                    this.f147924u2.b(bu6Var.f395930n, iD2, iD3, -1);
                }
                this.f147912q2.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.51
                    public AnonymousClass51() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) remittanceBusiUI.f147915r2.getLayoutParams();
                        layoutParams2.width = remittanceBusiUI.f147924u2.getRight() + is4.a.b(remittanceBusiUI.getContext(), 8);
                        layoutParams2.height = is4.a.b(remittanceBusiUI.getContext(), 36);
                        remittanceBusiUI.f147915r2.setLayoutParams(layoutParams2);
                        RelativeLayout.LayoutParams layoutParams22 = (RelativeLayout.LayoutParams) remittanceBusiUI.f147909p2.getLayoutParams();
                        layoutParams22.addRule(3, R.id.lv0);
                        layoutParams22.topMargin = is4.a.b(remittanceBusiUI.getContext(), 16);
                        remittanceBusiUI.f147909p2.setLayoutParams(layoutParams22);
                        remittanceBusiUI.l7(0);
                        remittanceBusiUI.f147918s2.setMaxWidth((((remittanceBusiUI.f147912q2.getWidth() - is4.a.b(remittanceBusiUI.getContext(), 20)) - is4.a.b(remittanceBusiUI.getContext(), 8)) - is4.a.b(remittanceBusiUI.getContext(), 12)) - is4.a.b(remittanceBusiUI.getContext(), 16));
                    }
                }, 10L);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 2, 1);
                this.f147915r2.setClickable(true);
                this.f147915r2.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.52

                    /* renamed from: d */
                    public final /* synthetic */ cu6 f148002d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass52(cu6 cu6Var22) {
                        super(false);
                        cu6Var = cu6Var22;
                    }

                    @Override // com.tencent.mm.wallet_core.ui.z1
                    public void onRealClick(View view) {
                        cu6 cu6Var3 = cu6Var;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " click option item : %s ,type:%s", cu6Var3.f396781d, Integer.valueOf(cu6Var3.f396782e.f395113d));
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28871, 2, 2);
                        au6 au6Var = cu6Var3.f396782e;
                        int i16 = au6Var.f395113d;
                        if (i16 == 1) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " textInfo.jumpInfo.url \uff1a%s", au6Var.f395114e);
                            com.tencent.mm.wallet_core.ui.r1.Y(RemittanceBusiUI.this.getContext(), cu6Var3.f396782e.f395114e, false);
                        } else if (i16 == 2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", " textInfo.jumpInfo.username \uff1a%s", au6Var.f395115f);
                            au6 au6Var2 = cu6Var3.f396782e;
                            com.tencent.mm.wallet_core.ui.r1.d0(au6Var2.f395115f, au6Var2.f395116g, 0, 1000);
                        } else if (i16 != 3) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", "unknow text info type", null);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceBusiUI", " text info type is OPTIONS_MENU_ITEM_JUMP_TYPE_NATIVE", null);
                        }
                    }
                });
            }
            BusiRemittanceResp busiRemittanceResp4 = this.Q1;
            String str3 = busiRemittanceResp4.f147461v;
            if (com.tencent.mm.sdk.platformtools.x8.K0(busiRemittanceResp4.f147462w)) {
                return;
            }
            this.f147916s.setText(this.Q1.f147462w);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean isHandleAutoShowNormalStWcKb() {
        return this.mKindaEnable ? (this.f147884c2 || this.f147920t1 || !this.Q.o()) ? false : true : !this.f147920t1 && this.Q.o();
    }

    public final void j7(int i16, int i17, String str) {
        WCPayLargeAmountTransferReportStruct wCPayLargeAmountTransferReportStruct = new WCPayLargeAmountTransferReportStruct();
        this.Y1 = wCPayLargeAmountTransferReportStruct;
        wCPayLargeAmountTransferReportStruct.f59177d = i16;
        wCPayLargeAmountTransferReportStruct.f59178e = i17;
        wCPayLargeAmountTransferReportStruct.f59179f = wCPayLargeAmountTransferReportStruct.b("OrderId", str, true);
        this.Y1.k();
    }

    public void k7(int i16, com.tencent.mm.plugin.remittance.model.q qVar) {
        F2FMoneyRemindStruct f2FMoneyRemindStruct = new F2FMoneyRemindStruct();
        f2FMoneyRemindStruct.f53357d = i16;
        if (qVar != null) {
            f2FMoneyRemindStruct.f53358e = f2FMoneyRemindStruct.b("F2FId", qVar.f147648e.f400074i, true);
            f2FMoneyRemindStruct.f53359f = f2FMoneyRemindStruct.b("QrCodeId", this.T, true);
            f2FMoneyRemindStruct.f53360g = qVar.f147652i;
        }
        f2FMoneyRemindStruct.k();
    }

    public final void l7(int i16) {
        TextView textView = this.f147920t1 ? this.f147890g : this.f147927v2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.topMargin = is4.a.b(getContext(), i16);
        textView.setLayoutParams(layoutParams);
    }

    public final boolean m7(com.tencent.mm.plugin.remittance.model.q qVar) {
        boolean z16;
        boolean z17 = this.f147923u1;
        r1 r1Var = q1.f148592a;
        boolean z18 = true;
        if (z17 || com.tencent.mm.sdk.platformtools.x8.K0(qVar.f147648e.f400072g)) {
            z16 = false;
        } else {
            this.f147923u1 = true;
            j7(1, 1, qVar.f147648e.f400074i);
            r1.d();
            r1Var.e(qVar.f147648e.f400072g, getString(R.string.xy), getString(R.string.hyg), getString(R.string.sg), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.38

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147980d;

                public AnonymousClass38(com.tencent.mm.plugin.remittance.model.q qVar2) {
                    qVar = qVar2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    com.tencent.mm.plugin.remittance.model.q qVar2 = qVar;
                    String str = qVar2.f147648e.f400074i;
                    int i17 = RemittanceBusiUI.M2;
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    remittanceBusiUI.j7(1, 3, str);
                    if (remittanceBusiUI.m7(qVar2)) {
                        remittanceBusiUI.r7();
                        return;
                    }
                    if (((WalletBaseUI) remittanceBusiUI).mKindaEnable) {
                        RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = remittanceBusiUI.f147891g2;
                        if (remittanceF2fDynamicCodeUI != null) {
                            remittanceF2fDynamicCodeUI.showSafeProgress();
                        } else {
                            remittanceBusiUI.showLoading();
                        }
                    }
                    remittanceBusiUI.o7(qVar2);
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.39

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147982d;

                public AnonymousClass39(com.tencent.mm.plugin.remittance.model.q qVar2) {
                    qVar = qVar2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    int i17 = RemittanceBusiUI.M2;
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    remittanceBusiUI.r7();
                    remittanceBusiUI.j7(1, 2, qVar.f147648e.f400074i);
                }
            });
            z16 = true;
        }
        if (z16) {
            return z16;
        }
        if (qVar2.f147648e.f400073h != null) {
            r1.d();
            gn gnVar = qVar2.f147648e;
            String str = gnVar.f400070e;
            et5 et5Var = gnVar.f400073h;
            r1Var.e(str, "", et5Var.f398506e, et5Var.f398505d, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.40

                /* renamed from: d */
                public final /* synthetic */ com.tencent.mm.plugin.remittance.model.q f147986d;

                public AnonymousClass40(com.tencent.mm.plugin.remittance.model.q qVar2) {
                    qVar = qVar2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    com.tencent.mm.plugin.remittance.model.q qVar2 = qVar;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "goto h5: %s", qVar2.f147648e.f400073h.f398507f);
                    com.tencent.mm.wallet_core.ui.r1.Y(RemittanceBusiUI.this.getContext(), qVar2.f147648e.f400073h.f398507f, false);
                }
            }, new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.41
                public AnonymousClass41(RemittanceBusiUI this) {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                }
            });
        } else {
            z18 = false;
        }
        return z18;
    }

    public final void n7(List list) {
        LinkedList linkedList;
        com.tencent.mm.ui.widget.picker.o0 o0Var = new com.tencent.mm.ui.widget.picker.o0(this);
        ArrayList arrayList = new ArrayList();
        i iVar = this.R1;
        mm0 mm0Var = iVar.f148438a;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        an anVar = iVar.f148439b;
        if (((anVar == null || (linkedList = anVar.f394907d) == null || linkedList.size() <= 0) ? false : true) && mm0Var != null) {
            Iterator it = mm0Var.f405020e.iterator();
            while (it.hasNext()) {
                hashSet.add(Long.valueOf(((nm0) it.next()).f405758h));
            }
        }
        Iterator it5 = list.iterator();
        int i16 = 0;
        while (it5.hasNext()) {
            if (hashSet.contains(Long.valueOf(((nm0) it5.next()).f405758h))) {
                arrayList.add(Integer.valueOf(i16));
            }
            i16++;
        }
        String string = getString(R.string.i08);
        if (string != null && string.length() > 0) {
            View view = o0Var.f198906e;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/widget/picker/MultiPicker", "setTextTitle", "(Ljava/lang/CharSequence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/widget/picker/MultiPicker", "setTextTitle", "(Ljava/lang/CharSequence;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            o0Var.f198907f.setText(string);
        }
        o0Var.f198914m = arrayList;
        AnonymousClass26 anonymousClass26 = new tw4.o4() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.26

            /* renamed from: d */
            public final /* synthetic */ List f147961d;

            /* renamed from: e */
            public final /* synthetic */ HashSet f147962e;

            public AnonymousClass26(List list2, HashSet hashSet22) {
                list = list2;
                hashSet = hashSet22;
            }

            @Override // tw4.o4
            public void onCreateMMMenu(tw4.g4 g4Var) {
                LinkedList linkedList2;
                int i162 = RemittanceBusiUI.M2;
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                remittanceBusiUI.U = remittanceBusiUI.f7();
                an anVar2 = remittanceBusiUI.R1.f148439b;
                int i17 = 0;
                boolean z16 = (anVar2 == null || (linkedList2 = anVar2.f394907d) == null || linkedList2.size() <= 0) ? false : true;
                HashSet hashSet3 = hashSet;
                List<nm0> list2 = list;
                if (!z16 || remittanceBusiUI.U <= 0.0d) {
                    for (nm0 nm0Var : list2) {
                        g4Var.s(i17, nm0Var.f405759i, nm0Var.f405761n, null, true);
                        hashSet3.add(Integer.valueOf(i17));
                        i17++;
                    }
                    return;
                }
                int i18 = 0;
                for (nm0 nm0Var2 : list2) {
                    if (nm0Var2.f405767t == 1) {
                        g4Var.s(i18, nm0Var2.f405759i, nm0Var2.f405761n, null, true);
                        hashSet3.add(Integer.valueOf(i18));
                    } else {
                        g4Var.p(i18, nm0Var2.f405759i, nm0Var2.f405761n, 0);
                    }
                    i18++;
                }
            }
        };
        o0Var.f198912k = new tw4.t4() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.27

            /* renamed from: d */
            public final /* synthetic */ HashSet f147964d;

            /* renamed from: e */
            public final /* synthetic */ List f147965e;

            /* renamed from: f */
            public final /* synthetic */ com.tencent.mm.ui.widget.picker.o0 f147966f;

            public AnonymousClass27(HashSet hashSet22, List list2, com.tencent.mm.ui.widget.picker.o0 o0Var2) {
                hashSet = hashSet22;
                list = list2;
                o0Var = o0Var2;
            }

            @Override // tw4.t4
            public void onMMMenuItemSelected(MenuItem menuItem, int i162) {
                int i17;
                boolean z16;
                if (hashSet.contains(Integer.valueOf(i162))) {
                    return;
                }
                List list2 = list;
                if (i162 < list2.size()) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15235, 4);
                    nm0 nm0Var = (nm0) list2.get(i162);
                    com.tencent.mm.ui.widget.picker.o0 o0Var2 = o0Var;
                    com.tencent.mm.ui.widget.picker.m0 m0Var = o0Var2.f198915n;
                    ArrayList arrayListA = m0Var != null ? m0Var.a() : new ArrayList();
                    boolean zContains = arrayListA.contains(Integer.valueOf(i162));
                    boolean z17 = !zContains;
                    LinkedList linkedList2 = new LinkedList();
                    Iterator it6 = arrayListA.iterator();
                    while (it6.hasNext()) {
                        int iIntValue = ((Integer) it6.next()).intValue();
                        if (iIntValue < list2.size() && (z17 || i162 != iIntValue)) {
                            linkedList2.add((nm0) list2.get(iIntValue));
                        }
                    }
                    if (z17) {
                        linkedList2.add(nm0Var);
                    }
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    i iVar2 = remittanceBusiUI.R1;
                    if (!z17) {
                        nm0Var = null;
                    }
                    if (iVar2.f148439b == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavorInfoPicked", "error setFavorInfoList currentFavorResp is null", null);
                        i17 = 0;
                    } else {
                        String string2 = nm0Var != null ? new BigInteger(Long.toBinaryString(nm0Var.f405758h), 2).toString() : null;
                        LinkedList<mm0> linkedList22 = new LinkedList();
                        Iterator it52 = iVar2.f148439b.f394908e.iterator();
                        while (it52.hasNext()) {
                            mm0 mm0Var2 = (mm0) it52.next();
                            if (nm0Var == null || (!com.tencent.mm.sdk.platformtools.x8.K0(string2) && mm0Var2.f405019d.contains(string2))) {
                                linkedList22.add(mm0Var2);
                            }
                        }
                        LinkedList linkedList3 = new LinkedList();
                        for (mm0 mm0Var22 : linkedList22) {
                            if (mm0Var22.f405020e.size() == 0) {
                                z16 = false;
                                break;
                            }
                            HashSet hashSet3 = new HashSet();
                            Iterator it62 = linkedList2.iterator();
                            while (it62.hasNext()) {
                                hashSet3.add(Long.valueOf(((nm0) it62.next()).f405758h));
                            }
                            Iterator it7 = mm0Var22.f405020e.iterator();
                            while (it7.hasNext()) {
                                if (!hashSet3.contains(Long.valueOf(((nm0) it7.next()).f405758h))) {
                                    z16 = false;
                                    break;
                                }
                            }
                            z16 = true;
                            if (z16) {
                                linkedList3.add(mm0Var22);
                            }
                        }
                        if (linkedList3.size() > 0) {
                            Collections.sort(linkedList3, new h(iVar2));
                            i17 = 0;
                            iVar2.f148438a = (mm0) linkedList3.get(0);
                        } else {
                            i17 = 0;
                            iVar2.f148438a = null;
                        }
                    }
                    mm0 mm0Var3 = remittanceBusiUI.R1.f148438a;
                    HashSet hashSet22 = new HashSet();
                    if (mm0Var3 != null) {
                        Iterator it8 = mm0Var3.f405020e.iterator();
                        while (it8.hasNext()) {
                            hashSet22.add(Long.valueOf(((nm0) it8.next()).f405758h));
                        }
                    }
                    HashMap map = new HashMap();
                    Iterator it9 = list2.iterator();
                    int i18 = i17;
                    while (it9.hasNext()) {
                        if (hashSet22.contains(Long.valueOf(((nm0) it9.next()).f405758h))) {
                            map.put(Integer.valueOf(i18), Boolean.TRUE);
                        } else {
                            map.put(Integer.valueOf(i18), Boolean.FALSE);
                        }
                        if (i18 == i162) {
                            map.put(Integer.valueOf(i18), Boolean.valueOf(zContains));
                        }
                        i18++;
                    }
                    com.tencent.mm.ui.widget.picker.m0 m0Var2 = o0Var2.f198915n;
                    if (m0Var2 != null) {
                        m0Var2.f198890e = map;
                        m0Var2.notifyDataSetChanged();
                    }
                }
            }
        };
        o0Var2.f198916o = new com.tencent.mm.ui.widget.picker.n0() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.28
            public AnonymousClass28() {
            }

            @Override // com.tencent.mm.ui.widget.picker.n0
            public void a(boolean z16, ArrayList arrayList3) {
                if (z16) {
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    mm0 mm0Var2 = remittanceBusiUI.R1.f148438a;
                    Object[] objArr = new Object[1];
                    objArr[0] = mm0Var2 == null ? "" : com.tencent.mm.plugin.remittance.model.a.c(mm0Var2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onFavorSelected %s ", objArr);
                    remittanceBusiUI.p7();
                }
            }
        };
        anonymousClass26.onCreateMMMenu(o0Var2.f198913l);
        com.tencent.mm.ui.widget.picker.m0 m0Var = new com.tencent.mm.ui.widget.picker.m0(o0Var2, o0Var2.f198904c);
        o0Var2.f198915n = m0Var;
        if (o0Var2.f198914m != null) {
            for (int i17 = 0; i17 < m0Var.getCount(); i17++) {
                if (o0Var2.f198914m.contains(Integer.valueOf(i17))) {
                    m0Var.f198890e.put(Integer.valueOf(i17), Boolean.TRUE);
                } else {
                    m0Var.f198890e.put(Integer.valueOf(i17), Boolean.FALSE);
                }
            }
        }
        o0Var2.f198905d.setAdapter((ListAdapter) o0Var2.f198915n);
        o0Var2.f198908g.setOnClickListener(new com.tencent.mm.ui.widget.picker.i0(o0Var2));
        o0Var2.f198909h.setOnClickListener(new com.tencent.mm.ui.widget.picker.j0(o0Var2));
        if (o0Var2.f198902a != null) {
            tw4.g4 g4Var = o0Var2.f198913l;
            if (g4Var != null && g4Var.size() > 3) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) o0Var2.f198903b.getLayoutParams();
                layoutParams.height = o0Var2.f198910i;
                o0Var2.f198903b.setLayoutParams(layoutParams);
            }
            o0Var2.f198902a.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o7(com.tencent.mm.plugin.remittance.model.q r24) {
        /*
            Method dump skipped, instructions count: 1583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.o7(com.tencent.mm.plugin.remittance.model.q):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onActivityResult requestCode %s resultCode %s %s", Integer.valueOf(i16), Integer.valueOf(i17), intent);
        if (i16 == 3) {
            RemittanceF2fDynamicCodeUI remittanceF2fDynamicCodeUI = this.f147891g2;
            if (remittanceF2fDynamicCodeUI != null) {
                remittanceF2fDynamicCodeUI.hideProgress();
                this.f147891g2 = null;
            }
            if (this.f147905o2) {
                this.f147905o2 = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "back from dynamic ui to hkcashier, finish busi ui", null);
                finish();
                return;
            }
            i7(i17 == -1, intent);
        } else if (i16 == 1) {
            i7(i17 == -1, intent);
        } else if (i16 == 2) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("INTENT_RESULT_TOKEN");
                this.F1 = stringExtra;
                this.W1 = 0.0d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onActivityResult _result_token: %s", stringExtra);
                b7(false, intent.getStringExtra("INTENT_REQKEY"));
            } else {
                r7();
            }
        } else if (i16 == 4) {
            this.f147897k2 = true;
        } else if (i16 == 5) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "back from hk cashier, finish", null);
            finish();
        }
        super.onActivityResult(i16, i17, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x02b6  */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 803
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.H2.dead();
        this.K2.dead();
        this.I2.dead();
        this.J2.dead();
        removeSceneEndListener(1633);
        removeSceneEndListener(1241);
        removeSceneEndListener(2677);
        removeSceneEndListener(2504);
        removeSceneEndListener(2702);
        removeSceneEndListener(2682);
        this.B2.dead();
        this.L2.dead();
        qe4.b.c(this.f147887e2);
        com.tencent.mm.sdk.platformtools.x3.l(this.f147934x2);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.widget.dialog.i
    public void onDialogDismiss(Dialog dialog) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onDialogDismiss()", null);
        com.tencent.mm.sdk.platformtools.x3.i(this.f147934x2, 300L);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        WcPayKeyboard wcPayKeyboard = this.Q;
        if (wcPayKeyboard == null || !wcPayKeyboard.onKeyUp(i16, keyEvent)) {
            return super.onKeyUp(i16, keyEvent);
        }
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onPause()", null);
        if (this.f147920t1 || this.Q.p()) {
            return;
        }
        this.f147930w2 = 3;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "onResume()", null);
        r1.d();
        q1.f148592a.a(this);
        if (this.f147930w2 == 3 && isHandleAutoShowNormalStWcKb() && !this.N1) {
            showNormalStWcKb();
        }
        if (this.f147920t1) {
            return;
        }
        this.f147930w2 = 2;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("pageHasRestored", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "[onSaveInstanceState]", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0432  */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.tencent.mm.plugin.remittance.model.e, com.tencent.mm.plugin.remittance.model.f] */
    /* JADX WARN: Type inference failed for: r5v15 */
    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r33, int r34, java.lang.String r35, com.tencent.mm.modelbase.n1 r36) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 1551
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }

    public final boolean p7() {
        boolean z16;
        if (this.f147902n == null || this.Q1 == null) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "tryShowFavor ", null);
            an anVar = this.Q1.f147453n;
            boolean z17 = anVar != null && anVar.f394907d.size() > 0;
            if (((LinkedList) this.Q1.f147452m).size() > 0) {
                z17 = true;
            }
            i iVar = this.R1;
            an anVar2 = iVar.f148439b;
            if ((anVar2 != null ? anVar2.f394907d : new LinkedList()).size() > 0) {
                z17 = true;
            }
            boolean zD = this.S1.d();
            if (z17 || zD) {
                View view = this.H;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.Z1.a();
                View view2 = this.f147902n;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.f147904o;
                int i16 = z17 ? 0 : 8;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(i16));
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f147913r;
                int i17 = zD ? 0 : 8;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(Integer.valueOf(i17));
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                boolean z18 = z17 && zD;
                View view5 = this.f147910q;
                int i18 = z18 ? 0 : 8;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(Integer.valueOf(i18));
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (z17) {
                    this.f147906p.setText(this.Q1.f147448f);
                    this.f147906p.setTextColor(getContext().getResources().getColor(R.color.FG_2));
                    mm0 mm0Var = iVar.f148438a;
                    if (mm0Var != null) {
                        this.f147906p.setTextColor(getContext().getResources().getColor(R.color.FG_0));
                        this.f147906p.setText(mm0Var.f405024i);
                    } else {
                        an anVar3 = iVar.f148439b;
                        String str = anVar3 == null ? "" : anVar3.f394911h;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            this.f147906p.setTextColor(getContext().getResources().getColor(R.color.FG_2));
                            this.f147906p.setText(str);
                        }
                    }
                    this.f147904o.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.14
                        public AnonymousClass14() {
                        }

                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View v16, MotionEvent v17) {
                            /*
                                this = this;
                                java.lang.String r0 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$14"
                                java.lang.String r1 = "android/view/View$OnTouchListener"
                                java.lang.String r2 = "onTouch"
                                java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                                java.util.ArrayList r4 = new java.util.ArrayList
                                r4.<init>()
                                r4.add(r7)
                                r4.add(r8)
                                java.lang.Object[] r5 = r4.toArray()
                                r4.clear()
                                r4 = r6
                                ie0.a.b(r0, r1, r2, r3, r4, r5)
                                int r7 = r8.getAction()
                                com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI r8 = com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.this
                                if (r7 == 0) goto L38
                                r0 = 1
                                if (r7 == r0) goto L30
                                r0 = 2
                                if (r7 == r0) goto L38
                                r0 = 3
                                if (r7 == r0) goto L30
                                goto L3f
                            L30:
                                android.widget.TextView r7 = r8.f147906p
                                r8 = 1065353216(0x3f800000, float:1.0)
                                r7.setAlpha(r8)
                                goto L3f
                            L38:
                                android.widget.TextView r7 = r8.f147906p
                                r8 = 1056964608(0x3f000000, float:0.5)
                                r7.setAlpha(r8)
                            L3f:
                                java.lang.String r2 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$14"
                                java.lang.String r3 = "android/view/View$OnTouchListener"
                                java.lang.String r4 = "onTouch"
                                java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                                r0 = 0
                                r1 = r6
                                ie0.a.i(r0, r1, r2, r3, r4, r5)
                                r7 = 0
                                return r7
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.AnonymousClass14.onTouch(android.view.View, android.view.MotionEvent):boolean");
                        }
                    });
                    this.f147904o.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.15
                        public AnonymousClass15() {
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view6) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(view6);
                            Object[] array = arrayList6.toArray();
                            arrayList6.clear();
                            ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            g0Var.c(15235, 3);
                            RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                            if (remittanceBusiUI.f147907p0 == 56) {
                                g0Var.c(19821, 7, remittanceBusiUI.f147903n2, 0);
                            }
                            RemittanceBusiUI.M6(remittanceBusiUI);
                            ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                        }
                    });
                }
                if (zD) {
                    t7();
                }
                this.I.setText(com.tencent.mm.wallet_core.ui.r1.o(e7() / 100.0d));
                if (iVar.f148438a != null) {
                    this.I.setText(com.tencent.mm.wallet_core.ui.r1.o(r0.f405022g / 100.0d));
                }
                if (com.tencent.mm.sdk.platformtools.x8.F(this.I.getText().toString(), 0.0d) == 0.0d) {
                    this.I.setTextColor(getContext().getResources().getColor(R.color.FG_2));
                    this.f147881J.setTextColor(getContext().getResources().getColor(R.color.FG_2));
                } else {
                    this.I.setTextColor(getContext().getResources().getColor(R.color.a0c));
                    this.f147881J.setTextColor(getContext().getResources().getColor(R.color.a0c));
                }
                z16 = true;
            } else {
                View view6 = this.f147902n;
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f147882a2.a();
                View view7 = this.H;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "tryShowFavor", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                z16 = false;
            }
        }
        com.tencent.mm.ui.tools.s6.b(this, this.R, findViewById(R.id.lwe), findViewById(R.id.lwe), findViewById(R.id.lwd), 24, is4.a.b(getContext(), 96), false);
        return z16;
    }

    public final void q7(com.tencent.mm.plugin.remittance.model.e eVar, com.tencent.mm.plugin.remittance.model.f fVar, int i16) {
        if (this.V1) {
            this.I.setText(com.tencent.mm.wallet_core.ui.r1.o(e7() / 100.0d));
            this.I.setTextColor(getContext().getResources().getColor(R.color.a0c));
            this.f147881J.setTextColor(getContext().getResources().getColor(R.color.a0c));
            Runnable runnable = this.f147938y2;
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
            double dF7 = f7();
            this.U = dF7;
            long jRound = Math.round(dF7 * 100.0d);
            if (jRound <= 0) {
                Z6(this.Q1.f147448f);
                com.tencent.mm.plugin.remittance.model.n nVar = this.X1;
                if (nVar != null) {
                    nVar.f147598n = true;
                    return;
                }
                return;
            }
            if (this.S1.d()) {
                this.f147906p.setTextColor(getContext().getResources().getColor(R.color.tk));
                this.S1.f148333d = true;
                t7();
            }
            com.tencent.mm.plugin.remittance.model.m mVar = new com.tencent.mm.plugin.remittance.model.m();
            int i17 = (int) jRound;
            mVar.f147572a = i17;
            mVar.f147573b = i17 + ((int) this.S1.c());
            mVar.f147574c = this.f147907p0;
            BusiRemittanceResp busiRemittanceResp = this.Q1;
            mVar.f147575d = busiRemittanceResp.f147449g;
            mVar.f147576e = this.X;
            mVar.f147577f = this.f147898l1;
            mVar.f147578g = busiRemittanceResp.f147450h;
            mVar.f147579h = this.f147940z1;
            mVar.f147580i = this.V;
            mVar.f147581j = busiRemittanceResp.f147451i;
            mVar.f147582k = eVar == null ? 0 : 1;
            if (this.S1.d()) {
                mVar.f147583l = this.S1.b().f403179f;
            }
            this.X1 = new com.tencent.mm.plugin.remittance.model.n(mVar, eVar, fVar);
            com.tencent.mm.sdk.platformtools.x3.i(runnable, i16);
        }
    }

    public final void r7() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "unLockFavorimp", null);
        if (this.R1.f148438a != null || this.S1.d()) {
            doSceneProgress(new com.tencent.mm.plugin.remittance.model.s(a7((int) Math.round(this.U * 100.0d)), this.T1), false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "do NetSceneBusiF2fUnlockFavor FavorComposeInfo and ExtraBuyInfo is null", null);
        }
    }

    public final void s7() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.Y)) {
            this.f147894i.setVisibility(8);
            this.f147900m.setVisibility(0);
            String string = getString(R.string.hyf);
            com.tencent.mm.wallet_core.ui.r1.y0(this.f147900m, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new com.tencent.mm.wallet_core.ui.z() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.56
                public AnonymousClass56() {
                }

                @Override // com.tencent.mm.wallet_core.ui.z
                public void onClick(View view) {
                    RemittanceBusiUI.U6(RemittanceBusiUI.this);
                }
            }, true), getContext());
            return;
        }
        this.f147894i.setVisibility(0);
        this.f147900m.setVisibility(8);
        String string2 = getString(R.string.i05);
        String string3 = getString(R.string.b9z, this.Y, string2);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this, string3);
        com.tencent.mm.wallet_core.ui.r1.y0(this.f147894i, spannableStringI.toString(), spannableStringI.length() - string2.length(), spannableStringI.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new com.tencent.mm.wallet_core.ui.z() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.55
            public AnonymousClass55() {
            }

            @Override // com.tencent.mm.wallet_core.ui.z
            public void onClick(View view) {
                RemittanceBusiUI.U6(RemittanceBusiUI.this);
            }
        }, true), getContext());
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean shouldEnsureSoterConnection() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.remittance.model.r1.class);
    }

    public final void t7() {
        this.f147928w.setText(this.S1.b().f403177d);
        TextView textView = this.f147928w;
        c cVar = this.S1;
        int iA = cVar.a();
        Context context = cVar.f148330a;
        textView.setTextColor(iA > 0 ? context.getResources().getColor(R.color.a7) : context.getResources().getColor(R.color.tk));
        boolean z16 = false;
        if (this.S1.b().f403179f.size() > 1) {
            View view = this.f147922u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f147931x.setVisibility(8);
            View view2 = this.f147935y;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((RelativeLayout.LayoutParams) this.f147925v.getLayoutParams()).addRule(0, R.id.dxk);
            this.f147919t.setOnClickListener(null);
            this.f147919t.setOnTouchListener(null);
            this.f147913r.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.20
                public AnonymousClass20() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v16, MotionEvent v17) {
                    /*
                        this = this;
                        java.lang.String r0 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$20"
                        java.lang.String r1 = "android/view/View$OnTouchListener"
                        java.lang.String r2 = "onTouch"
                        java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        r4.add(r7)
                        r4.add(r8)
                        java.lang.Object[] r5 = r4.toArray()
                        r4.clear()
                        r4 = r6
                        ie0.a.b(r0, r1, r2, r3, r4, r5)
                        int r7 = r8.getAction()
                        com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI r8 = com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.this
                        if (r7 == 0) goto L38
                        r0 = 1
                        if (r7 == r0) goto L30
                        r0 = 2
                        if (r7 == r0) goto L38
                        r0 = 3
                        if (r7 == r0) goto L30
                        goto L3f
                    L30:
                        android.widget.TextView r7 = r8.f147928w
                        r8 = 1065353216(0x3f800000, float:1.0)
                        r7.setAlpha(r8)
                        goto L3f
                    L38:
                        android.widget.TextView r7 = r8.f147928w
                        r8 = 1056964608(0x3f000000, float:0.5)
                        r7.setAlpha(r8)
                    L3f:
                        java.lang.String r2 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$20"
                        java.lang.String r3 = "android/view/View$OnTouchListener"
                        java.lang.String r4 = "onTouch"
                        java.lang.String r5 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                        r0 = 0
                        r1 = r6
                        ie0.a.i(r0, r1, r2, r3, r4, r5)
                        r7 = 0
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.AnonymousClass20.onTouch(android.view.View, android.view.MotionEvent):boolean");
                }
            });
            this.f147913r.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.21
                public AnonymousClass21() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(view3);
                    Object[] array = arrayList3.toArray();
                    arrayList3.clear();
                    ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                    com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
                    if (nVar != null && !nVar.f147596i) {
                        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    } else {
                        RemittanceBusiUI.N6(remittanceBusiUI);
                        ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$21", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                }
            });
            return;
        }
        View view3 = this.f147935y;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f147931x.setVisibility(0);
        View view4 = this.f147922u;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI", "updateExtraBuyFavorItemView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((RelativeLayout.LayoutParams) this.f147925v.getLayoutParams()).addRule(0, R.id.dxg);
        this.f147931x.setChecked(((jj0) this.S1.b().f403179f.getFirst()).f402432o);
        CheckBox checkBox = this.f147931x;
        c cVar2 = this.S1;
        if (!cVar2.f148333d && (cVar2.b().f403179f.size() != 1 || cVar2.a() > 0)) {
            z16 = true;
        }
        checkBox.setEnabled(z16);
        this.f147913r.setOnTouchListener(null);
        this.f147913r.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.16

            /* renamed from: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI$16$1 */
            public class AnonymousClass1 implements DialogInterface.OnClickListener {
                public AnonymousClass1(AnonymousClass16 this) {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                }
            }

            public AnonymousClass16() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view5) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(view5);
                Object[] array = arrayList5.toArray();
                arrayList5.clear();
                ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                com.tencent.mm.plugin.remittance.model.n nVar = remittanceBusiUI.X1;
                if (nVar != null && !nVar.f147596i) {
                    ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                boolean zIsEnabled = remittanceBusiUI.f147931x.isEnabled();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceBusiUI", "clicked extrabuy favor view, enabled=%b", Boolean.valueOf(zIsEnabled));
                if (zIsEnabled) {
                    remittanceBusiUI.f147931x.setChecked(!r13.isChecked());
                } else {
                    String str = ((jj0) remittanceBusiUI.S1.b().f403179f.getFirst()).f402431n;
                    r1.d();
                    q1.f148592a.e(str, null, remittanceBusiUI.getContext().getString(R.string.fz1), null, new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.16.1
                        public AnonymousClass1(AnonymousClass16 this) {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i16) {
                        }
                    }, null);
                }
                ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f147919t.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.17
            public AnonymousClass17() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v16, MotionEvent v17) {
                /*
                    this = this;
                    java.lang.String r0 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                    java.lang.String r1 = "android/view/View$OnTouchListener"
                    java.lang.String r2 = "onTouch"
                    java.lang.String r3 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.util.ArrayList r4 = new java.util.ArrayList
                    r4.<init>()
                    r5 = r25
                    r4.add(r5)
                    r6 = r26
                    r4.add(r6)
                    java.lang.Object[] r5 = r4.toArray()
                    r4.clear()
                    r4 = r24
                    ie0.a.b(r0, r1, r2, r3, r4, r5)
                    int r0 = r26.getAction()
                    r7 = r24
                    com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI r1 = com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.this
                    r8 = 0
                    if (r0 == 0) goto L80
                    r2 = 1
                    if (r0 == r2) goto L39
                    r2 = 2
                    if (r0 == r2) goto L80
                    r2 = 3
                    if (r0 == r2) goto L39
                    goto Lc8
                L39:
                    android.view.View r0 = r1.f147922u
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.lang.ThreadLocal r2 = je0.c.f279565a
                    r2 = 1065353216(0x3f800000, float:1.0)
                    java.lang.Float r2 = java.lang.Float.valueOf(r2)
                    r1.add(r2)
                    java.util.Collections.reverse(r1)
                    java.lang.Object[] r10 = r1.toArray()
                    java.lang.String r11 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                    java.lang.String r12 = "onTouch"
                    java.lang.String r13 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.lang.String r14 = "android/view/View_EXEC_"
                    java.lang.String r15 = "setAlpha"
                    java.lang.String r16 = "(F)V"
                    r9 = r0
                    ie0.a.d(r9, r10, r11, r12, r13, r14, r15, r16)
                    java.lang.Object r1 = r1.get(r8)
                    java.lang.Float r1 = (java.lang.Float) r1
                    float r1 = r1.floatValue()
                    r0.setAlpha(r1)
                    java.lang.String r10 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                    java.lang.String r11 = "onTouch"
                    java.lang.String r12 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.lang.String r13 = "android/view/View_EXEC_"
                    java.lang.String r14 = "setAlpha"
                    java.lang.String r15 = "(F)V"
                    r9 = r0
                    ie0.a.f(r9, r10, r11, r12, r13, r14, r15)
                    goto Lc8
                L80:
                    android.view.View r0 = r1.f147922u
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.lang.ThreadLocal r2 = je0.c.f279565a
                    r2 = 1056964608(0x3f000000, float:0.5)
                    java.lang.Float r2 = java.lang.Float.valueOf(r2)
                    r1.add(r2)
                    java.util.Collections.reverse(r1)
                    java.lang.Object[] r17 = r1.toArray()
                    java.lang.String r18 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                    java.lang.String r19 = "onTouch"
                    java.lang.String r20 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.lang.String r21 = "android/view/View_EXEC_"
                    java.lang.String r22 = "setAlpha"
                    java.lang.String r23 = "(F)V"
                    r16 = r0
                    ie0.a.d(r16, r17, r18, r19, r20, r21, r22, r23)
                    java.lang.Object r1 = r1.get(r8)
                    java.lang.Float r1 = (java.lang.Float) r1
                    float r1 = r1.floatValue()
                    r0.setAlpha(r1)
                    java.lang.String r17 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                    java.lang.String r18 = "onTouch"
                    java.lang.String r19 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    java.lang.String r20 = "android/view/View_EXEC_"
                    java.lang.String r21 = "setAlpha"
                    java.lang.String r22 = "(F)V"
                    r16 = r0
                    ie0.a.f(r16, r17, r18, r19, r20, r21, r22)
                Lc8:
                    java.lang.String r3 = "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$17"
                    java.lang.String r4 = "android/view/View$OnTouchListener"
                    java.lang.String r5 = "onTouch"
                    java.lang.String r6 = "(Landroid/view/View;Landroid/view/MotionEvent;)Z"
                    r1 = 0
                    r2 = r24
                    ie0.a.i(r1, r2, r3, r4, r5, r6)
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.AnonymousClass17.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
        this.f147919t.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.18
            public AnonymousClass18() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view5) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(view5);
                Object[] array = arrayList5.toArray();
                arrayList5.clear();
                ie0.a.b("com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                RemittanceBusiUI.N6(RemittanceBusiUI.this);
                ie0.a.h(this, "com/tencent/mm/plugin/remittance/ui/RemittanceBusiUI$18", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.f147931x.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.19
            public AnonymousClass19() {
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z162) {
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                c cVar3 = remittanceBusiUI.S1;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExtraBuyInfoHelper", "set %d selected: %b", Long.valueOf(((jj0) cVar3.b().f403179f.getFirst()).f402424d), Boolean.valueOf(z162));
                kj0 kj0Var = cVar3.f148331b;
                if (kj0Var != null) {
                    ((jj0) kj0Var.f403179f.getFirst()).f402432o = z162;
                }
                kj0 kj0Var2 = cVar3.f148332c;
                if (kj0Var2 != null) {
                    ((jj0) kj0Var2.f403179f.getFirst()).f402432o = z162;
                }
                remittanceBusiUI.q7(null, null, 0);
            }
        });
    }

    public final void u7() {
        double dF7 = f7();
        this.U = dF7;
        if (dF7 <= 0.0d) {
            this.f147904o.setClickable(false);
            this.f147904o.setEnabled(false);
            this.f147904o.setOnClickListener(null);
            WcPayKeyboard wcPayKeyboard = this.Q;
            if (wcPayKeyboard != null) {
                wcPayKeyboard.e(false);
            }
            this.K.setEnabled(false);
            return;
        }
        this.f147904o.setEnabled(true);
        this.f147904o.setClickable(true);
        WcPayKeyboard wcPayKeyboard2 = this.Q;
        if (wcPayKeyboard2 != null) {
            wcPayKeyboard2.e(true);
        }
        if (!this.N1) {
            this.K.setEnabled(true);
        } else if (this.K.getVisibility() != 0 || com.tencent.mm.sdk.platformtools.x8.J0(this.F.getText())) {
            this.K.setEnabled(false);
        } else {
            this.K.setEnabled(true);
        }
        this.f147904o.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.remittance.ui.RemittanceBusiUI.47
            public AnonymousClass47() {
            }

            @Override // com.tencent.mm.wallet_core.ui.z1
            public void onRealClick(View view) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(15235, 3);
                RemittanceBusiUI remittanceBusiUI = RemittanceBusiUI.this;
                if (remittanceBusiUI.f147907p0 == 56) {
                    g0Var.c(19821, 7, remittanceBusiUI.f147903n2, 0);
                }
                RemittanceBusiUI.M6(remittanceBusiUI);
            }
        });
    }
}
