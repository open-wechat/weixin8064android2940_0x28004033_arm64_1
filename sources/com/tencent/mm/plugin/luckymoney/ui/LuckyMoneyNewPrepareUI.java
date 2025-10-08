package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Intent;
import android.text.Editable;
import android.text.InputFilter;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import c75.r;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.HKCashierJSApiPayResultEvent;
import com.tencent.mm.autogen.events.PayLoopInterruptEvent;
import com.tencent.mm.autogen.events.Show261AlertEvent;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonDataStruct;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tenpay.android.wechat.MyKeyboardWindow;
import g23.f0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.em3;
import wq4.ja5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI;", "Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBaseUI;", "Lcom/tencent/mm/plugin/luckymoney/ui/nj;", "Lv95/v;", "<init>", "()V", "com/tencent/mm/plugin/luckymoney/ui/ba", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LuckyMoneyNewPrepareUI extends LuckyMoneyBaseUI implements nj, v95.v {
    public RelativeLayout A;
    public ChatFooterPanel A1;
    public ImageView B;
    public b B1;
    public View C;
    public ViewGroup C1;
    public MMPAGView D;
    public View D1;
    public s65.v1 E;
    public IEmojiInfo E1;
    public kotlinx.coroutines.x0 F;
    public RedEnvSendWithEmoticonClickStruct F1;
    public boolean G;
    public RedEnvSendWithEmoticonDataStruct G1;
    public TextView H;
    public int H1;
    public ViewGroup I;

    /* renamed from: J */
    public TextView f137557J;
    public int J1;
    public ViewGroup K;
    public int K1;
    public TextView L;
    public String L1;
    public ImageView M;
    public String M1;
    public TextView N;
    public String N1;
    public boolean O1;
    public ViewGroup P;
    public boolean P1;
    public WeImageView Q;
    public boolean Q1;
    public TextView R;
    public boolean R1;
    public WcPayBannerView S;
    public boolean S1;
    public boolean T1;
    public int U;
    public WcPayKeyboard U1;
    public int V;
    public float V1;
    public String W;
    public float W1;
    public int X;
    public boolean Y;
    public int Z;
    public ja5 Z1;

    /* renamed from: a2 */
    public boolean f137558a2;

    /* renamed from: b2 */
    public com.tencent.mm.plugin.luckymoney.model.j f137559b2;

    /* renamed from: c2 */
    public boolean f137560c2;

    /* renamed from: d2 */
    public final IListener f137561d2;

    /* renamed from: e2 */
    public final IListener f137562e2;

    /* renamed from: f2 */
    public int f137563f2;

    /* renamed from: g2 */
    public String f137564g2;

    /* renamed from: h */
    public LuckyMoneyNumInputView f137565h;

    /* renamed from: h2 */
    public int f137566h2;

    /* renamed from: i */
    public LuckyMoneyMoneyInputView f137567i;

    /* renamed from: i2 */
    public long f137568i2;

    /* renamed from: j2 */
    public long f137569j2;

    /* renamed from: k2 */
    public String f137570k2;

    /* renamed from: l1 */
    public int f137571l1;

    /* renamed from: l2 */
    public boolean f137572l2;

    /* renamed from: m */
    public LuckyMoneyTextInputView f137573m;

    /* renamed from: m2 */
    public boolean f137574m2;

    /* renamed from: n */
    public TextView f137575n;

    /* renamed from: n2 */
    public boolean f137576n2;

    /* renamed from: o */
    public Button f137577o;

    /* renamed from: o2 */
    public boolean f137578o2;

    /* renamed from: p */
    public Button f137579p;

    /* renamed from: p0 */
    public com.tencent.mm.plugin.luckymoney.model.x0 f137580p0;

    /* renamed from: p1 */
    public com.tencent.mm.sdk.platformtools.e4 f137581p1;

    /* renamed from: p2 */
    public final IListener f137582p2;

    /* renamed from: q */
    public View f137583q;

    /* renamed from: q2 */
    public int f137585q2;

    /* renamed from: r */
    public TextView f137586r;

    /* renamed from: s */
    public Dialog f137588s;

    /* renamed from: s1 */
    public String f137589s1;

    /* renamed from: t */
    public Dialog f137590t;

    /* renamed from: t1 */
    public RealnameGuideHelper f137591t1;

    /* renamed from: u */
    public Dialog f137592u;

    /* renamed from: v */
    public View f137594v;

    /* renamed from: v1 */
    public String f137595v1;

    /* renamed from: w */
    public View f137596w;

    /* renamed from: w1 */
    public boolean f137597w1;

    /* renamed from: x */
    public ViewGroup f137598x;

    /* renamed from: x0 */
    public com.tencent.mm.plugin.luckymoney.model.m f137599x0;

    /* renamed from: x1 */
    public String f137600x1;

    /* renamed from: y */
    public MMScrollView f137601y;

    /* renamed from: y0 */
    public String f137602y0;

    /* renamed from: y1 */
    public String f137603y1;

    /* renamed from: z */
    public TextView f137604z;

    /* renamed from: z1 */
    public String f137605z1;

    /* renamed from: r2 */
    public static final String f137548r2 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf7";

    /* renamed from: s2 */
    public static final String f137549s2 = "https://hkwallet.moneydata.hk/hybrid/www/weixin/hongbao_hk_v2/zh_hk/faq.shtml";

    /* renamed from: t2 */
    public static final int f137550t2 = 1;

    /* renamed from: u2 */
    public static final int f137551u2 = 2;

    /* renamed from: v2 */
    public static final int f137552v2 = 3;

    /* renamed from: w2 */
    public static final int f137553w2 = 4;

    /* renamed from: x2 */
    public static final int f137554x2 = 5;

    /* renamed from: y2 */
    public static final int f137555y2 = 6;

    /* renamed from: z2 */
    public static final int f137556z2 = 1;
    public static final int A2 = 2;
    public static final int B2 = 3;
    public static final int C2 = 2;
    public static final int D2 = 1;
    public static final int E2 = 8;
    public static final int F2 = 1;
    public static final int G2 = 1;
    public static final double H2 = 0.01d;
    public static final int I2 = 401;
    public static final int J2 = 402;
    public static final int K2 = 5000;
    public static final int L2 = 268502454;
    public static final int M2 = 1;
    public static final int N2 = 2;
    public static final int O2 = 1;
    public final z5 T = new z5();

    /* renamed from: q1 */
    public int f137584q1 = 1;

    /* renamed from: r1 */
    public String f137587r1 = com.tencent.mm.wallet_core.ui.r1.l("CNY");

    /* renamed from: u1 */
    public String f137593u1 = "";
    public int I1 = 1;
    public int X1 = 1;
    public String Y1 = "";

    public LuckyMoneyNewPrepareUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f137561d2 = new IListener<PayLoopInterruptEvent>(b0Var) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI$mPayLoopInterruptListener$1
            {
                this.__eventId = 1264607315;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                PayLoopInterruptEvent event = (PayLoopInterruptEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (1 != event.f51958g.f212829a) {
                    return false;
                }
                this.f137607d.finish();
                return false;
            }
        };
        this.f137562e2 = new IListener<HKCashierJSApiPayResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI$hkCashierPayResultIListener$1
            {
                this.__eventId = -1594159370;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HKCashierJSApiPayResultEvent event = (HKCashierJSApiPayResultEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                String str = LuckyMoneyNewPrepareUI.f137548r2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "hkCashierPayResultIListener callback", null);
                if (event.f51775g.f212701a == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "hkCashierPayResultIListener callback paysucc", null);
                    event.f51775g.f212702b = 1;
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    fa faVar = new fa(this.f137606d);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(faVar, 200L, false);
                }
                dead();
                return true;
            }
        };
        this.f137564g2 = "";
        this.f137570k2 = "";
        this.f137582p2 = new IListener<Show261AlertEvent>(b0Var) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI$mShow261AlertEventIListener$1
            {
                this.__eventId = -2016047906;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Dialog dialog;
                Show261AlertEvent event = (Show261AlertEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f137608d;
                Dialog dialog2 = luckyMoneyNewPrepareUI.f137588s;
                if (dialog2 != null) {
                    if ((dialog2.isShowing()) && (dialog = luckyMoneyNewPrepareUI.f137588s) != null) {
                        dialog.dismiss();
                    }
                }
                rf4.a aVar = event.f52123g.f213875a;
                if (aVar != null && aVar.a()) {
                    String str = LuckyMoneyNewPrepareUI.f137548r2;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "show 261 alert item", null);
                    luckyMoneyNewPrepareUI.f137578o2 = true;
                    tw4.e1.z(luckyMoneyNewPrepareUI.getContext(), aVar.f344966a, "", aVar.f344968c, aVar.f344967b, new db(aVar, luckyMoneyNewPrepareUI), new eb(luckyMoneyNewPrepareUI));
                }
                return false;
            }
        };
    }

    public static final void M6(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI, byte[] bArr, boolean z16, boolean z17) throws ClassNotFoundException {
        luckyMoneyNewPrepareUI.G = true;
        Intent intent = new Intent(luckyMoneyNewPrepareUI.getContext(), (Class<?>) LuckyMoneyPickEnvelopeUI.class);
        if (bArr != null) {
            if ((!(bArr.length == 0)) && bArr.length > 0) {
                intent.putExtra("key_has_resp", true);
            }
        }
        intent.putExtra("key_session_id", luckyMoneyNewPrepareUI.N1);
        intent.putExtra("key_has_source", z16);
        intent.putExtra("key_has_reddot", z17);
        intent.putExtra("key_exchange_title", luckyMoneyNewPrepareUI.L1);
        intent.putExtra("key_exchange_url", luckyMoneyNewPrepareUI.M1);
        luckyMoneyNewPrepareUI.startActivityForResult(intent, f137554x2);
    }

    public static final void N6(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        luckyMoneyNewPrepareUI.getClass();
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        luckyMoneyNewPrepareUI.F1 = redEnvSendWithEmoticonClickStruct;
        redEnvSendWithEmoticonClickStruct.f57017d = 3L;
        redEnvSendWithEmoticonClickStruct.k();
        luckyMoneyNewPrepareUI.hideTenpayKB();
        luckyMoneyNewPrepareUI.hideVKB();
        AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((g23.c0) d05.z.f207384a.a(context).a(g23.c0.class)).C3();
        b bVar = luckyMoneyNewPrepareUI.B1;
        if (bVar != null) {
            bVar.show();
        }
        int i16 = ChatFooterPanel.f179466e;
        int i17 = luckyMoneyNewPrepareUI.H1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 1) {
            ChatFooterPanel chatFooterPanel = luckyMoneyNewPrepareUI.A1;
            if (chatFooterPanel != null) {
                chatFooterPanel.setHBScene(5);
            }
        } else {
            ChatFooterPanel chatFooterPanel2 = luckyMoneyNewPrepareUI.A1;
            if (chatFooterPanel2 != null) {
                chatFooterPanel2.setHBScene(2);
            }
        }
        LuckyMoneyTextInputView luckyMoneyTextInputView = luckyMoneyNewPrepareUI.f137573m;
        h23.j.c(luckyMoneyTextInputView != null ? luckyMoneyTextInputView.getInput() : null, luckyMoneyNewPrepareUI.C1, luckyMoneyNewPrepareUI.A1, 0, new ic(luckyMoneyNewPrepareUI));
    }

    /* JADX WARN: Removed duplicated region for block: B:348:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0078 A[PHI: r10
  0x0078: PHI (r10v6 double) = (r10v3 double), (r10v4 double), (r10v10 double) binds: [B:378:0x007a, B:375:0x0071, B:346:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x04cd  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.nj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E4(boolean r21, int r22) {
        /*
            Method dump skipped, instructions count: 1252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.E4(boolean, int):void");
    }

    public final boolean O6() {
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137580p0;
        if (x0Var != null) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(x0Var != null ? x0Var.f136968s : null)) {
                return true;
            }
        }
        return false;
    }

    public final void P6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[dismissDialogAfterCgi] ", null);
        Dialog dialog = this.f137590t;
        if (dialog != null) {
            if (dialog != null && dialog.isShowing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[dismissDialogAfterCgi] dismiss coperationTipDialog", null);
                Dialog dialog2 = this.f137590t;
                if (dialog2 != null) {
                    dialog2.dismiss();
                }
            }
        }
        Dialog dialog3 = this.f137592u;
        if (dialog3 != null) {
            if (dialog3 != null && dialog3.isShowing()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[dismissDialogAfterCgi] dismiss coperationTipDialogNoTransparent", null);
                Dialog dialog4 = this.f137592u;
                if (dialog4 != null) {
                    dialog4.dismiss();
                }
            }
        }
    }

    public final void Q6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "do business callback", null);
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.h5(this.f137593u1, str, this.f137595v1), false);
        } else {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.g5(this.f137593u1, str, this.f137595v1), false);
        }
    }

    public final void R6() {
        Dialog dialog = this.f137588s;
        if (dialog != null) {
            if (dialog != null) {
                dialog.show();
            }
        } else {
            Dialog dialogH = com.tencent.mm.wallet_core.ui.b2.h(getContext(), true, new da(this));
            this.f137588s = dialogH;
            dialogH.setCancelable(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S6(boolean r9) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.S6(boolean):void");
    }

    public final void T6(int i16, Intent intent) {
        com.tencent.mm.plugin.luckymoney.model.q5 q5Var;
        String stringExtra = getIntent().getStringExtra("key_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String str = stringExtra;
        String strS = nt0.w1.s();
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "onActivityResult() resultCode == RESULT_OK", null);
            this.f137585q2 = 1;
            String str2 = this.f137593u1;
            String str3 = this.f137600x1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str2, str3, 1, strS, str);
        } else {
            if (intent != null) {
                this.f137585q2 = intent.getIntExtra("key_pay_reslut_type", 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "doNetSceneLuckyMoneyReport() data == null", null);
                this.f137585q2 = 3;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "onActivityResult() resultCode != RESULT_OK  payType:%s", Integer.valueOf(this.f137585q2));
            String str4 = this.f137593u1;
            String str5 = this.f137600x1;
            int i17 = this.f137585q2;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str4, str5, i17, strS, str);
        }
        rg0.j1.n().f345592b.g(q5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U6(int r26) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.U6(int):void");
    }

    public final void V6(int i16, String str, int i17, long j16, long j17, String str2) {
        String str3;
        int type;
        String str4;
        com.tencent.mm.plugin.luckymoney.model.v5 v5Var;
        IEmojiInfo iEmojiInfo = this.E1;
        if (iEmojiInfo != null) {
            String md52 = iEmojiInfo != null ? iEmojiInfo.getMd5() : null;
            IEmojiInfo iEmojiInfo2 = this.E1;
            str3 = md52;
            type = iEmojiInfo2 != null ? iEmojiInfo2.getType() : 0;
        } else {
            str3 = "";
            type = 0;
        }
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137599x0;
        String str5 = mVar != null ? mVar != null ? mVar.f136782b : null : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "currency is RMB. userConfirmJump:%s\uff0clastPayResult:%s\uff0clastSendId:%s\uff0cmUniqueId:%s", Integer.valueOf(i16), Integer.valueOf(this.f137585q2), this.f137593u1, this.f137600x1);
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[doRMBPrePareBtnClick] type: union", null);
            if (!this.Y || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                str4 = "MicroMsg.LuckyMoneyNewPrepareUI";
                v5Var = new com.tencent.mm.plugin.luckymoney.model.v5(i17, j16, j17, this.U, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), null, null, nt0.w1.s(), nt0.w1.m(), this.V, str5, this.f137600x1, i16, this.f137585q2, this.f137593u1, str3, type);
            } else {
                str4 = "MicroMsg.LuckyMoneyNewPrepareUI";
                v5Var = new com.tencent.mm.plugin.luckymoney.model.v5(i17, j16, j17, this.U, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), str, com.tencent.mm.plugin.luckymoney.model.z4.m(str), nt0.w1.s(), nt0.w1.m(), this.V, str5, this.f137600x1, i16, this.f137585q2, this.f137593u1, str3, type);
            }
            doSceneProgress(v5Var, false);
        } else {
            str4 = "MicroMsg.LuckyMoneyNewPrepareUI";
            if (this.Z == 3) {
                com.tencent.mm.sdk.platformtools.m2.j(str4, "[doRMBPrePareBtnClick] type: live", null);
                String stringExtra2 = getIntent().getStringExtra("key_live_id");
                String str6 = stringExtra2 == null ? "" : stringExtra2;
                String stringExtra3 = getIntent().getStringExtra("key_live_attach");
                doSceneProgress(new a23.c(i17, j16, j17, this.U, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), str, com.tencent.mm.plugin.luckymoney.model.z4.m(str), nt0.w1.s(), nt0.w1.m(), this.V, str5, this.f137600x1, i16, this.f137585q2, this.f137593u1, str3, type, this.f137605z1, str6, stringExtra3 == null ? "" : stringExtra3, getIntent().getIntExtra("key_live_anchor_type", 0)), false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str4, "[doRMBPrePareBtnClick] type: normal", null);
                doSceneProgress((!this.Y || com.tencent.mm.sdk.platformtools.x8.K0(str)) ? new com.tencent.mm.plugin.luckymoney.model.u5(i17, j16, j17, this.U, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), null, null, nt0.w1.s(), nt0.w1.m(), this.V, str5, this.f137600x1, i16, this.f137585q2, this.f137593u1, str3, type, this.f137605z1) : new com.tencent.mm.plugin.luckymoney.model.u5(i17, j16, j17, this.U, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), str, com.tencent.mm.plugin.luckymoney.model.z4.m(str), nt0.w1.s(), nt0.w1.m(), this.V, str5, this.f137600x1, i16, this.f137585q2, this.f137593u1, str3, type, this.f137605z1), false);
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
            com.tencent.mm.sdk.platformtools.m2.j(str4, "[doRMBPrePareBtnClick] do not has showSourceMac", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str4, "[doRMBPrePareBtnClick] has showSourceMac", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 11);
        }
        R6();
    }

    public final ja5 W6() {
        if (this.Z1 == null) {
            this.Z1 = com.tencent.mm.plugin.luckymoney.model.z4.n();
        }
        return this.Z1;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X6() {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.X6():void");
    }

    public final boolean Y6() {
        return this.Y && getIntent().getIntExtra("key_chatroom_num", 0) > 0;
    }

    public final boolean Z6() {
        em3 em3Var;
        em3 em3Var2;
        em3 em3Var3;
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137599x0;
        if (mVar == null) {
            return false;
        }
        String str = null;
        if ((mVar != null ? mVar.f136781a : null) == null) {
            return false;
        }
        if (((mVar == null || (em3Var3 = mVar.f136781a) == null) ? null : em3Var3.f398299g) == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("[isUsingNewSkin] hasCorpName: ");
        com.tencent.mm.plugin.luckymoney.model.m mVar2 = this.f137599x0;
        sb6.append((mVar2 == null || (em3Var2 = mVar2.f136781a) == null) ? null : em3Var2.f398296d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", sb6.toString(), null);
        com.tencent.mm.plugin.luckymoney.model.m mVar3 = this.f137599x0;
        if (mVar3 != null && (em3Var = mVar3.f136781a) != null) {
            str = em3Var.f398296d;
        }
        return !com.tencent.mm.sdk.platformtools.x8.K0(str);
    }

    public final int a7() {
        if (this.Y) {
            return getIntent().getIntExtra("key_chatroom_num", 0) > 0 ? 2 : 1;
        }
        return 3;
    }

    public final void b7(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[openLocalEnvelopeLayout] mHasSource: %s", Integer.valueOf(this.K1));
        Dialog dialogF = com.tencent.mm.plugin.luckymoney.model.z4.F(getContext(), false);
        com.tencent.mm.plugin.luckymoney.model.j0 j0VarG = com.tencent.mm.plugin.luckymoney.model.j0.g();
        j0VarG.f200528c = new com.tencent.mm.plugin.luckymoney.model.h("", 1);
        j0VarG.c(new xb(dialogF, this, z16), true);
    }

    public final void c7(int i16, double d16, boolean z16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "has showing error tips, ignore repeat report", null);
            return;
        }
        int i17 = ((int) d16) * 100;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "report scene = " + i16 + " amount =" + i17, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22775, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public final String d7() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (((xc) zVar.a(context).a(xc.class)).L3()) {
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            return ((xc) zVar.a(context2).a(xc.class)).G3();
        }
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        return ((xc) zVar.a(context3).a(xc.class)).M3() ? com.tencent.mm.plugin.luckymoney.model.z4.g(W6()) : "";
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getKeyCode() == 4) {
            View view = this.f137594v;
            if (view != null && view.getVisibility() == 0) {
                View view2 = this.f137594v;
                if (view2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                L6();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final int e7() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        boolean zL3 = ((xc) d05.z.f207384a.a(context).a(xc.class)).L3();
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        boolean zM3 = ((xc) d05.z.f207384a.a(context2).a(xc.class)).M3();
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        boolean zN3 = ((xc) d05.z.f207384a.a(context3).a(xc.class)).N3();
        if (zL3) {
            return 5;
        }
        if (!zM3) {
            return zN3 ? 2 : 1;
        }
        ja5 ja5VarW6 = W6();
        if (ja5VarW6 != null && ja5VarW6.f402207g) {
            return ja5VarW6.f402204d == 1 ? 3 : 4;
        }
        return 1;
    }

    public final String f7() {
        ja5 ja5VarW6;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return (!((xc) d05.z.f207384a.a(context).a(xc.class)).M3() || (ja5VarW6 = W6()) == null || com.tencent.mm.sdk.platformtools.x8.K0(ja5VarW6.f402205e)) ? "" : ja5VarW6.f402205e;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f137591t1 != null) {
            Intent intent = new Intent();
            intent.putExtra("key_realname_guide_helper", this.f137591t1);
            oq4.l.j(this, "wallet_core", ".id_verify.RealnameDialogActivity", intent, null);
        }
        super.finish();
    }

    @Override // v95.v
    public void g4(float f16) {
        EditText editText;
        EditText editText2;
        if (f16 > 0.0f && this.V1 <= 0.0f) {
            this.V1 = f16;
        }
        if (f16 > 0.0f || this.V1 <= 0.0f) {
            return;
        }
        this.V1 = f16;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = 6;
        objArr[1] = Integer.valueOf(this.X1);
        objArr[2] = Float.valueOf(this.W1);
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = this.f137567i;
        Editable text = null;
        objArr[3] = (luckyMoneyMoneyInputView == null || (editText2 = luckyMoneyMoneyInputView.getEditText()) == null) ? null : editText2.getText();
        LuckyMoneyNumInputView luckyMoneyNumInputView = this.f137565h;
        if (luckyMoneyNumInputView != null && (editText = luckyMoneyNumInputView.getEditText()) != null) {
            text = editText.getText();
        }
        objArr[4] = text;
        g0Var.c(25925, objArr);
    }

    public final String g7() {
        com.tencent.mm.plugin.luckymoney.model.m mVar;
        em3 em3Var;
        if (!Z6() || (mVar = this.f137599x0) == null) {
            return "";
        }
        if ((mVar != null ? mVar.f136781a : null) == null) {
            return "";
        }
        if (mVar == null || (em3Var = mVar.f136781a) == null) {
            return null;
        }
        return em3Var.f398298f;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.e9r;
    }

    public final void h7(boolean z16) {
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            this.f137580p0 = j13.m.ma().ga().a();
            if (z16) {
                this.f137599x0 = j13.m.ma().ga().c();
            }
        } else if (this.Z == 3) {
            this.f137580p0 = j13.m.ma().fa().a();
            if (z16) {
                this.f137599x0 = j13.m.ma().fa().c();
            }
        } else {
            ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                com.tencent.mm.plugin.luckymoney.model.x3 x3VarDa = j13.m.ma().da();
                if (x3VarDa.f136982a == null) {
                    x3VarDa.a();
                }
                this.f137580p0 = x3VarDa.f136982a;
            } else {
                this.f137580p0 = j13.m.ma().aa().a();
                if (z16) {
                    this.f137599x0 = j13.m.ma().aa().c();
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[resetConfig] Config: %s", this.f137580p0);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void hideTenpayKB() {
        /*
            r11 = this;
            android.view.View r0 = r11.f137583q
            if (r0 == 0) goto L5d
            r1 = 0
            if (r0 == 0) goto Lf
            boolean r0 = r0.isShown()
            r2 = 1
            if (r0 != r2) goto Lf
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 == 0) goto L5d
            android.view.View r0 = r11.f137583q
            if (r0 != 0) goto L17
            goto L5d
        L17:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            r3 = 8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r4 = r2.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI"
            java.lang.String r6 = "hideTenpayKB"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r3 = r0
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r1 = r2.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r0.setVisibility(r1)
            java.lang.String r4 = "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI"
            java.lang.String r5 = "hideTenpayKB"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r3 = r0
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.hideTenpayKB():void");
    }

    public final void i7(double d16, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            TextView textView = this.f137575n;
            if (textView == null) {
                return;
            }
            textView.setText(com.tencent.mm.wallet_core.ui.r1.m(d16));
            return;
        }
        TextView textView2 = this.f137575n;
        if (textView2 == null) {
            return;
        }
        textView2.setText(str + com.tencent.mm.wallet_core.ui.r1.o(d16));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        LuckyMoneyNumInputView luckyMoneyNumInputView;
        EditText editText;
        EditText editText2;
        int i16;
        Button button;
        LuckyMoneyTextInputView luckyMoneyTextInputView;
        View viewFindViewById;
        b bVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "initView", null);
        setBackBtn(new va(this));
        View viewFindViewById2 = findViewById(R.id.j5g);
        if (!(viewFindViewById2 instanceof View)) {
            viewFindViewById2 = null;
        }
        this.f137594v = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.j5k);
        if (!(viewFindViewById3 instanceof View)) {
            viewFindViewById3 = null;
        }
        this.f137596w = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.j5j);
        this.f137579p = viewFindViewById4 instanceof Button ? (Button) viewFindViewById4 : null;
        View viewFindViewById5 = findViewById(R.id.j7e);
        LuckyMoneyTextInputView luckyMoneyTextInputView2 = viewFindViewById5 instanceof LuckyMoneyTextInputView ? (LuckyMoneyTextInputView) viewFindViewById5 : null;
        this.f137573m = luckyMoneyTextInputView2;
        if (luckyMoneyTextInputView2 != null) {
            luckyMoneyTextInputView2.setHintText(getString(R.string.gjq));
        }
        LuckyMoneyTextInputView luckyMoneyTextInputView3 = this.f137573m;
        if (luckyMoneyTextInputView3 != null) {
            com.tencent.mm.wallet_core.ui.y yVar = new com.tencent.mm.wallet_core.ui.y(75);
            InputFilter[] filters = luckyMoneyTextInputView3.f138017d.getFilters();
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = yVar;
            luckyMoneyTextInputView3.f138017d.setFilters(inputFilterArr);
        }
        View viewFindViewById6 = findViewById(R.id.j58);
        this.f137577o = viewFindViewById6 instanceof Button ? (Button) viewFindViewById6 : null;
        View viewFindViewById7 = findViewById(R.id.tenpay_num_keyboard);
        if (viewFindViewById7 instanceof MyKeyboardWindow) {
        }
        View viewFindViewById8 = findViewById(R.id.o1v);
        if (!(viewFindViewById8 instanceof View)) {
            viewFindViewById8 = null;
        }
        this.f137583q = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.j56);
        this.f137586r = viewFindViewById9 instanceof TextView ? (TextView) viewFindViewById9 : null;
        View viewFindViewById10 = findViewById(R.id.j4z);
        this.f137565h = viewFindViewById10 instanceof LuckyMoneyNumInputView ? (LuckyMoneyNumInputView) viewFindViewById10 : null;
        View viewFindViewById11 = findViewById(R.id.iy1);
        this.f137567i = viewFindViewById11 instanceof LuckyMoneyMoneyInputView ? (LuckyMoneyMoneyInputView) viewFindViewById11 : null;
        View viewFindViewById12 = findViewById(R.id.j5l);
        TextView textView = viewFindViewById12 instanceof TextView ? (TextView) viewFindViewById12 : null;
        this.f137575n = textView;
        if (textView != null) {
            textView.setTextSize(0, is4.a.a(getContext(), 48.0f));
        }
        View viewFindViewById13 = findViewById(R.id.j5e);
        this.f137598x = viewFindViewById13 instanceof ViewGroup ? (ViewGroup) viewFindViewById13 : null;
        View viewFindViewById14 = findViewById(R.id.j6v);
        this.f137601y = viewFindViewById14 instanceof MMScrollView ? (MMScrollView) viewFindViewById14 : null;
        View viewFindViewById15 = findViewById(R.id.j5c);
        this.f137604z = viewFindViewById15 instanceof TextView ? (TextView) viewFindViewById15 : null;
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.j13);
        this.A = relativeLayout;
        t55.b bVar2 = t55.b.f361673a;
        t55.b.a(bVar2, relativeLayout, is4.a.b(getContext(), 8), false, false, 12, null);
        this.B = (ImageView) findViewById(R.id.j11);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.j16);
        this.D = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.C = findViewById(R.id.j17);
        this.H = (TextView) findViewById(R.id.j15);
        this.I = (ViewGroup) findViewById(R.id.j2j);
        TextView textView2 = (TextView) findViewById(R.id.j2k);
        this.f137557J = textView2;
        if (textView2 != null) {
            textView2.setTextSize(0, is4.a.a(getContext(), 14.0f) * is4.a.m(getContext()));
        }
        this.K = (ViewGroup) findViewById(R.id.j1g);
        this.L = (TextView) findViewById(R.id.j5d);
        this.M = (ImageView) findViewById(R.id.j1f);
        this.N = (TextView) findViewById(R.id.j1i);
        this.P = (ViewGroup) findViewById(R.id.iyu);
        this.Q = (WeImageView) findViewById(R.id.iyt);
        this.R = (TextView) findViewById(R.id.iyv);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.S = wcPayBannerView;
        if (wcPayBannerView != null) {
            wcPayBannerView.a();
        }
        this.B1 = new b(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.buc, (ViewGroup) null);
        this.D1 = viewInflate;
        if (viewInflate != null && (bVar = this.B1) != null) {
            bVar.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        View view = this.D1;
        if (view != null && (viewFindViewById = view.findViewById(R.id.j0q)) != null) {
            viewFindViewById.setOnClickListener(new wa(this));
        }
        b bVar3 = this.B1;
        if (bVar3 != null) {
            bVar3.f138091f = new xa(this);
        }
        Window window = bVar3 != null ? bVar3.getWindow() : null;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
        View view2 = this.D1;
        View viewFindViewById16 = view2 != null ? view2.findViewById(R.id.j0s) : null;
        this.C1 = viewFindViewById16 instanceof ViewGroup ? (ViewGroup) viewFindViewById16 : null;
        this.A1 = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        String stringExtra = getIntent().getStringExtra("key_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f137603y1 = stringExtra;
        ChatFooterPanel chatFooterPanel = this.A1;
        if (chatFooterPanel != null) {
            chatFooterPanel.setTalkerName(stringExtra);
        }
        ChatFooterPanel chatFooterPanel2 = this.A1;
        if (chatFooterPanel2 != null) {
            int i17 = ChatFooterPanel.f179466e;
            chatFooterPanel2.setSearchSource(7);
        }
        h23.j.b(this.A1);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        xc xcVar = (xc) zVar.a(context).a(xc.class);
        AppCompatActivity activity = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        TextView textView3 = luckyMoneyNewPrepareUI != null ? (TextView) luckyMoneyNewPrepareUI.findViewById(R.id.tg1) : null;
        xcVar.f139026n = textView3;
        com.tencent.mm.ui.oj.p0(textView3 != null ? textView3.getPaint() : null);
        AppCompatActivity activity2 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI2 = activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null;
        xcVar.f139019d = luckyMoneyNewPrepareUI2 != null ? (LinearLayout) luckyMoneyNewPrepareUI2.findViewById(R.id.qwf) : null;
        AppCompatActivity activity3 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI3 = activity3 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity3 : null;
        xcVar.f139020e = luckyMoneyNewPrepareUI3 != null ? (CdnImageView) luckyMoneyNewPrepareUI3.findViewById(R.id.qwh) : null;
        AppCompatActivity activity4 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI4 = activity4 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity4 : null;
        xcVar.f139021f = luckyMoneyNewPrepareUI4 != null ? (TextView) luckyMoneyNewPrepareUI4.findViewById(R.id.qwi) : null;
        AppCompatActivity activity5 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI5 = activity5 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity5 : null;
        xcVar.f139022g = luckyMoneyNewPrepareUI5 != null ? (TextView) luckyMoneyNewPrepareUI5.findViewById(R.id.qwg) : null;
        AppCompatActivity activity6 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI6 = activity6 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity6 : null;
        if (luckyMoneyNewPrepareUI6 != null) {
        }
        AppCompatActivity activity7 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI7 = activity7 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity7 : null;
        xcVar.f139023h = luckyMoneyNewPrepareUI7 != null ? (LinearLayout) luckyMoneyNewPrepareUI7.findViewById(R.id.tm9) : null;
        AppCompatActivity activity8 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI8 = activity8 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity8 : null;
        xcVar.f139024i = luckyMoneyNewPrepareUI8 != null ? (TextView) luckyMoneyNewPrepareUI8.findViewById(R.id.tma) : null;
        AppCompatActivity activity9 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI9 = activity9 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity9 : null;
        xcVar.f139025m = luckyMoneyNewPrepareUI9 != null ? (TextView) luckyMoneyNewPrepareUI9.findViewById(R.id.tm_) : null;
        AppCompatActivity activity10 = xcVar.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI10 = activity10 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity10 : null;
        if (luckyMoneyNewPrepareUI10 != null) {
        }
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        ((vc) zVar.a(context2).a(vc.class)).getClass();
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        cd cdVar = (cd) zVar.a(context3).a(cd.class);
        RelativeLayout relativeLayout2 = (RelativeLayout) cdVar.findViewById(R.id.tfm);
        float fB = is4.a.b(cdVar.getContext(), 2);
        if (relativeLayout2 != null) {
            relativeLayout2.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (relativeLayout2 != null) {
            relativeLayout2.setClipToOutline(true);
        }
        cdVar.f138141d = com.tencent.mm.ui.nk.b(cdVar.getContext()).x - is4.a.b(cdVar.getContext(), 32);
        AppCompatActivity context4 = getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        g23.c0 c0Var = (g23.c0) zVar.a(context4).a(g23.c0.class);
        c0Var.f235165d = com.tencent.mm.ui.nk.b(c0Var.getContext());
        is4.a.b(c0Var.getContext(), 32);
        AppCompatActivity activity11 = c0Var.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI11 = activity11 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity11 : null;
        c0Var.f235179u = luckyMoneyNewPrepareUI11 != null ? luckyMoneyNewPrepareUI11.N1 : null;
        t55.b.a(bVar2, (RelativeLayout) c0Var.findViewById(R.id.tfk), is4.a.b(c0Var.getContext(), 8), false, false, 8, null);
        t55.b.a(bVar2, c0Var.I3(), is4.a.b(c0Var.getContext(), 8), false, false, 8, null);
        LinearLayout linearLayoutJ3 = c0Var.J3();
        if (linearLayoutJ3 != null) {
            linearLayoutJ3.setOnClickListener(new g23.n(c0Var));
        }
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(c0Var.getActivity());
        c0Var.f235174p = z3Var;
        z3Var.f197543b = c0Var;
        TextView textView4 = (TextView) c0Var.findViewById(R.id.tfe);
        if (textView4 != null) {
            textView4.setTextSize(0, is4.a.a(c0Var.getContext(), 14.0f) * is4.a.m(c0Var.getContext()));
        }
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(c0Var.getContext(), 0, 1);
        flexboxLayoutManager.E(0);
        if (flexboxLayoutManager.f25830f != 2) {
            flexboxLayoutManager.f25830f = 2;
            flexboxLayoutManager.requestLayout();
        }
        flexboxLayoutManager.F(0);
        flexboxLayoutManager.D(2);
        WxRecyclerView wxRecyclerViewG3 = c0Var.G3();
        if (wxRecyclerViewG3 != null) {
            wxRecyclerViewG3.setLayoutManager(flexboxLayoutManager);
        }
        WxRecyclerView wxRecyclerViewG32 = c0Var.G3();
        if (wxRecyclerViewG32 != null) {
            wxRecyclerViewG32.N(new g23.o(c0Var));
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.luckymoney.ui.recommend.LuckyMoneyNewPrepareUIRecommendUIC$initRightContainer$2
            @Override // c75.s
            public r getItemConvert(int type) {
                return new f0();
            }
        }, c0Var.f235166e, false);
        wxRecyclerAdapter.f20416o = new g23.q(c0Var);
        c0Var.f235167f = wxRecyclerAdapter;
        WxRecyclerView wxRecyclerViewG33 = c0Var.G3();
        if (wxRecyclerViewG33 != null) {
            WxRecyclerAdapter wxRecyclerAdapter2 = c0Var.f235167f;
            if (wxRecyclerAdapter2 == null) {
                kotlin.jvm.internal.o.o("mSkinAdapter");
                throw null;
            }
            wxRecyclerViewG33.setAdapter(wxRecyclerAdapter2);
        }
        c0Var.L3(false);
        AppCompatActivity activity12 = c0Var.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI12 = activity12 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity12 : null;
        View viewFindViewById17 = (luckyMoneyNewPrepareUI12 == null || (luckyMoneyTextInputView = luckyMoneyNewPrepareUI12.f137573m) == null) ? null : luckyMoneyTextInputView.findViewById(R.id.j6x);
        MMEditText mMEditText = viewFindViewById17 instanceof MMEditText ? (MMEditText) viewFindViewById17 : null;
        c0Var.f235168g = mMEditText;
        if (mMEditText != null) {
            mMEditText.addTextChangedListener(new g23.s(c0Var));
        }
        if (this.U == 1) {
            setMMTitle(R.string.gl_);
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = this.f137567i;
            if (luckyMoneyMoneyInputView != null) {
                luckyMoneyMoneyInputView.setTitle(getString(R.string.go8));
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView2 = this.f137567i;
            if (luckyMoneyMoneyInputView2 != null) {
                luckyMoneyMoneyInputView2.setShowGroupIcon(true);
            }
        } else {
            setMMTitle(R.string.gm9);
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView3 = this.f137567i;
            if (luckyMoneyMoneyInputView3 != null) {
                luckyMoneyMoneyInputView3.setTitle(getString(R.string.go9));
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView4 = this.f137567i;
            if (luckyMoneyMoneyInputView4 != null) {
                luckyMoneyMoneyInputView4.setShowGroupIcon(false);
            }
        }
        String stringExtra2 = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra2)) {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView5 = this.f137567i;
            if (luckyMoneyMoneyInputView5 != null) {
                luckyMoneyMoneyInputView5.setRtxLuckyMoney(1);
            }
        } else if (this.Z == 3) {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView6 = this.f137567i;
            if (luckyMoneyMoneyInputView6 != null) {
                luckyMoneyMoneyInputView6.setRtxLuckyMoney(2);
            }
        } else {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView7 = this.f137567i;
            if (luckyMoneyMoneyInputView7 != null) {
                luckyMoneyMoneyInputView7.setRtxLuckyMoney(0);
            }
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, is4.a.h(this, R.dimen.a4y));
        if (this.U == 1) {
            layoutParams.topMargin = is4.a.b(getContext(), 13);
            layoutParams2.topMargin = is4.a.b(getContext(), 13);
        } else {
            layoutParams.topMargin = is4.a.b(getContext(), 16);
            layoutParams2.topMargin = is4.a.b(getContext(), 16);
        }
        LuckyMoneyTextInputView luckyMoneyTextInputView4 = this.f137573m;
        if (luckyMoneyTextInputView4 != null) {
            luckyMoneyTextInputView4.setLayoutParams(layoutParams);
        }
        RelativeLayout relativeLayout3 = this.A;
        if (relativeLayout3 != null) {
            relativeLayout3.setLayoutParams(layoutParams2);
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView8 = this.f137567i;
        if (luckyMoneyMoneyInputView8 != null) {
            luckyMoneyMoneyInputView8.setOnInputValidChangerListener(this);
        }
        m7();
        LuckyMoneyNumInputView luckyMoneyNumInputView2 = this.f137565h;
        if (luckyMoneyNumInputView2 != null) {
            luckyMoneyNumInputView2.setOnInputValidChangerListener(this);
        }
        LuckyMoneyNumInputView luckyMoneyNumInputView3 = this.f137565h;
        if (luckyMoneyNumInputView3 != null) {
            luckyMoneyNumInputView3.setHint(getString(R.string.gmc));
        }
        if (nt0.b2.Q(getIntent().getStringExtra("key_username"))) {
            LuckyMoneyNumInputView luckyMoneyNumInputView4 = this.f137565h;
            if (luckyMoneyNumInputView4 != null) {
                luckyMoneyNumInputView4.setRtxLuckyMoney(1);
            }
        } else if (this.Z == 3) {
            LuckyMoneyNumInputView luckyMoneyNumInputView5 = this.f137565h;
            if (luckyMoneyNumInputView5 != null) {
                luckyMoneyNumInputView5.setRtxLuckyMoney(2);
            }
        } else {
            LuckyMoneyNumInputView luckyMoneyNumInputView6 = this.f137565h;
            if (luckyMoneyNumInputView6 != null) {
                luckyMoneyNumInputView6.setRtxLuckyMoney(0);
            }
        }
        LuckyMoneyTextInputView luckyMoneyTextInputView5 = this.f137573m;
        if (luckyMoneyTextInputView5 != null) {
            luckyMoneyTextInputView5.setOnInputValidChangerListener(this);
        }
        LuckyMoneyTextInputView luckyMoneyTextInputView6 = this.f137573m;
        View viewFindViewById18 = luckyMoneyTextInputView6 != null ? luckyMoneyTextInputView6.findViewById(R.id.j6x) : null;
        MMEditText mMEditText2 = viewFindViewById18 instanceof MMEditText ? (MMEditText) viewFindViewById18 : null;
        if (mMEditText2 != null) {
            mMEditText2.setOnFocusChangeListener(new ya());
        }
        if (!this.Y) {
            LuckyMoneyNumInputView luckyMoneyNumInputView7 = this.f137565h;
            if (luckyMoneyNumInputView7 != null) {
                luckyMoneyNumInputView7.setNum("");
            }
        } else if (getIntent().getIntExtra("key_chatroom_num", 0) > 1) {
            LuckyMoneyNumInputView luckyMoneyNumInputView8 = this.f137565h;
            if (luckyMoneyNumInputView8 != null) {
                luckyMoneyNumInputView8.setNum("");
            }
        } else {
            LuckyMoneyNumInputView luckyMoneyNumInputView9 = this.f137565h;
            if (luckyMoneyNumInputView9 != null) {
                luckyMoneyNumInputView9.setNum(D2 + "");
            }
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.Z)) {
            LuckyMoneyNumInputView luckyMoneyNumInputView10 = this.f137565h;
            if (luckyMoneyNumInputView10 != null) {
                com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137580p0;
                luckyMoneyNumInputView10.setMaxNum(x0Var != null ? x0Var.f136973x : 0);
            }
        } else {
            LuckyMoneyNumInputView luckyMoneyNumInputView11 = this.f137565h;
            if (luckyMoneyNumInputView11 != null) {
                com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = this.f137580p0;
                luckyMoneyNumInputView11.setMaxNum(x0Var2 != null ? x0Var2.f136956d : 0);
            }
        }
        if (this.U == 1) {
            LuckyMoneyNumInputView luckyMoneyNumInputView12 = this.f137565h;
            if (luckyMoneyNumInputView12 != null) {
                luckyMoneyNumInputView12.setMinNum(F2);
            }
        } else {
            LuckyMoneyNumInputView luckyMoneyNumInputView13 = this.f137565h;
            if (luckyMoneyNumInputView13 != null) {
                luckyMoneyNumInputView13.setMinNum(G2);
            }
        }
        LuckyMoneyNumInputView luckyMoneyNumInputView14 = this.f137565h;
        if (luckyMoneyNumInputView14 != null) {
            luckyMoneyNumInputView14.getInput();
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView9 = this.f137567i;
        if (luckyMoneyMoneyInputView9 != null) {
            luckyMoneyMoneyInputView9.setMaxLen(12);
        }
        if (O6() && (button = this.f137577o) != null) {
            Object[] objArr = new Object[1];
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var3 = this.f137580p0;
            objArr[0] = x0Var3 != null ? x0Var3.f136968s : null;
            button.setText(getString(R.string.gn5, objArr));
        }
        if (this.Y || (i16 = this.Z) == 2 || i16 == 3) {
            if (O6()) {
                Object[] objArr2 = new Object[1];
                com.tencent.mm.plugin.luckymoney.model.x0 x0Var4 = this.f137580p0;
                objArr2[0] = x0Var4 != null ? x0Var4.f136968s : null;
                setMMTitle(getString(R.string.go5, objArr2));
            } else {
                setMMTitle(R.string.go4);
            }
            int intExtra = getIntent().getIntExtra("key_chatroom_num", 0);
            if (this.Y && intExtra == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[hbtype] single hb", null);
                LuckyMoneyNumInputView luckyMoneyNumInputView15 = this.f137565h;
                if (luckyMoneyNumInputView15 != null) {
                    luckyMoneyNumInputView15.setVisibility(8);
                }
                ViewGroup viewGroup = this.I;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ViewGroup viewGroup2 = this.K;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                this.T.d(this.f137567i);
            } else {
                if (getIntent().getIntExtra("key_chatroom_num", 0) > 0 || !this.Y) {
                    ViewGroup viewGroup3 = this.I;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                    o7(-1);
                    ViewGroup viewGroup4 = this.I;
                    if (viewGroup4 != null) {
                        viewGroup4.setOnClickListener(new sa(this));
                    }
                    ViewGroup viewGroup5 = this.K;
                    if (viewGroup5 != null) {
                        viewGroup5.setOnClickListener(new ta(this));
                    }
                } else {
                    ViewGroup viewGroup6 = this.I;
                    if (viewGroup6 != null) {
                        viewGroup6.setVisibility(8);
                    }
                    ViewGroup viewGroup7 = this.K;
                    if (viewGroup7 != null) {
                        viewGroup7.setVisibility(8);
                    }
                }
                if (this.Y && intExtra > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[hbtype] group hb\uff0cnum\uff1a%s", Integer.valueOf(intExtra));
                    String string = getString(R.string.gmb, Integer.valueOf(getIntent().getIntExtra("key_chatroom_num", E2)));
                    TextView textView5 = this.L;
                    if (textView5 != null) {
                        textView5.setText(string);
                    }
                } else if (this.Z == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "[hbtype] f2f hb", null);
                    LuckyMoneyTextInputView luckyMoneyTextInputView7 = this.f137573m;
                    if (luckyMoneyTextInputView7 != null) {
                        luckyMoneyTextInputView7.setVisibility(8);
                    }
                }
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView10 = this.f137567i;
                if (luckyMoneyMoneyInputView10 != null) {
                    luckyMoneyMoneyInputView10.setGroupIconIv(R.drawable.c_i);
                }
            }
        } else {
            int i18 = this.U;
            if (i18 == 1) {
                TextView textView6 = this.f137586r;
                if (textView6 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var5 = this.f137580p0;
                    textView6.setText(x0Var5 != null ? x0Var5.f136958f : null);
                }
                TextView textView7 = this.f137586r;
                if (textView7 != null) {
                    textView7.setVisibility(0);
                }
            } else if (i18 == 0) {
                TextView textView8 = this.f137586r;
                if (textView8 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var6 = this.f137580p0;
                    textView8.setText(x0Var6 != null ? x0Var6.f136959g : null);
                }
                TextView textView9 = this.f137586r;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
            }
        }
        Button button2 = this.f137577o;
        if (button2 != null) {
            button2.setOnClickListener(new za(this));
        }
        View viewFindViewById19 = findViewById(R.id.j5_);
        TextView textView10 = viewFindViewById19 instanceof TextView ? (TextView) viewFindViewById19 : null;
        z5 z5Var = this.T;
        if (textView10 != null) {
            z5Var.f139087d = textView10;
        } else {
            z5Var.getClass();
        }
        this.f137581p1 = new com.tencent.mm.sdk.platformtools.e4(new ab(this), false);
        MMScrollView mMScrollView = this.f137601y;
        if (mMScrollView != null) {
            mMScrollView.setOnTouchListener(new bb(this));
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView11 = this.f137567i;
        if (luckyMoneyMoneyInputView11 != null) {
            luckyMoneyMoneyInputView11.setType(this.U);
        }
        X6();
        AppCompatActivity context5 = getContext();
        kotlin.jvm.internal.o.f(context5, "getContext(...)");
        boolean zN3 = ((xc) zVar.a(context5).a(xc.class)).N3();
        AppCompatActivity context6 = getContext();
        kotlin.jvm.internal.o.f(context6, "getContext(...)");
        boolean zL3 = ((xc) zVar.a(context6).a(xc.class)).L3();
        if (zL3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(182, 219);
        }
        RelativeLayout relativeLayout4 = this.A;
        if (relativeLayout4 != null) {
            relativeLayout4.setOnClickListener(new pa(this, zL3, zN3));
        }
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137599x0;
        if (mVar != null) {
            n7(mVar.f136781a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "do not has envelopSourceMac", null);
            n7(null);
        }
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
        this.U1 = wcPayKeyboard;
        if (wcPayKeyboard != null) {
            wcPayKeyboard.setActionText(getString(R.string.gli));
        }
        WcPayKeyboard wcPayKeyboard2 = this.U1;
        if (wcPayKeyboard2 != null) {
            wcPayKeyboard2.setActionBtnColor(R.drawable.jw);
        }
        WcPayKeyboard wcPayKeyboard3 = this.U1;
        if (wcPayKeyboard3 != null) {
            wcPayKeyboard3.setHeightListener(this);
        }
        WcPayKeyboard wcPayKeyboard4 = this.U1;
        ViewGroup.LayoutParams layoutParams3 = wcPayKeyboard4 != null ? wcPayKeyboard4.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.addRule(12);
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView12 = this.f137567i;
        if (luckyMoneyMoneyInputView12 != null && (editText2 = luckyMoneyMoneyInputView12.getEditText()) != null) {
            editText2.setOnEditorActionListener(new cb(this));
        }
        LuckyMoneyNumInputView luckyMoneyNumInputView16 = this.f137565h;
        if (luckyMoneyNumInputView16 != null && (editText = luckyMoneyNumInputView16.getEditText()) != null) {
            editText.setOnEditorActionListener(new ua(this));
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView13 = this.f137567i;
        EditText editText3 = luckyMoneyMoneyInputView13 != null ? luckyMoneyMoneyInputView13.getEditText() : null;
        if (editText3 != null) {
            editText3.setTag("mAmountEt");
        }
        LuckyMoneyNumInputView luckyMoneyNumInputView17 = this.f137565h;
        EditText editText4 = luckyMoneyNumInputView17 != null ? luckyMoneyNumInputView17.getEditText() : null;
        if (editText4 != null) {
            editText4.setTag("mNumEt");
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView14 = this.f137567i;
        j7(luckyMoneyMoneyInputView14 != null ? luckyMoneyMoneyInputView14.getEditText() : null, this.U1, false, true, false);
        LuckyMoneyNumInputView luckyMoneyNumInputView18 = this.f137565h;
        j7(luckyMoneyNumInputView18 != null ? luckyMoneyNumInputView18.getEditText() : null, this.U1, false, true, true);
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView15 = this.f137567i;
        View viewFindViewById20 = luckyMoneyMoneyInputView15 != null ? luckyMoneyMoneyInputView15.findViewById(R.id.j1d) : null;
        EditText editText5 = viewFindViewById20 instanceof EditText ? (EditText) viewFindViewById20 : null;
        LuckyMoneyNumInputView luckyMoneyNumInputView19 = this.f137565h;
        View viewFindViewById21 = luckyMoneyNumInputView19 != null ? luckyMoneyNumInputView19.findViewById(R.id.j1d) : null;
        EditText editText6 = viewFindViewById21 instanceof EditText ? (EditText) viewFindViewById21 : null;
        com.tencent.mm.wallet_core.ui.r1.x0(editText5);
        Object systemService = getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText5, 0);
        }
        if (editText5 != null) {
            editText5.addTextChangedListener(new la(editText5));
        }
        if (editText6 != null) {
            editText6.addTextChangedListener(new ma(editText6));
        }
        com.tencent.mm.wallet_core.ui.r1.x0(editText6);
        Object systemService2 = getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager2 = systemService2 instanceof InputMethodManager ? (InputMethodManager) systemService2 : null;
        if (inputMethodManager2 != null) {
            inputMethodManager2.showSoftInput(editText6, 0);
        }
        int intExtra2 = getIntent().getIntExtra("key_chatroom_num", 0);
        if (intExtra2 <= 0 || (luckyMoneyNumInputView = this.f137565h) == null) {
            return;
        }
        luckyMoneyNumInputView.setGroupChatNumber(intExtra2);
    }

    public final void j7(EditText editText, WcPayKeyboard wcPayKeyboard, boolean z16, boolean z17, boolean z18) {
        if (wcPayKeyboard == null || editText == null) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = z17 ? editText.getOnFocusChangeListener() : null;
        com.tencent.mm.wallet_core.ui.r1.x0(editText);
        editText.setOnFocusChangeListener(new ec(this, onFocusChangeListener, wcPayKeyboard, z18, editText));
        if (eo.h.c(28) && z16) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_target28_pay_keyboard_focus, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "ifAutoReqFocusTarget28() swt:%s", Integer.valueOf(iSa));
            if (iSa == 1) {
                editText.post(new fc(editText));
            }
        }
        editText.setOnClickListener(new gc(wcPayKeyboard, z18));
    }

    public final void k7(IEmojiInfo iEmojiInfo) {
        LuckyMoneyTextInputView luckyMoneyTextInputView = this.f137573m;
        if (luckyMoneyTextInputView != null) {
            luckyMoneyTextInputView.g(iEmojiInfo);
        }
        int i16 = this.J1;
        if (i16 == 0 || i16 == 2) {
            ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
            if (ru1.m.j(iEmojiInfo)) {
                this.I1 = 2;
            } else {
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                if (ru1.m.o(iEmojiInfo)) {
                    this.I1 = 4;
                } else {
                    this.I1 = 3;
                }
            }
        } else if (i16 == 1) {
            this.I1 = 2;
        }
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        this.F1 = redEnvSendWithEmoticonClickStruct;
        redEnvSendWithEmoticonClickStruct.f57017d = 1L;
        redEnvSendWithEmoticonClickStruct.k();
    }

    public final void l7(String str) {
        ViewGroup viewGroup = this.f137598x;
        KeyEvent.Callback callbackFindViewById = viewGroup != null ? viewGroup.findViewById(R.id.j71) : null;
        TextView textView = callbackFindViewById instanceof TextView ? (TextView) callbackFindViewById : null;
        if (textView == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        textView.setText(str);
    }

    public final void m7() {
        double d16;
        double d17;
        double d18;
        String str;
        if (this.f137580p0 == null) {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = this.f137567i;
            if (luckyMoneyMoneyInputView != null) {
                luckyMoneyMoneyInputView.setHint(getString(R.string.glv));
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView2 = this.f137567i;
            if (luckyMoneyMoneyInputView2 != null) {
                luckyMoneyMoneyInputView2.setCurrencyUnitPrefix(getString(R.string.kyi));
                return;
            }
            return;
        }
        int i16 = 0;
        if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.Z)) {
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137580p0;
            d16 = x0Var != null ? x0Var.A : 0.0d;
            d17 = x0Var != null ? x0Var.f136974y : 0.0d;
            d18 = x0Var != null ? x0Var.f136975z : 0.0d;
            if (x0Var != null) {
                i16 = x0Var.f136973x;
            }
        } else {
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = this.f137580p0;
            d16 = x0Var2 != null ? x0Var2.f136957e : 0.0d;
            d17 = x0Var2 != null ? x0Var2.f136960h : 0.0d;
            d18 = x0Var2 != null ? x0Var2.f136962m : 0.0d;
            if (x0Var2 != null) {
                i16 = x0Var2.f136956d;
            }
        }
        LuckyMoneyNumInputView luckyMoneyNumInputView = this.f137565h;
        if (luckyMoneyNumInputView != null) {
            luckyMoneyNumInputView.setMaxNum(i16);
        }
        if (this.U == 1) {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView3 = this.f137567i;
            if (luckyMoneyMoneyInputView3 != null) {
                luckyMoneyMoneyInputView3.setMaxAmount(d16);
            }
        } else {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView4 = this.f137567i;
            if (luckyMoneyMoneyInputView4 != null) {
                luckyMoneyMoneyInputView4.setMaxAmount(d17);
            }
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView5 = this.f137567i;
        if (luckyMoneyMoneyInputView5 != null) {
            luckyMoneyMoneyInputView5.setMinAmount(d18);
        }
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var3 = this.f137580p0;
        if (x0Var3 == null || (str = x0Var3.f136965p) == null) {
            str = "";
        }
        if (str.length() <= 0) {
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView6 = this.f137567i;
            if (luckyMoneyMoneyInputView6 != null) {
                luckyMoneyMoneyInputView6.setHint(getString(R.string.glv));
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView7 = this.f137567i;
            if (luckyMoneyMoneyInputView7 != null) {
                luckyMoneyMoneyInputView7.setCurrencyUnitPrefix(getString(R.string.kyi));
                return;
            }
            return;
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView8 = this.f137567i;
        if (luckyMoneyMoneyInputView8 != null) {
            luckyMoneyMoneyInputView8.setHint(str + getString(R.string.glu));
        }
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView9 = this.f137567i;
        if (luckyMoneyMoneyInputView9 != null) {
            luckyMoneyMoneyInputView9.setCurrencyUnitPrefix(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:659:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:665:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:873:0x03dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n7(wq4.em3 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.n7(wq4.em3):void");
    }

    public final void o7(int i16) {
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView;
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView2;
        TextView textView;
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "update view by mode: %s, %s", Integer.valueOf(this.U), Integer.valueOf(i16));
        int i17 = this.U;
        if (i16 == i17) {
            return;
        }
        z5 z5Var = this.T;
        if (i17 == 0) {
            i13.k.f266234e = 1;
            TextView textView2 = this.f137557J;
            if (textView2 != null) {
                textView2.setText(R.string.gls);
            }
            ViewGroup viewGroup = this.K;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            LuckyMoneyNumInputView luckyMoneyNumInputView = this.f137565h;
            if (luckyMoneyNumInputView != null) {
                luckyMoneyNumInputView.setVisibility(0);
            }
            TextView textView3 = this.L;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.f137586r;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            z5Var.e();
            z5Var.d(this.f137565h);
            z5Var.d(this.f137567i);
            z5Var.d(this.f137573m);
            LuckyMoneyNumInputView luckyMoneyNumInputView2 = this.f137565h;
            int input = luckyMoneyNumInputView2 != null ? luckyMoneyNumInputView2.getInput() : 0;
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView4 = this.f137567i;
            double input2 = luckyMoneyMoneyInputView4 != null ? luckyMoneyMoneyInputView4.getInput() : 0.0d;
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView5 = this.f137567i;
            if (luckyMoneyMoneyInputView5 != null) {
                luckyMoneyMoneyInputView5.setType(this.U);
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView6 = this.f137567i;
            if (luckyMoneyMoneyInputView6 != null) {
                luckyMoneyMoneyInputView6.setShowGroupIcon(false);
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView7 = this.f137567i;
            if (luckyMoneyMoneyInputView7 != null) {
                luckyMoneyMoneyInputView7.setTitle(getString(R.string.go9));
            }
            if (input2 > 0.0d && input > 0 && (luckyMoneyMoneyInputView3 = this.f137567i) != null) {
                luckyMoneyMoneyInputView3.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input2 / input));
            }
            if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.Z)) {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView8 = this.f137567i;
                if (luckyMoneyMoneyInputView8 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137580p0;
                    luckyMoneyMoneyInputView8.setMaxAmount(x0Var != null ? x0Var.f136974y : 0.0d);
                }
            } else {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView9 = this.f137567i;
                if (luckyMoneyMoneyInputView9 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = this.f137580p0;
                    luckyMoneyMoneyInputView9.setMaxAmount(x0Var2 != null ? x0Var2.f136960h : 0.0d);
                }
            }
            l7(this.Y1);
        } else if (i17 == 1) {
            i13.k.f266234e = 2;
            TextView textView5 = this.f137557J;
            if (textView5 != null) {
                textView5.setText(R.string.glr);
            }
            ViewGroup viewGroup2 = this.K;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            LuckyMoneyNumInputView luckyMoneyNumInputView3 = this.f137565h;
            if (luckyMoneyNumInputView3 != null) {
                luckyMoneyNumInputView3.setVisibility(0);
            }
            TextView textView6 = this.L;
            if (textView6 != null) {
                textView6.setVisibility(0);
            }
            TextView textView7 = this.f137586r;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            z5Var.e();
            z5Var.d(this.f137565h);
            z5Var.d(this.f137567i);
            z5Var.d(this.f137573m);
            LuckyMoneyNumInputView luckyMoneyNumInputView4 = this.f137565h;
            int input3 = luckyMoneyNumInputView4 != null ? luckyMoneyNumInputView4.getInput() : 0;
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView10 = this.f137567i;
            double input4 = luckyMoneyMoneyInputView10 != null ? luckyMoneyMoneyInputView10.getInput() : 0.0d;
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView11 = this.f137567i;
            if (luckyMoneyMoneyInputView11 != null) {
                luckyMoneyMoneyInputView11.setType(this.U);
            }
            if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.Z)) {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView12 = this.f137567i;
                if (luckyMoneyMoneyInputView12 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var3 = this.f137580p0;
                    luckyMoneyMoneyInputView12.setMaxAmount(x0Var3 != null ? x0Var3.A : 0.0d);
                }
            } else {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView13 = this.f137567i;
                if (luckyMoneyMoneyInputView13 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var4 = this.f137580p0;
                    luckyMoneyMoneyInputView13.setMaxAmount(x0Var4 != null ? x0Var4.f136957e : 0.0d);
                }
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView14 = this.f137567i;
            if (luckyMoneyMoneyInputView14 != null) {
                luckyMoneyMoneyInputView14.setTitle(getString(R.string.go8));
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView15 = this.f137567i;
            if (luckyMoneyMoneyInputView15 != null) {
                luckyMoneyMoneyInputView15.setShowGroupIcon(true);
            }
            if (i16 == 3 && input4 > 0.0d) {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView16 = this.f137567i;
                if (luckyMoneyMoneyInputView16 != null) {
                    luckyMoneyMoneyInputView16.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input4));
                }
            } else if (input4 > 0.0d && input3 > 0 && (luckyMoneyMoneyInputView2 = this.f137567i) != null) {
                luckyMoneyMoneyInputView2.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input4 * input3));
            }
            l7(this.Y1);
        } else if (i17 == 3) {
            i13.k.f266234e = 3;
            TextView textView8 = this.f137557J;
            if (textView8 != null) {
                textView8.setText(R.string.glp);
            }
            ViewGroup viewGroup3 = this.K;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            LuckyMoneyNumInputView luckyMoneyNumInputView5 = this.f137565h;
            if (luckyMoneyNumInputView5 != null) {
                luckyMoneyNumInputView5.setVisibility(8);
            }
            TextView textView9 = this.L;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            TextView textView10 = this.f137586r;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            z5Var.e();
            ViewParent viewParent = this.K;
            z5Var.d(viewParent instanceof a6 ? (a6) viewParent : null);
            z5Var.d(this.f137567i);
            z5Var.d(this.f137573m);
            LuckyMoneyNumInputView luckyMoneyNumInputView6 = this.f137565h;
            int input5 = luckyMoneyNumInputView6 != null ? luckyMoneyNumInputView6.getInput() : 0;
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView17 = this.f137567i;
            double input6 = luckyMoneyMoneyInputView17 != null ? luckyMoneyMoneyInputView17.getInput() : 0.0d;
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView18 = this.f137567i;
            if (luckyMoneyMoneyInputView18 != null) {
                luckyMoneyMoneyInputView18.setType(this.U);
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView19 = this.f137567i;
            if (luckyMoneyMoneyInputView19 != null) {
                luckyMoneyMoneyInputView19.setShowGroupIcon(false);
            }
            LuckyMoneyMoneyInputView luckyMoneyMoneyInputView20 = this.f137567i;
            if (luckyMoneyMoneyInputView20 != null) {
                luckyMoneyMoneyInputView20.setTitle(getString(R.string.go6));
            }
            if (i16 == 0 && input6 > 0.0d && input5 > 0) {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView21 = this.f137567i;
                if (luckyMoneyMoneyInputView21 != null) {
                    luckyMoneyMoneyInputView21.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input6 * input5));
                }
            } else if (input6 > 0.0d && (luckyMoneyMoneyInputView = this.f137567i) != null) {
                luckyMoneyMoneyInputView.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input6));
            }
            if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.Z)) {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView22 = this.f137567i;
                if (luckyMoneyMoneyInputView22 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var5 = this.f137580p0;
                    luckyMoneyMoneyInputView22.setMaxAmount(x0Var5 != null ? x0Var5.f136974y : 0.0d);
                }
            } else {
                LuckyMoneyMoneyInputView luckyMoneyMoneyInputView23 = this.f137567i;
                if (luckyMoneyMoneyInputView23 != null) {
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var6 = this.f137580p0;
                    luckyMoneyMoneyInputView23.setMaxAmount(x0Var6 != null ? x0Var6.f136960h : 0.0d);
                }
            }
            if (!this.P1) {
                ViewGroup viewGroup4 = this.K;
                if (viewGroup4 != null) {
                    viewGroup4.post(new mc(this));
                }
                this.P1 = true;
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_EXCLUSIVE_FIRST_BOOLEAN_SYNC;
            Object objM = r2VarD.m(y2Var, Boolean.TRUE);
            Boolean bool = objM instanceof Boolean ? (Boolean) objM : null;
            if (bool != null ? bool.booleanValue() : true) {
                l7(getResources().getString(R.string.gl5));
                rg0.j1.u().d().x(y2Var, Boolean.FALSE);
            } else {
                l7(this.Y1);
            }
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.Z) && (textView = this.L) != null) {
            textView.setVisibility(8);
        }
        E4(true, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:320:0x0424  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r25, int r26, android.content.Intent r27) {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED");
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0184  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        EditText editText;
        EditText editText2;
        Dialog dialog;
        super.onDestroy();
        z5 z5Var = this.T;
        ((LinkedList) z5Var.f139084a).clear();
        z5Var.f139087d = null;
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f137581p1;
        if (e4Var != null) {
            e4Var.e();
        }
        Dialog dialog2 = this.f137588s;
        if (dialog2 != null) {
            if ((dialog2.isShowing()) && (dialog = this.f137588s) != null) {
                dialog.dismiss();
            }
        }
        if (this.A1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "commentfooter release", null);
            ChatFooterPanel chatFooterPanel = this.A1;
            if (chatFooterPanel != null) {
                chatFooterPanel.h();
            }
            ChatFooterPanel chatFooterPanel2 = this.A1;
            if (chatFooterPanel2 != null) {
                chatFooterPanel2.a();
            }
        }
        this.f137582p2.dead();
        this.f137561d2.dead();
        this.f137562e2.dead();
        if (this.S1) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_CUSTOM_ENVELOPE_ENTRANCE_INT_SYNC;
            Object objM = r2VarD.m(y2Var, 0);
            Integer num = objM instanceof Integer ? (Integer) objM : null;
            rg0.j1.u().d().x(y2Var, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = 7;
        objArr[1] = Integer.valueOf(this.X1);
        objArr[2] = Float.valueOf(this.W1);
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = this.f137567i;
        objArr[3] = (luckyMoneyMoneyInputView == null || (editText2 = luckyMoneyMoneyInputView.getEditText()) == null) ? null : editText2.getText();
        LuckyMoneyNumInputView luckyMoneyNumInputView = this.f137565h;
        objArr[4] = (luckyMoneyNumInputView == null || (editText = luckyMoneyNumInputView.getEditText()) == null) ? null : editText.getText();
        g0Var.c(25925, objArr);
        MMPAGView mMPAGView = this.D;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        MMPAGView mMPAGView2 = this.D;
        if (mMPAGView2 != null) {
            mMPAGView2.i(this.E);
        }
        this.E = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.F);
        this.F = null;
        i13.k.f266231b = "";
        i13.k.f266232c = 0;
        i13.k.f266233d = 0;
        i13.k.f266234e = 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 == 4) {
            View view = this.f137583q;
            boolean z16 = false;
            if (view != null) {
                if (view != null && view.isShown()) {
                    View view2 = this.f137583q;
                    if (view2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    return true;
                }
            }
            WcPayKeyboard wcPayKeyboard = this.U1;
            if (wcPayKeyboard != null) {
                if (wcPayKeyboard != null && wcPayKeyboard.isShown()) {
                    z16 = true;
                }
                if (z16) {
                    WcPayKeyboard wcPayKeyboard2 = this.U1;
                    if (wcPayKeyboard2 != null) {
                        wcPayKeyboard2.i();
                    }
                    return true;
                }
            }
        }
        return super.onKeyUp(i16, event);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!this.G || this.C == null) {
            return;
        }
        MMPAGView mMPAGView = this.D;
        if (mMPAGView != null) {
            mMPAGView.n();
        }
        View view = this.C;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI", "onPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewPrepareUI", "onPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.G = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.G = false;
        addSceneEndListener(1970);
        Button button = this.f137577o;
        if (300 > 0) {
            WeakReference weakReference = new WeakReference(button);
            WeakReference weakReference2 = new WeakReference(this);
            ((rd5.t0) rd5.t0.f344539d).k(new tm4.h(weakReference2, weakReference, 0, "ViewId_Do_Luckymoney_Btn"), 300L, "wcpay_report_check_btn_no_response");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:536:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x02a8  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r27, int r28, java.lang.String r29, com.tencent.mm.modelbase.n1 r30) {
        /*
            Method dump skipped, instructions count: 1895
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        removeSceneEndListener(1970);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(ba.class);
        set.add(xc.class);
        set.add(vc.class);
        set.add(cd.class);
        set.add(g23.c0.class);
    }
}
