package com.tencent.mm.plugin.luckymoney.ui;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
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
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.base.ViewSetter;
import com.tencent.mm.accessibility.type.ViewType;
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
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.MMScrollView;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import wq4.em3;
import wq4.fm3;
import wq4.ha5;
import wq4.ja5;
import wq4.le3;
import wq4.x63;

/* loaded from: classes10.dex */
public class LuckyMoneyPrepareUI extends LuckyMoneyBaseUI implements nj, v95.v {

    /* renamed from: x2 */
    public static final String f137883x2 = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy2) + "/touch/scene_product.html?scene_id=kf7";
    public RelativeLayout A;
    public String A1;
    public TextView B;
    public boolean B1;
    public TextView C;
    public String C1;
    public ImageView D;
    public String D1;
    public View E;
    public String E1;
    public MMPAGView F;
    public ChatFooterPanel F1;
    public s65.v1 G;
    public b G1;
    public kotlinx.coroutines.x0 H;
    public ViewGroup H1;
    public boolean I;
    public View I1;

    /* renamed from: J */
    public LinearLayout f137884J;
    public IEmojiInfo J1;
    public ImageView K;
    public RedEnvSendWithEmoticonClickStruct K1;
    public WeImageView L;
    public RedEnvSendWithEmoticonDataStruct L1;
    public TextView M;
    public int M1;
    public ViewGroup N;
    public TextView P;
    public int P1;
    public ViewGroup Q;
    public String Q1;
    public TextView R;
    public String R1;
    public ImageView S;
    public String S1;
    public TextView T;
    public ViewGroup U;
    public boolean U1;
    public WeImageView V;
    public TextView W;
    public WcPayBannerView X;
    public int Z;
    public WcPayKeyboard Z1;

    /* renamed from: b2 */
    public float f137886b2;

    /* renamed from: h2 */
    public LinearLayout f137893h2;

    /* renamed from: i2 */
    public com.tencent.mm.plugin.luckymoney.model.j f137895i2;

    /* renamed from: j2 */
    public final IListener f137896j2;

    /* renamed from: k2 */
    public final IListener f137897k2;

    /* renamed from: l1 */
    public boolean f137898l1;

    /* renamed from: l2 */
    public int f137899l2;

    /* renamed from: m2 */
    public String f137901m2;

    /* renamed from: n2 */
    public int f137903n2;

    /* renamed from: o2 */
    public long f137905o2;

    /* renamed from: p0 */
    public int f137907p0;

    /* renamed from: p1 */
    public int f137908p1;

    /* renamed from: p2 */
    public long f137909p2;

    /* renamed from: q */
    public View f137910q;

    /* renamed from: q1 */
    public com.tencent.mm.plugin.luckymoney.model.x0 f137911q1;

    /* renamed from: q2 */
    public String f137912q2;

    /* renamed from: r */
    public TextView f137913r;

    /* renamed from: r1 */
    public com.tencent.mm.plugin.luckymoney.model.m f137914r1;

    /* renamed from: r2 */
    public boolean f137915r2;

    /* renamed from: s1 */
    public String f137917s1;

    /* renamed from: s2 */
    public boolean f137918s2;

    /* renamed from: t1 */
    public int f137920t1;

    /* renamed from: t2 */
    public boolean f137921t2;

    /* renamed from: u2 */
    public boolean f137924u2;

    /* renamed from: v */
    public View f137925v;

    /* renamed from: v2 */
    public final IListener f137927v2;

    /* renamed from: w */
    public View f137928w;

    /* renamed from: w2 */
    public int f137930w2;

    /* renamed from: x */
    public ViewGroup f137931x;

    /* renamed from: x0 */
    public String f137932x0;

    /* renamed from: y */
    public MMScrollView f137934y;

    /* renamed from: y0 */
    public int f137935y0;

    /* renamed from: y1 */
    public RealnameGuideHelper f137936y1;

    /* renamed from: z */
    public TextView f137937z;

    /* renamed from: h */
    public LuckyMoneyNumInputView f137892h = null;

    /* renamed from: i */
    public LuckyMoneyMoneyInputView f137894i = null;

    /* renamed from: m */
    public LuckyMoneyTextInputView f137900m = null;

    /* renamed from: n */
    public TextView f137902n = null;

    /* renamed from: o */
    public Button f137904o = null;

    /* renamed from: p */
    public Button f137906p = null;

    /* renamed from: s */
    public Dialog f137916s = null;

    /* renamed from: t */
    public Dialog f137919t = null;

    /* renamed from: u */
    public Dialog f137922u = null;
    public final z5 Y = new z5();

    /* renamed from: u1 */
    public com.tencent.mm.sdk.platformtools.e4 f137923u1 = null;

    /* renamed from: v1 */
    public int f137926v1 = 1;

    /* renamed from: w1 */
    public String f137929w1 = com.tencent.mm.wallet_core.ui.r1.l("CNY");

    /* renamed from: x1 */
    public String f137933x1 = null;

    /* renamed from: z1 */
    public String f137938z1 = "";
    public int N1 = 1;
    public int O1 = 0;
    public boolean T1 = false;
    public boolean V1 = false;
    public boolean W1 = false;
    public boolean X1 = false;
    public boolean Y1 = false;

    /* renamed from: a2 */
    public float f137885a2 = 0.0f;

    /* renamed from: c2 */
    public int f137887c2 = 1;

    /* renamed from: d2 */
    public String f137888d2 = "";

    /* renamed from: e2 */
    public ja5 f137889e2 = null;

    /* renamed from: f2 */
    public boolean f137890f2 = false;

    /* renamed from: g2 */
    public boolean f137891g2 = false;

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$1 */
    public class AnonymousClass1 extends IListener<PayLoopInterruptEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 1264607315;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            if (1 != ((PayLoopInterruptEvent) iEvent).f51958g.f212829a) {
                return false;
            }
            LuckyMoneyPrepareUI.this.finish();
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$10 */
    class AnonymousClass10 implements Runnable {
        public AnonymousClass10() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            if (luckyMoneyPrepareUI.isFinishing() || luckyMoneyPrepareUI.isDestroyed()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[refreshViewByConfigAndSourceMac] isFinishing() || isDestroyed()", null);
                return;
            }
            luckyMoneyPrepareUI.i7(false);
            String stringExtra = luckyMoneyPrepareUI.getIntent().getStringExtra("key_username");
            HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
            if (nt0.b2.Q(stringExtra)) {
                j13.m.ma().ga().g();
            } else if (luckyMoneyPrepareUI.f137908p1 == 3) {
                j13.m.ma().fa().g();
            } else {
                ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
                if (!com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                    j13.m.ma().aa().g();
                }
            }
            luckyMoneyPrepareUI.n7();
            if (nt0.b2.Q(luckyMoneyPrepareUI.getIntent().getStringExtra("key_username"))) {
                luckyMoneyPrepareUI.f137914r1 = j13.m.ma().ga().c();
            } else if (luckyMoneyPrepareUI.f137908p1 == 3) {
                luckyMoneyPrepareUI.f137914r1 = j13.m.ma().fa().c();
            } else {
                ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
                if (!com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                    luckyMoneyPrepareUI.f137914r1 = j13.m.ma().aa().c();
                }
            }
            luckyMoneyPrepareUI.Z6();
            com.tencent.mm.plugin.luckymoney.model.m mVar = luckyMoneyPrepareUI.f137914r1;
            if (mVar == null) {
                luckyMoneyPrepareUI.o7(null);
                return;
            }
            em3 em3Var = mVar.f136781a;
            if (em3Var != null) {
                luckyMoneyPrepareUI.P1 = em3Var.f398314y;
                luckyMoneyPrepareUI.Q1 = em3Var.f398312w;
                luckyMoneyPrepareUI.R1 = em3Var.f398313x;
            }
            luckyMoneyPrepareUI.o7(em3Var);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 10);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$11 */
    class AnonymousClass11 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.m0 f137944d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(com.tencent.mm.plugin.luckymoney.model.m0 m0Var) {
            super(false);
            m0Var = m0Var;
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            com.tencent.mm.plugin.luckymoney.model.m0 m0Var = m0Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "jump to action type: %s", Integer.valueOf(m0Var.f136788g));
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = LuckyMoneyPrepareUI.f137883x2;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            g0Var.c(18890, 12, Integer.valueOf(luckyMoneyPrepareUI.f7()), luckyMoneyPrepareUI.S1, luckyMoneyPrepareUI.h7(), luckyMoneyPrepareUI.e7(), luckyMoneyPrepareUI.g7());
            switch (m0Var.f136788g) {
                case 1:
                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI.getContext(), m0Var.f136789h, false);
                    break;
                case 2:
                    com.tencent.mm.wallet_core.ui.r1.c0(luckyMoneyPrepareUI.getContext(), m0Var.f136790i);
                    break;
                case 3:
                    com.tencent.mm.wallet_core.ui.r1.d0(m0Var.f136790i, m0Var.f136789h, 0, 1100);
                    break;
                case 4:
                    Intent intent = new Intent();
                    intent.putExtra("finder_username", m0Var.f136790i);
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    b32.a1.f11528a.t(luckyMoneyPrepareUI.getContext(), intent);
                    break;
                case 5:
                case 6:
                    String str2 = m0Var.f136790i;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                        vj.c0 c0Var = new vj.c0(str2);
                        c0Var.f383223f = 21;
                        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
                        if (p6Var != null) {
                            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(luckyMoneyPrepareUI.getContext(), c0Var);
                            break;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "emoticon liteapp service not found", null);
                            break;
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "emoticon liteapp service not found", null);
                        break;
                    }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$12 */
    class AnonymousClass12 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$12$1 */
        class AnonymousClass1 implements tw4.o4 {
            public AnonymousClass1() {
            }

            @Override // tw4.o4
            public void onCreateMMMenu(tw4.g4 g4Var) {
                LuckyMoneyPrepareUI luckyMoneyPrepareUI;
                int i16;
                i13.k.f266230a.a(11);
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                g4Var.f(1, LuckyMoneyPrepareUI.this.getString(R.string.glr));
                g4Var.f(2, LuckyMoneyPrepareUI.this.getString(R.string.gls));
                ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_exclusive_lucky_money, 0);
                int intExtra = LuckyMoneyPrepareUI.this.getIntent().getIntExtra("key_chatroom_num", 0);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "%s: isOpenImIncludeAssociateRoom:%s", LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"), Boolean.valueOf(nt0.b2.P(LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"))));
                LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                if (!luckyMoneyPrepareUI2.f137911q1.f136971v || luckyMoneyPrepareUI2.f137926v1 != 1 || nt0.b2.P(luckyMoneyPrepareUI2.getIntent().getStringExtra("key_username")) || (i16 = (luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this).f137908p1) == 2 || i16 == 3 || intExtra <= 1) {
                    return;
                }
                g4Var.f(3, luckyMoneyPrepareUI.getString(R.string.glp));
            }
        }

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$12$2 */
        class AnonymousClass2 implements tw4.t4 {
            public AnonymousClass2() {
            }

            @Override // tw4.t4
            public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                int itemId = menuItem.getItemId();
                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                int i17 = luckyMoneyPrepareUI.Z;
                i13.k kVar = i13.k.f266230a;
                if (itemId == 1) {
                    luckyMoneyPrepareUI.Z = 1;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 2);
                    LuckyMoneyPrepareUI.this.f137887c2 = 3;
                    i13.k.f266234e = 2;
                    kVar.a(12);
                } else if (itemId == 2) {
                    luckyMoneyPrepareUI.Z = 0;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 3);
                    LuckyMoneyPrepareUI.this.f137887c2 = 2;
                    i13.k.f266234e = 1;
                    kVar.a(13);
                } else if (itemId == 3) {
                    luckyMoneyPrepareUI.Z = 3;
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 13);
                    LuckyMoneyPrepareUI.this.f137887c2 = 4;
                    i13.k.f266234e = 3;
                    kVar.a(14);
                }
                LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                if (luckyMoneyPrepareUI2.V1 && i17 != luckyMoneyPrepareUI2.Z) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 2);
                    LuckyMoneyPrepareUI.this.W1 = true;
                }
                LuckyMoneyPrepareUI.this.q7(i17);
            }
        }

        public AnonymousClass12() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            i13.k.f266230a.a(10);
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.hideTenpayKB();
            luckyMoneyPrepareUI.hideVKB();
            luckyMoneyPrepareUI.Z1.i();
            y45.j0 j0Var = new y45.j0(luckyMoneyPrepareUI.getContext(), false, 1);
            j0Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.12.1
                public AnonymousClass1() {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(tw4.g4 g4Var) {
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI2;
                    int i16;
                    i13.k.f266230a.a(11);
                    AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                    g4Var.f(1, LuckyMoneyPrepareUI.this.getString(R.string.glr));
                    g4Var.f(2, LuckyMoneyPrepareUI.this.getString(R.string.gls));
                    ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_exclusive_lucky_money, 0);
                    int intExtra = LuckyMoneyPrepareUI.this.getIntent().getIntExtra("key_chatroom_num", 0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "%s: isOpenImIncludeAssociateRoom:%s", LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"), Boolean.valueOf(nt0.b2.P(LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"))));
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this;
                    if (!luckyMoneyPrepareUI22.f137911q1.f136971v || luckyMoneyPrepareUI22.f137926v1 != 1 || nt0.b2.P(luckyMoneyPrepareUI22.getIntent().getStringExtra("key_username")) || (i16 = (luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this).f137908p1) == 2 || i16 == 3 || intExtra <= 1) {
                        return;
                    }
                    g4Var.f(3, luckyMoneyPrepareUI2.getString(R.string.glp));
                }
            };
            j0Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.12.2
                public AnonymousClass2() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                    int itemId = menuItem.getItemId();
                    AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                    int i17 = luckyMoneyPrepareUI2.Z;
                    i13.k kVar = i13.k.f266230a;
                    if (itemId == 1) {
                        luckyMoneyPrepareUI2.Z = 1;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 2);
                        LuckyMoneyPrepareUI.this.f137887c2 = 3;
                        i13.k.f266234e = 2;
                        kVar.a(12);
                    } else if (itemId == 2) {
                        luckyMoneyPrepareUI2.Z = 0;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 3);
                        LuckyMoneyPrepareUI.this.f137887c2 = 2;
                        i13.k.f266234e = 1;
                        kVar.a(13);
                    } else if (itemId == 3) {
                        luckyMoneyPrepareUI2.Z = 3;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 13);
                        LuckyMoneyPrepareUI.this.f137887c2 = 4;
                        i13.k.f266234e = 3;
                        kVar.a(14);
                    }
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this;
                    if (luckyMoneyPrepareUI22.V1 && i17 != luckyMoneyPrepareUI22.Z) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 2);
                        LuckyMoneyPrepareUI.this.W1 = true;
                    }
                    LuckyMoneyPrepareUI.this.q7(i17);
                }
            };
            j0Var.u();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$13 */
    class AnonymousClass13 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass13() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) throws ClassNotFoundException {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.hideTenpayKB();
            luckyMoneyPrepareUI.hideVKB();
            luckyMoneyPrepareUI.Z1.i();
            Intent intent = new Intent(luckyMoneyPrepareUI.getContext(), (Class<?>) LuckyMoneyExclusiveSelectContactUI.class);
            intent.putExtra("chatroomName", luckyMoneyPrepareUI.D1);
            luckyMoneyPrepareUI.startActivityForResult(intent, 6);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$14 */
    /* loaded from: classes3.dex */
    class AnonymousClass14 implements Runnable {
        public AnonymousClass14() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            TextView textView = (TextView) luckyMoneyPrepareUI.findViewById(R.id.j1h);
            ImageView imageView = (ImageView) luckyMoneyPrepareUI.findViewById(R.id.j1e);
            int left = (imageView.getLeft() - is4.a.b(luckyMoneyPrepareUI.getContext(), 8)) - (textView.getRight() + is4.a.b(luckyMoneyPrepareUI.getContext(), 52));
            if (left > 0) {
                luckyMoneyPrepareUI.T.setMaxWidth(left);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$15 */
    class AnonymousClass15 implements DialogInterface.OnCancelListener {
        public AnonymousClass15() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doPrepareBtnClick] coperationTipDialogNoTransparent onCancel()", null);
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.f137921t2 = false;
            luckyMoneyPrepareUI.f137918s2 = false;
            Dialog dialog = luckyMoneyPrepareUI.f137922u;
            if (dialog != null && dialog.isShowing()) {
                luckyMoneyPrepareUI.f137922u.dismiss();
            }
            if (luckyMoneyPrepareUI.getContentView().getVisibility() == 8 || luckyMoneyPrepareUI.getContentView().getVisibility() == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "usr cancel, & visibility not visiable, so finish", null);
                luckyMoneyPrepareUI.finish();
            }
            luckyMoneyPrepareUI.forceCancel();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$16 */
    class AnonymousClass16 implements DialogInterface.OnCancelListener {
        public AnonymousClass16() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            Dialog dialog = luckyMoneyPrepareUI.f137916s;
            if (dialog != null && dialog.isShowing()) {
                luckyMoneyPrepareUI.f137916s.dismiss();
            }
            if (luckyMoneyPrepareUI.getContentView().getVisibility() == 8 || luckyMoneyPrepareUI.getContentView().getVisibility() == 4) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "usr cancel, & visibility not visiable, so finish", null);
                luckyMoneyPrepareUI.finish();
            }
            luckyMoneyPrepareUI.forceCancel();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$17 */
    /* loaded from: classes7.dex */
    class AnonymousClass17 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass17() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            String str = LuckyMoneyPrepareUI.f137883x2;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.getClass();
            y45.j0 j0Var = new y45.j0(luckyMoneyPrepareUI, 1, false);
            j0Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.25
                public AnonymousClass25() {
                }

                @Override // tw4.o4
                public void onCreateMMMenu(tw4.g4 g4Var) {
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                    g4Var.add(0, 0, 0, luckyMoneyPrepareUI2.getString(R.string.gjn));
                    g4Var.add(0, 1, 0, luckyMoneyPrepareUI2.getString(R.string.kmx));
                }
            };
            j0Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.26
                public AnonymousClass26() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem2, int i16) {
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                    if (i16 == 0) {
                        Intent intent = new Intent();
                        intent.setClass(luckyMoneyPrepareUI2.getContext(), LuckyMoneyMyRecordUI.class);
                        intent.putExtra("key_username", luckyMoneyPrepareUI2.getIntent().getStringExtra("key_username"));
                        intent.putExtra("key_type", 2);
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = LuckyMoneyPrepareUI.this;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(intent);
                        Collections.reverse(arrayList);
                        ie0.a.d(luckyMoneyPrepareUI3, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$26", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        luckyMoneyPrepareUI3.startActivity((Intent) arrayList.get(0));
                        ie0.a.f(luckyMoneyPrepareUI3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$26", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        return;
                    }
                    if (i16 == 1) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15511, Integer.valueOf(luckyMoneyPrepareUI2.f137926v1), 1);
                        if (luckyMoneyPrepareUI2.f137926v1 == 1) {
                            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), LuckyMoneyPrepareUI.f137883x2, false);
                            return;
                        }
                        Object[] objArr = new Object[1];
                        com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyPrepareUI2.f137911q1;
                        objArr[0] = x0Var != null ? x0Var.f136967r : "";
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "show qa foreign, config url: %s", objArr);
                        com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = luckyMoneyPrepareUI2.f137911q1;
                        if (x0Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var2.f136967r)) {
                            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), "https://hkwallet.moneydata.hk/hybrid/www/weixin/hongbao_hk_v2/zh_hk/faq.shtml", false);
                        } else {
                            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), luckyMoneyPrepareUI2.f137911q1.f136967r, false);
                        }
                    }
                }
            };
            j0Var.u();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$18 */
    /* loaded from: classes7.dex */
    class AnonymousClass18 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass18() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyPrepareUI.f137911q1;
            if (x0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var.f136967r)) {
                com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI.getContext(), "https://hkwallet.moneydata.hk/hybrid/www/weixin/hongbao_hk_v2/zh_hk/faq.shtml", false);
                return true;
            }
            com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI.getContext(), luckyMoneyPrepareUI.f137911q1.f136967r, false);
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$19 */
    class AnonymousClass19 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ boolean f137955d;

        /* renamed from: e */
        public final /* synthetic */ boolean f137956e;

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$19$1 */
        class AnonymousClass1 implements sn {
            public AnonymousClass1() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass19(boolean z16, boolean z17) {
            super(false);
            this.f137955d = z16;
            this.f137956e = z17;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:192:0x0089  */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v19, types: [com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI] */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v66 */
        /* JADX WARN: Type inference failed for: r2v67 */
        /* JADX WARN: Type inference failed for: r2v68 */
        /* JADX WARN: Type inference failed for: r2v7, types: [com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI] */
        /* JADX WARN: Type inference failed for: r2v8 */
        /* JADX WARN: Type inference failed for: r2v9, types: [android.view.View] */
        @Override // com.tencent.mm.wallet_core.ui.z1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onRealClick(android.view.View r21) {
            /*
                Method dump skipped, instructions count: 941
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.AnonymousClass19.onRealClick(android.view.View):void");
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$2 */
    public class AnonymousClass2 extends IListener<HKCashierJSApiPayResultEvent> {
        public AnonymousClass2(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1594159370;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            HKCashierJSApiPayResultEvent hKCashierJSApiPayResultEvent = (HKCashierJSApiPayResultEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "hkCashierPayResultIListener callback", null);
            if (hKCashierJSApiPayResultEvent.f51775g.f212701a == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "hkCashierPayResultIListener callback paysucc", null);
                hKCashierJSApiPayResultEvent.f51775g.f212702b = 1;
                rd5.u0 u0Var = rd5.t0.f344539d;
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$2$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        LuckyMoneyPrepareUI.this.finish();
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(runnable, 200L, false);
            }
            LuckyMoneyPrepareUI.this.f137897k2.dead();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$20 */
    class AnonymousClass20 implements com.tencent.mm.wallet_core.model.d {

        /* renamed from: a */
        public final /* synthetic */ Dialog f137960a;

        /* renamed from: b */
        public final /* synthetic */ boolean f137961b;

        public AnonymousClass20(Dialog dialog, boolean z16) {
            dialog = dialog;
            z = z16;
        }

        @Override // com.tencent.mm.wallet_core.model.d
        public /* bridge */ /* synthetic */ void a(Object obj) {
        }

        @Override // com.tencent.mm.wallet_core.model.d
        public void b(Object obj, int i16, int i17) {
            le3 le3Var = (le3) obj;
            Dialog dialog = dialog;
            if (dialog != null && dialog.isShowing()) {
                dialog.dismiss();
            }
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            if (le3Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[openLocalEnvelopeLayout] netCallback failed", null);
                com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyPrepareUI.getContext(), "");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[openLocalEnvelopeLayout] netCallback retcode: %s", Integer.valueOf(le3Var.f403999d));
            if (le3Var.f403999d != 0) {
                com.tencent.mm.wallet_core.ui.r1.N(le3Var.f404000e);
                return;
            }
            try {
                LuckyMoneyPrepareUI.N6(luckyMoneyPrepareUI, le3Var.toByteArray(), true, z);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyPrepareUI", e16, "", new Object[0]);
            }
            luckyMoneyPrepareUI.M.setVisibility(8);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().j(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_HOME_STRING_SYNC);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$21 */
    /* loaded from: classes7.dex */
    class AnonymousClass21 implements DialogInterface.OnClickListener {
        public AnonymousClass21(LuckyMoneyPrepareUI luckyMoneyPrepareUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$22 */
    /* loaded from: classes3.dex */
    class AnonymousClass22 implements s65.v1 {
        public AnonymousClass22() {
        }

        @Override // s65.v1
        public void a(MMPAGView mMPAGView) {
        }

        @Override // s65.v1
        public void b(MMPAGView mMPAGView) {
            View view = LuckyMoneyPrepareUI.this.E;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$22", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$22", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }

        @Override // s65.v1
        public void c(MMPAGView mMPAGView) {
        }

        @Override // s65.v1
        public void e(MMPAGView mMPAGView) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$23 */
    class AnonymousClass23 implements s65.u1 {
        public AnonymousClass23(LuckyMoneyPrepareUI luckyMoneyPrepareUI) {
        }

        @Override // s65.u1
        public void onFlush() {
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$24 */
    class AnonymousClass24 implements com.tencent.mm.wallet_core.model.y1 {

        /* renamed from: a */
        public final /* synthetic */ long f137964a;

        /* renamed from: b */
        public final /* synthetic */ em3 f137965b;

        public AnonymousClass24(long j16, em3 em3Var) {
            j = j16;
            em3Var = em3Var;
        }

        @Override // com.tencent.mm.wallet_core.model.y1
        public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            boolean z16 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
            em3 em3Var = em3Var;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            if (z16) {
                String str = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "downloadComplete success\uff0cfile path: %s", str);
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.h(3, str, luckyMoneyPrepareUI.F);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var.f398299g.f399182v, 1, 4, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
            View view = luckyMoneyPrepareUI.E;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$24", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$24", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var.f398299g.f399182v, 2, 4, Long.valueOf(jCurrentTimeMillis));
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$25 */
    /* loaded from: classes.dex */
    class AnonymousClass25 implements tw4.o4 {
        public AnonymousClass25() {
        }

        @Override // tw4.o4
        public void onCreateMMMenu(tw4.g4 g4Var) {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
            g4Var.add(0, 0, 0, luckyMoneyPrepareUI2.getString(R.string.gjn));
            g4Var.add(0, 1, 0, luckyMoneyPrepareUI2.getString(R.string.kmx));
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$26 */
    /* loaded from: classes7.dex */
    class AnonymousClass26 implements tw4.t4 {
        public AnonymousClass26() {
        }

        @Override // tw4.t4
        public void onMMMenuItemSelected(MenuItem menuItem2, int i16) {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
            if (i16 == 0) {
                Intent intent = new Intent();
                intent.setClass(luckyMoneyPrepareUI2.getContext(), LuckyMoneyMyRecordUI.class);
                intent.putExtra("key_username", luckyMoneyPrepareUI2.getIntent().getStringExtra("key_username"));
                intent.putExtra("key_type", 2);
                LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = LuckyMoneyPrepareUI.this;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(luckyMoneyPrepareUI3, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$26", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                luckyMoneyPrepareUI3.startActivity((Intent) arrayList.get(0));
                ie0.a.f(luckyMoneyPrepareUI3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$26", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            if (i16 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15511, Integer.valueOf(luckyMoneyPrepareUI2.f137926v1), 1);
                if (luckyMoneyPrepareUI2.f137926v1 == 1) {
                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), LuckyMoneyPrepareUI.f137883x2, false);
                    return;
                }
                Object[] objArr = new Object[1];
                com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyPrepareUI2.f137911q1;
                objArr[0] = x0Var != null ? x0Var.f136967r : "";
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "show qa foreign, config url: %s", objArr);
                com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = luckyMoneyPrepareUI2.f137911q1;
                if (x0Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var2.f136967r)) {
                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), "https://hkwallet.moneydata.hk/hybrid/www/weixin/hongbao_hk_v2/zh_hk/faq.shtml", false);
                } else {
                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), luckyMoneyPrepareUI2.f137911q1.f136967r, false);
                }
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$27 */
    /* loaded from: classes7.dex */
    class AnonymousClass27 implements TextWatcher {

        /* renamed from: d */
        public final /* synthetic */ EditText f137969d;

        public AnonymousClass27(LuckyMoneyPrepareUI luckyMoneyPrepareUI, EditText editText) {
            editText = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            String string = editable.toString();
            Matcher matcher = Pattern.compile("(\\d+\\.?\\d{0,2})").matcher(string);
            if (matcher.find()) {
                String strGroup = matcher.group();
                if (!strGroup.equals(string) && !string.startsWith(".")) {
                    editable.replace(0, editable.length(), strGroup);
                    return;
                }
            }
            boolean zStartsWith = string.startsWith(".");
            EditText editText = editText;
            if (zStartsWith) {
                editable.insert(0, "0");
            } else if (WalletFormView.f(string, editText)) {
                return;
            }
            String string2 = editable.toString();
            int iIndexOf = string2.indexOf(".");
            int length = string2.length();
            if (iIndexOf >= 0 && length - iIndexOf > 3) {
                editable.delete(iIndexOf + 3, length);
            } else if (iIndexOf > 6) {
                editable.delete(6, iIndexOf);
            } else if (iIndexOf == -1 && length > 6) {
                editable.delete(6, length);
            }
            editText.setContentDescription(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$28 */
    /* loaded from: classes3.dex */
    class AnonymousClass28 implements TextWatcher {

        /* renamed from: d */
        public final /* synthetic */ EditText f137970d;

        public AnonymousClass28(LuckyMoneyPrepareUI luckyMoneyPrepareUI, EditText editText) {
            editText = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            editText.setContentDescription(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$3 */
    class AnonymousClass3 implements MenuItem.OnMenuItemClickListener {
        public AnonymousClass3() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            LuckyMoneyPrepareUI.this.finish();
            return true;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$30 */
    /* loaded from: classes7.dex */
    class AnonymousClass30 implements DialogInterface.OnClickListener {
        public AnonymousClass30(LuckyMoneyPrepareUI luckyMoneyPrepareUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            dialogInterface.dismiss();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$31 */
    public class AnonymousClass31 extends IListener<Show261AlertEvent> {

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$31$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {

            /* renamed from: d */
            public final /* synthetic */ rf4.a f137973d;

            public AnonymousClass1(rf4.a aVar) {
                aVar = aVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                rf4.a aVar = aVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "goto h5: %s", aVar.f344969d);
                AnonymousClass31 anonymousClass31 = AnonymousClass31.this;
                com.tencent.mm.wallet_core.ui.r1.Y(LuckyMoneyPrepareUI.this.getContext(), aVar.f344969d, false);
                LuckyMoneyPrepareUI.this.f137924u2 = false;
            }
        }

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$31$2 */
        class AnonymousClass2 implements DialogInterface.OnClickListener {
            public AnonymousClass2() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i16) {
                LuckyMoneyPrepareUI.this.f137924u2 = false;
            }
        }

        public AnonymousClass31(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -2016047906;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            Show261AlertEvent show261AlertEvent = (Show261AlertEvent) iEvent;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            Dialog dialog = luckyMoneyPrepareUI.f137916s;
            if (dialog != null && dialog.isShowing()) {
                luckyMoneyPrepareUI.f137916s.dismiss();
            }
            rf4.a aVar = show261AlertEvent.f52123g.f213875a;
            if (aVar == null || !aVar.a()) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "show 261 alert item", null);
            luckyMoneyPrepareUI.f137924u2 = true;
            tw4.e1.z(luckyMoneyPrepareUI.getContext(), aVar.f344966a, "", aVar.f344968c, aVar.f344967b, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.31.1

                /* renamed from: d */
                public final /* synthetic */ rf4.a f137973d;

                public AnonymousClass1(rf4.a aVar2) {
                    aVar = aVar2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    rf4.a aVar2 = aVar;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "goto h5: %s", aVar2.f344969d);
                    AnonymousClass31 anonymousClass31 = AnonymousClass31.this;
                    com.tencent.mm.wallet_core.ui.r1.Y(LuckyMoneyPrepareUI.this.getContext(), aVar2.f344969d, false);
                    LuckyMoneyPrepareUI.this.f137924u2 = false;
                }
            }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.31.2
                public AnonymousClass2() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    LuckyMoneyPrepareUI.this.f137924u2 = false;
                }
            });
            return false;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$32 */
    class AnonymousClass32 implements com.tencent.mm.wallet_core.model.q {
        public AnonymousClass32() {
        }

        @Override // com.tencent.mm.wallet_core.model.q
        public void a(int i16, String str) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "onSceneEnd() scene:NetScenePrepareLuckyMoney JumpRemind:onNext()", null);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            boolean z17 = i16 == 2;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            if (z17 && com.tencent.mm.sdk.platformtools.x8.D0(str, "requestwxhb")) {
                String str2 = LuckyMoneyPrepareUI.f137883x2;
                luckyMoneyPrepareUI.V6(1);
            } else {
                if (i16 == 1) {
                    ((cr.a) ((dr.c0) bv4.n0.c(dr.c0.class))).getClass();
                    c01.b.c(luckyMoneyPrepareUI, str, 0, true);
                }
            }
        }

        @Override // com.tencent.mm.wallet_core.model.q
        public void onCancel() {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "onSceneEnd() scene:NetScenePrepareLuckyMoney JumpRemind:onCancel()", null);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$33 */
    class AnonymousClass33 implements DialogInterface.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.modelbase.n1 f137977d;

        public AnonymousClass33(com.tencent.mm.modelbase.n1 n1Var) {
            n1Var = n1Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            if (com.tencent.mm.plugin.luckymoney.model.u5.N(n1Var)) {
                LuckyMoneyPrepareUI.this.finish();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$34 */
    class AnonymousClass34 implements Runnable {
        public AnonymousClass34() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LuckyMoneyPrepareUI.this.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$35 */
    /* loaded from: classes.dex */
    class AnonymousClass35 implements Runnable {
        public AnonymousClass35() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Intent intent = new Intent();
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            intent.putExtra("key_username", luckyMoneyPrepareUI.D1);
            intent.setClass(luckyMoneyPrepareUI.getContext(), LuckyMoneyIndexUI.class);
            intent.addFlags(67108864);
            AppCompatActivity context = luckyMoneyPrepareUI.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$35", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$35", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyPrepareUI.finish();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$36 */
    /* loaded from: classes.dex */
    class AnonymousClass36 implements DialogInterface.OnClickListener {
        public AnonymousClass36() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            Intent intent = new Intent();
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            intent.setClass(luckyMoneyPrepareUI.getContext(), LuckyMoneyMyRecordUI.class);
            intent.putExtra("key_type", 1);
            intent.putExtra("key_username", luckyMoneyPrepareUI.getIntent().getStringExtra("key_username"));
            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(luckyMoneyPrepareUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$36", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyPrepareUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(luckyMoneyPrepareUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$36", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$37 */
    /* loaded from: classes7.dex */
    class AnonymousClass37 implements DialogInterface.OnClickListener {
        public AnonymousClass37(LuckyMoneyPrepareUI luckyMoneyPrepareUI) {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$38 */
    class AnonymousClass38 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.k5 f137982d;

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$38$1 */
        class AnonymousClass1 implements tw4.o4 {

            /* renamed from: d */
            public final /* synthetic */ boolean f137984d;

            public AnonymousClass1(boolean z16) {
                z = z16;
            }

            @Override // tw4.o4
            public void onCreateMMMenu(tw4.g4 g4Var) {
                boolean z16 = z;
                AnonymousClass38 anonymousClass38 = AnonymousClass38.this;
                if (z16) {
                    g4Var.d(3, LuckyMoneyPrepareUI.this.getResources().getColor(R.color.xj), LuckyMoneyPrepareUI.this.getContext().getString(R.string.gjr));
                    return;
                }
                int i16 = k5Var.B;
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (i16 == 1) {
                    g4Var.a(1, R.string.gm6);
                }
                g4Var.a(2, R.string.gnk);
            }
        }

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$38$2 */
        class AnonymousClass2 implements tw4.t4 {
            public AnonymousClass2() {
            }

            @Override // tw4.t4
            public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
                int itemId = menuItem.getItemId();
                AnonymousClass38 anonymousClass38 = AnonymousClass38.this;
                if (itemId == 1) {
                    LuckyMoneyPrepareUI.this.O1 = 1;
                    com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                    String str = luckyMoneyPrepareUI.D1;
                    ((hz.k) e7Var).getClass();
                    su1.i.b(luckyMoneyPrepareUI, 4, str);
                    luckyMoneyPrepareUI.K1 = new RedEnvSendWithEmoticonClickStruct();
                    RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = luckyMoneyPrepareUI.K1;
                    redEnvSendWithEmoticonClickStruct.f57017d = 4L;
                    redEnvSendWithEmoticonClickStruct.k();
                    return;
                }
                if (itemId == 2) {
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                    luckyMoneyPrepareUI2.O1 = 2;
                    LuckyMoneyPrepareUI.O6(luckyMoneyPrepareUI2);
                } else {
                    if (itemId != 3) {
                        return;
                    }
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = LuckyMoneyPrepareUI.this;
                    luckyMoneyPrepareUI3.N1 = 1;
                    LuckyMoneyTextInputView luckyMoneyTextInputView = luckyMoneyPrepareUI3.f137900m;
                    luckyMoneyTextInputView.f138019f.setTag("");
                    luckyMoneyTextInputView.f138020g.setVisibility(0);
                    luckyMoneyTextInputView.f138021h.setVisibility(8);
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI4 = LuckyMoneyPrepareUI.this;
                    luckyMoneyPrepareUI4.J1 = null;
                    luckyMoneyPrepareUI4.K1 = new RedEnvSendWithEmoticonClickStruct();
                    RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct2 = luckyMoneyPrepareUI4.K1;
                    redEnvSendWithEmoticonClickStruct2.f57017d = 5L;
                    redEnvSendWithEmoticonClickStruct2.k();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass38(com.tencent.mm.plugin.luckymoney.model.k5 k5Var) {
            super(false);
            k5Var = k5Var;
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            i13.k.f266230a.a(7);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.K1 = redEnvSendWithEmoticonClickStruct;
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct2 = luckyMoneyPrepareUI.K1;
            redEnvSendWithEmoticonClickStruct2.f57017d = 2L;
            redEnvSendWithEmoticonClickStruct2.k();
            boolean zC0 = com.tencent.mm.sdk.platformtools.x8.C0(view.getTag(), "delete");
            if (!zC0) {
                if (!(k5Var.B == 1)) {
                    luckyMoneyPrepareUI.O1 = 2;
                    LuckyMoneyPrepareUI.O6(luckyMoneyPrepareUI);
                    return;
                }
            }
            y45.j0 j0Var = new y45.j0(luckyMoneyPrepareUI.getContext(), 1, false);
            j0Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.38.1

                /* renamed from: d */
                public final /* synthetic */ boolean f137984d;

                public AnonymousClass1(boolean zC02) {
                    z = zC02;
                }

                @Override // tw4.o4
                public void onCreateMMMenu(tw4.g4 g4Var) {
                    boolean z16 = z;
                    AnonymousClass38 anonymousClass38 = AnonymousClass38.this;
                    if (z16) {
                        g4Var.d(3, LuckyMoneyPrepareUI.this.getResources().getColor(R.color.xj), LuckyMoneyPrepareUI.this.getContext().getString(R.string.gjr));
                        return;
                    }
                    int i16 = k5Var.B;
                    boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (i16 == 1) {
                        g4Var.a(1, R.string.gm6);
                    }
                    g4Var.a(2, R.string.gnk);
                }
            };
            j0Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.38.2
                public AnonymousClass2() {
                }

                @Override // tw4.t4
                public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "showLuckyHbDlg() onMMMenuItemSelected menuItemId:%s", Integer.valueOf(menuItem.getItemId()));
                    int itemId = menuItem.getItemId();
                    AnonymousClass38 anonymousClass38 = AnonymousClass38.this;
                    if (itemId == 1) {
                        LuckyMoneyPrepareUI.this.O1 = 1;
                        com.tencent.mm.feature.emoji.api.e7 e7Var = (com.tencent.mm.feature.emoji.api.e7) bv4.n0.c(com.tencent.mm.feature.emoji.api.e7.class);
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                        String str = luckyMoneyPrepareUI2.D1;
                        ((hz.k) e7Var).getClass();
                        su1.i.b(luckyMoneyPrepareUI2, 4, str);
                        luckyMoneyPrepareUI2.K1 = new RedEnvSendWithEmoticonClickStruct();
                        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct3 = luckyMoneyPrepareUI2.K1;
                        redEnvSendWithEmoticonClickStruct3.f57017d = 4L;
                        redEnvSendWithEmoticonClickStruct3.k();
                        return;
                    }
                    if (itemId == 2) {
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this;
                        luckyMoneyPrepareUI22.O1 = 2;
                        LuckyMoneyPrepareUI.O6(luckyMoneyPrepareUI22);
                    } else {
                        if (itemId != 3) {
                            return;
                        }
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = LuckyMoneyPrepareUI.this;
                        luckyMoneyPrepareUI3.N1 = 1;
                        LuckyMoneyTextInputView luckyMoneyTextInputView = luckyMoneyPrepareUI3.f137900m;
                        luckyMoneyTextInputView.f138019f.setTag("");
                        luckyMoneyTextInputView.f138020g.setVisibility(0);
                        luckyMoneyTextInputView.f138021h.setVisibility(8);
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI4 = LuckyMoneyPrepareUI.this;
                        luckyMoneyPrepareUI4.J1 = null;
                        luckyMoneyPrepareUI4.K1 = new RedEnvSendWithEmoticonClickStruct();
                        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct22 = luckyMoneyPrepareUI4.K1;
                        redEnvSendWithEmoticonClickStruct22.f57017d = 5L;
                        redEnvSendWithEmoticonClickStruct22.k();
                    }
                }
            };
            j0Var.u();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$39 */
    class AnonymousClass39 implements Runnable {
        public AnonymousClass39() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.f137900m.setHintText(luckyMoneyPrepareUI.f137933x1);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$4 */
    class AnonymousClass4 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass4() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) throws Resources.NotFoundException {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            h23.j.a(luckyMoneyPrepareUI, luckyMoneyPrepareUI.F1);
            luckyMoneyPrepareUI.G1.dismiss();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$40 */
    /* loaded from: classes3.dex */
    class AnonymousClass40 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass40() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = LuckyMoneyPrepareUI.f137883x2;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            g0Var.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyPrepareUI.X6()), 9);
            Intent intent = new Intent();
            intent.setClass(luckyMoneyPrepareUI.getContext(), LuckyMoneyCanShareListUI.class);
            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(luckyMoneyPrepareUI2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$40", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            luckyMoneyPrepareUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(luckyMoneyPrepareUI2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$40", "onRealClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$41 */
    class AnonymousClass41 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: d */
        public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.k5 f137990d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass41(com.tencent.mm.plugin.luckymoney.model.k5 k5Var) {
            super(false);
            k5Var = k5Var;
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            com.tencent.mm.wallet_core.ui.r1.Y(LuckyMoneyPrepareUI.this.getContext(), k5Var.f136746o, false);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$42 */
    class AnonymousClass42 implements vj.w9 {
        public AnonymousClass42() {
        }

        @Override // vj.w9
        public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
            IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(iEmojiInfo.getMd5());
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.J1 = iEmojiInfoAa;
            luckyMoneyPrepareUI.l7(luckyMoneyPrepareUI.J1);
            onHide();
        }

        @Override // vj.w9
        public void onHide() throws Resources.NotFoundException {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            h23.j.a(luckyMoneyPrepareUI, luckyMoneyPrepareUI.F1);
            luckyMoneyPrepareUI.G1.dismiss();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$43 */
    /* loaded from: classes7.dex */
    class AnonymousClass43 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$43$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass43 anonymousClass43 = AnonymousClass43.this;
                View view = LuckyMoneyPrepareUI.this.f137925v;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LuckyMoneyPrepareUI.this.L6();
            }
        }

        public AnonymousClass43() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) throws ClassNotFoundException {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = LuckyMoneyPrepareUI.f137883x2;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            g0Var.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyPrepareUI.X6()), 6);
            com.tencent.mm.plugin.luckymoney.model.z4.o(luckyMoneyPrepareUI, 2, luckyMoneyPrepareUI.Z, luckyMoneyPrepareUI.f137935y0, true);
            luckyMoneyPrepareUI.f137925v.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.43.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass43 anonymousClass43 = AnonymousClass43.this;
                    View view2 = LuckyMoneyPrepareUI.this.f137925v;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    LuckyMoneyPrepareUI.this.L6();
                }
            }, 100L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$44 */
    /* loaded from: classes7.dex */
    class AnonymousClass44 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass44() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            View view2 = luckyMoneyPrepareUI.f137925v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$44", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$44", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyPrepareUI.L6();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$45 */
    /* loaded from: classes7.dex */
    class AnonymousClass45 extends com.tencent.mm.wallet_core.ui.z1 {

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$45$1 */
        class AnonymousClass1 implements Runnable {
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass45 anonymousClass45 = AnonymousClass45.this;
                View view = LuckyMoneyPrepareUI.this.f137925v;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LuckyMoneyPrepareUI.this.L6();
            }
        }

        public AnonymousClass45() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) throws ClassNotFoundException {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String str = LuckyMoneyPrepareUI.f137883x2;
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            g0Var.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyPrepareUI.X6()), 6);
            com.tencent.mm.plugin.luckymoney.model.z4.o(luckyMoneyPrepareUI, 2, luckyMoneyPrepareUI.Z, luckyMoneyPrepareUI.f137935y0, true);
            luckyMoneyPrepareUI.f137925v.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.45.1
                public AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass45 anonymousClass45 = AnonymousClass45.this;
                    View view2 = LuckyMoneyPrepareUI.this.f137925v;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    LuckyMoneyPrepareUI.this.L6();
                }
            }, 100L);
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$46 */
    /* loaded from: classes7.dex */
    class AnonymousClass46 extends com.tencent.mm.wallet_core.ui.z1 {
        public AnonymousClass46() {
        }

        @Override // com.tencent.mm.wallet_core.ui.z1
        public void onRealClick(View view) {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            View view2 = luckyMoneyPrepareUI.f137925v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$46", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$46", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyPrepareUI.L6();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$47 */
    class AnonymousClass47 implements View.OnFocusChangeListener {

        /* renamed from: d */
        public final /* synthetic */ WcPayKeyboard f137999d;

        /* renamed from: e */
        public final /* synthetic */ boolean f138000e;

        /* renamed from: f */
        public final /* synthetic */ EditText f138001f;

        /* renamed from: g */
        public final /* synthetic */ View.OnFocusChangeListener f138002g;

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$47$1 */
        class AnonymousClass1 implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ View f138004d;

            public AnonymousClass1(View view) {
                view = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass47 anonymousClass47 = AnonymousClass47.this;
                WcPayKeyboard wcPayKeyboard = wcPayKeyboard;
                ObjectAnimator objectAnimator = wcPayKeyboard.F;
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
                ObjectAnimator objectAnimator2 = wcPayKeyboard.G;
                if (objectAnimator2 != null) {
                    objectAnimator2.end();
                }
                WcPayKeyboard wcPayKeyboard2 = wcPayKeyboard;
                boolean zIsShown = wcPayKeyboard2.isShown();
                View view = view;
                if (!zIsShown && view.isShown()) {
                    wcPayKeyboard2.setIsOnlySupportInteger(z);
                    wcPayKeyboard2.u();
                }
                wcPayKeyboard2.setInputEditText(editText);
                ((InputMethodManager) LuckyMoneyPrepareUI.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$47$2 */
        class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                wcPayKeyboard.i();
            }
        }

        public AnonymousClass47(WcPayKeyboard wcPayKeyboard, boolean z16, EditText editText, View.OnFocusChangeListener onFocusChangeListener) {
            wcPayKeyboard = wcPayKeyboard;
            z = z16;
            editText = editText;
            onFocusChangeListener = onFocusChangeListener;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            if (z16) {
                boolean zEquals = "mAmountEt".equals(view.getTag());
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                if (zEquals) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 4, Integer.valueOf(luckyMoneyPrepareUI.f137887c2), Float.valueOf(luckyMoneyPrepareUI.f137886b2), luckyMoneyPrepareUI.f137894i.getEditText().getText(), luckyMoneyPrepareUI.f137892h.getEditText().getText());
                } else if ("mNumEt".equals(view.getTag())) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 5, Integer.valueOf(luckyMoneyPrepareUI.f137887c2), Float.valueOf(luckyMoneyPrepareUI.f137886b2), luckyMoneyPrepareUI.f137894i.getEditText().getText(), luckyMoneyPrepareUI.f137892h.getEditText().getText());
                }
                ((InputMethodManager) luckyMoneyPrepareUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.47.1

                    /* renamed from: d */
                    public final /* synthetic */ View f138004d;

                    public AnonymousClass1(View view2) {
                        view = view2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass47 anonymousClass47 = AnonymousClass47.this;
                        WcPayKeyboard wcPayKeyboard = wcPayKeyboard;
                        ObjectAnimator objectAnimator = wcPayKeyboard.F;
                        if (objectAnimator != null) {
                            objectAnimator.end();
                        }
                        ObjectAnimator objectAnimator2 = wcPayKeyboard.G;
                        if (objectAnimator2 != null) {
                            objectAnimator2.end();
                        }
                        WcPayKeyboard wcPayKeyboard2 = wcPayKeyboard;
                        boolean zIsShown = wcPayKeyboard2.isShown();
                        View view2 = view;
                        if (!zIsShown && view2.isShown()) {
                            wcPayKeyboard2.setIsOnlySupportInteger(z);
                            wcPayKeyboard2.u();
                        }
                        wcPayKeyboard2.setInputEditText(editText);
                        ((InputMethodManager) LuckyMoneyPrepareUI.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view2.getWindowToken(), 0);
                    }
                }, 300L);
            } else {
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.47.2
                    public AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        wcPayKeyboard.i();
                    }
                }, 200L);
            }
            View.OnFocusChangeListener onFocusChangeListener = onFocusChangeListener;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view2, z16);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$48 */
    /* loaded from: classes7.dex */
    class AnonymousClass48 implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ EditText f138007d;

        public AnonymousClass48(LuckyMoneyPrepareUI luckyMoneyPrepareUI, EditText editText) {
            editText = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            EditText editText = editText;
            if (editText.findFocus() == null) {
                editText.requestFocus();
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$49 */
    class AnonymousClass49 implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ WcPayKeyboard f138008d;

        /* renamed from: e */
        public final /* synthetic */ boolean f138009e;

        public AnonymousClass49(LuckyMoneyPrepareUI luckyMoneyPrepareUI, WcPayKeyboard wcPayKeyboard, boolean z16) {
            wcPayKeyboard = wcPayKeyboard;
            z = z16;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$49", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
            boolean z16 = z;
            WcPayKeyboard wcPayKeyboard = wcPayKeyboard;
            wcPayKeyboard.setIsOnlySupportInteger(z16);
            wcPayKeyboard.u();
            ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$49", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$5 */
    class AnonymousClass5 implements a {
        public AnonymousClass5() {
        }

        @Override // com.tencent.mm.plugin.luckymoney.ui.a
        public void a() throws Resources.NotFoundException {
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            h23.j.a(luckyMoneyPrepareUI, luckyMoneyPrepareUI.F1);
            luckyMoneyPrepareUI.G1.dismiss();
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$50 */
    class AnonymousClass50 implements a65.a {

        /* renamed from: a */
        public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.f f138011a;

        public AnonymousClass50(com.tencent.mm.plugin.luckymoney.model.f fVar) {
            fVar = fVar;
        }

        @Override // a65.a
        public Object call(Object obj) {
            com.tencent.mm.protobuf.f fVar;
            com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) obj;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cerrType\uff1a%s\uff0ccgiBack.errCode\uff1a%s", Integer.valueOf(fVar2.f66520a), Integer.valueOf(fVar2.f66521b));
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            if (luckyMoneyPrepareUI.isFinishing() || luckyMoneyPrepareUI.isDestroyed() || (fVar = fVar2.f66523d) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cisFinishing() || isDestroyed() || cgiBack.resp == null", null);
                return Boolean.TRUE;
            }
            if (fVar2.f66520a != 0 || fVar2.f66521b != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack, failed", null);
                return Boolean.TRUE;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack, resp.cover_info_buff_base64: %s", ((x63) fVar).f414054d);
            ha5 ha5VarDa = ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).da(((x63) fVar2.f66523d).f414054d);
            if (ha5VarDa == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack, coverInfoDetailCgi is null", null);
                return Boolean.TRUE;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(luckyMoneyPrepareUI.f137917s1)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cmMsgXml is null", null);
                return Boolean.TRUE;
            }
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(luckyMoneyPrepareUI.f137917s1, "msg", null);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cvalues is null", null);
                return Boolean.TRUE;
            }
            String str = (String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid");
            com.tencent.mm.plugin.luckymoney.model.f fVar3 = fVar;
            String str2 = fVar3.f136601m;
            String str3 = luckyMoneyPrepareUI.f137938z1;
            String str4 = ha5VarDa.f400676p;
            String str5 = fVar3.f136602n;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0c order_xml paymsgid\uff1a %s\uff0ccgi_sendid : %s , order_sendid: %s , cgi_xml packet_id : %s , cgi_pakcetid: %s", str, str2, str3, str4, str5);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                String str6 = fVar3.f136601m;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str6) && !com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    if (str.equals(luckyMoneyPrepareUI.f137938z1) && str6.equals(luckyMoneyPrepareUI.f137938z1) && str5.equals(ha5VarDa.f400676p)) {
                        luckyMoneyPrepareUI.f137917s1 = ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).ob(luckyMoneyPrepareUI.f137917s1, "<coverinfo>", "</coverinfo>", rn0.q.g(((x63) fVar2.f66523d).f414054d));
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31063, str, 1, 5);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cpakcetid or send_id not match", null);
                    }
                    return Boolean.TRUE;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[doCheckUpdateCoverInfoDetail] cgiBack\uff0cUtil.isNullOrNil(payMsgid) || Util.isNullOrNil(cgi.getMSendId()) || Util.isNullOrNil(cgi.getMPacketId())", null);
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$6 */
    class AnonymousClass6 implements View.OnFocusChangeListener {
        public AnonymousClass6(LuckyMoneyPrepareUI luckyMoneyPrepareUI) {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            if (z16) {
                i13.k.f266230a.a(6);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$7 */
    class AnonymousClass7 extends com.tencent.mm.ui.sb {
        public AnonymousClass7() {
        }

        @Override // com.tencent.mm.ui.sb
        public void a(View view) {
            i13.k.f266230a.a(9);
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
            luckyMoneyPrepareUI.K1 = redEnvSendWithEmoticonClickStruct;
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct2 = luckyMoneyPrepareUI.K1;
            redEnvSendWithEmoticonClickStruct2.f57017d = 6L;
            redEnvSendWithEmoticonClickStruct2.k();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(25925, 8, Integer.valueOf(luckyMoneyPrepareUI.f137887c2), Float.valueOf(luckyMoneyPrepareUI.f137886b2), luckyMoneyPrepareUI.f137894i.getEditText().getText(), luckyMoneyPrepareUI.f137892h.getEditText().getText());
            if (!((mq4.p) bv4.n0.c(mq4.p.class)).canOpenKindaCashier(luckyMoneyPrepareUI)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyPrepareUI", "can not request hb while authen", null);
                g0Var.y(965, 55);
                return;
            }
            z5 z5Var = luckyMoneyPrepareUI.Y;
            if ((z5Var.f139085b || z5Var.b()) ? false : true) {
                luckyMoneyPrepareUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "doPrePareBtnClick()", null);
                luckyMoneyPrepareUI.V6(0);
            }
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$8 */
    class AnonymousClass8 implements com.tencent.mm.sdk.platformtools.d4 {
        public AnonymousClass8() {
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0032  */
        @Override // com.tencent.mm.sdk.platformtools.d4
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTimerExpired() {
            /*
                r8 = this;
                com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI r0 = com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.this
                com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMoneyInputView r1 = r0.f137894i
                int r1 = r1.c()
                r2 = 3
                r3 = 0
                if (r1 == r2) goto L32
                com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNumInputView r1 = r0.f137892h
                int r1 = r1.c()
                if (r1 == r2) goto L32
                com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNumInputView r1 = r0.f137892h
                int r1 = r1.getInput()
                com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMoneyInputView r5 = r0.f137894i
                double r5 = r5.getInput()
                int r7 = r0.Z
                if (r7 != 0) goto L28
                double r1 = (double) r1
                double r5 = r5 * r1
                goto L33
            L28:
                if (r7 != r2) goto L33
                java.lang.String r1 = r0.E1
                boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
                if (r1 == 0) goto L33
            L32:
                r5 = r3
            L33:
                int r1 = r0.f137908p1
                boolean r1 = com.tencent.mm.plugin.luckymoney.model.z4.r(r1)
                if (r1 == 0) goto L40
                com.tencent.mm.plugin.luckymoney.model.x0 r1 = r0.f137911q1
                double r1 = r1.A
                goto L44
            L40:
                com.tencent.mm.plugin.luckymoney.model.x0 r1 = r0.f137911q1
                double r1 = r1.f136957e
            L44:
                int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r3 == 0) goto L60
                int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                if (r1 > 0) goto L60
                com.tencent.mm.plugin.luckymoney.ui.z5 r1 = r0.Y
                boolean r1 = r1.c()
                if (r1 == 0) goto L55
                goto L60
            L55:
                android.widget.Button r1 = r0.f137904o
                r2 = 1
                r1.setClickable(r2)
                android.widget.Button r1 = r0.f137904o
                r1.setEnabled(r2)
            L60:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "onTimeExpired & check: amount="
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r2 = ", hasErr="
                r1.append(r2)
                com.tencent.mm.plugin.luckymoney.ui.z5 r2 = r0.Y
                boolean r2 = r2.c()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r2 = 0
                java.lang.String r3 = "MicroMsg.LuckyMoneyPrepareUI"
                com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
                com.tencent.mm.sdk.platformtools.e4 r0 = r0.f137923u1
                r0.e()
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.AnonymousClass8.onTimerExpired():boolean");
        }
    }

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$9 */
    class AnonymousClass9 implements View.OnTouchListener {
        public AnonymousClass9() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            arrayList.add(motionEvent);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
            if (motionEvent.getAction() == 0) {
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                luckyMoneyPrepareUI.hideTenpayKB();
                luckyMoneyPrepareUI.hideVKB();
                luckyMoneyPrepareUI.Z1.i();
            }
            ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class LuckyMoneyPrepareUIAccessibilityConfig extends MMBaseAccessibilityConfig {

        /* renamed from: d */
        public static final /* synthetic */ int f138016d = 0;

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$LuckyMoneyPrepareUIAccessibilityConfig$1 */
        class AnonymousClass1 implements di5.l {
            public AnonymousClass1(LuckyMoneyPrepareUIAccessibilityConfig luckyMoneyPrepareUIAccessibilityConfig) {
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                View view = (View) obj;
                TextView textView = (TextView) view.findViewById(R.id.j1h);
                TextView textView2 = (TextView) view.findViewById(R.id.j1i);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(textView.getText());
                sb6.append(textView2.getText());
                return sb6.toString();
            }
        }

        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$LuckyMoneyPrepareUIAccessibilityConfig$2 */
        class AnonymousClass2 implements di5.l {
            public AnonymousClass2(LuckyMoneyPrepareUIAccessibilityConfig luckyMoneyPrepareUIAccessibilityConfig) {
            }

            @Override // di5.l
            public Object invoke(Object obj) {
                View view = (View) obj;
                TextView textView = (TextView) view.findViewById(R.id.j1a);
                TextView textView2 = (TextView) view.findViewById(R.id.j1b);
                TextView textView3 = (TextView) view.findViewById(R.id.j1_);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(textView.getText());
                sb6.append(textView2.getText());
                sb6.append(textView3.getText());
                return sb6.toString();
            }
        }

        public LuckyMoneyPrepareUIAccessibilityConfig(AppCompatActivity appCompatActivity) {
            super(appCompatActivity);
        }

        @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig
        public void initConfig() {
            MMBaseAccessibilityConfig.ConfigHelper configHelperRoot = root(R.id.j5i);
            configHelperRoot.disable(R.id.j5b);
            configHelperRoot.disable(R.id.j6v);
            configHelperRoot.disable(R.id.j6w);
            configHelperRoot.disable(R.id.j2e);
            ViewSetter viewSetterDesc = configHelperRoot.view(R.id.j2j).desc(R.id.j2k);
            ViewType viewType = ViewType.Button;
            viewSetterDesc.type(viewType);
            view(R.id.j1d, R.id.j1d).desc(new LuckyMoneyPrepareUI$LuckyMoneyPrepareUIAccessibilityConfig$$a());
            MMBaseAccessibilityConfig.ConfigHelper configHelperRoot2 = root(R.id.j7e);
            configHelperRoot2.view(R.id.j6y).disable();
            configHelperRoot2.view(R.id.j0p).desc(R.string.gj7).type(viewType);
            configHelperRoot.view(R.id.j1g).desc(new di5.l(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.LuckyMoneyPrepareUIAccessibilityConfig.1
                public AnonymousClass1(LuckyMoneyPrepareUIAccessibilityConfig this) {
                }

                @Override // di5.l
                public Object invoke(Object obj) {
                    View view = (View) obj;
                    TextView textView = (TextView) view.findViewById(R.id.j1h);
                    TextView textView2 = (TextView) view.findViewById(R.id.j1i);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(textView.getText());
                    sb6.append(textView2.getText());
                    return sb6.toString();
                }
            }).type(viewType);
            configHelperRoot.view(R.id.j13).desc(new di5.l(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.LuckyMoneyPrepareUIAccessibilityConfig.2
                public AnonymousClass2(LuckyMoneyPrepareUIAccessibilityConfig this) {
                }

                @Override // di5.l
                public Object invoke(Object obj) {
                    View view = (View) obj;
                    TextView textView = (TextView) view.findViewById(R.id.j1a);
                    TextView textView2 = (TextView) view.findViewById(R.id.j1b);
                    TextView textView3 = (TextView) view.findViewById(R.id.j1_);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(textView.getText());
                    sb6.append(textView2.getText());
                    sb6.append(textView3.getText());
                    return sb6.toString();
                }
            }).type(viewType);
        }

        @Override // com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig, com.tencent.mm.ui.component.UIComponent, d05.g
        public void onResume() {
            super.onResume();
        }
    }

    public LuckyMoneyPrepareUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f137896j2 = new IListener<PayLoopInterruptEvent>(b0Var) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 1264607315;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (1 != ((PayLoopInterruptEvent) iEvent).f51958g.f212829a) {
                    return false;
                }
                LuckyMoneyPrepareUI.this.finish();
                return false;
            }
        };
        this.f137897k2 = new AnonymousClass2(b0Var2);
        this.f137915r2 = false;
        this.f137918s2 = false;
        this.f137921t2 = false;
        this.f137924u2 = false;
        this.f137927v2 = new IListener<Show261AlertEvent>(b0Var2) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.31

            /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$31$1 */
            class AnonymousClass1 implements DialogInterface.OnClickListener {

                /* renamed from: d */
                public final /* synthetic */ rf4.a f137973d;

                public AnonymousClass1(rf4.a aVar2) {
                    aVar = aVar2;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    rf4.a aVar2 = aVar;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "goto h5: %s", aVar2.f344969d);
                    AnonymousClass31 anonymousClass31 = AnonymousClass31.this;
                    com.tencent.mm.wallet_core.ui.r1.Y(LuckyMoneyPrepareUI.this.getContext(), aVar2.f344969d, false);
                    LuckyMoneyPrepareUI.this.f137924u2 = false;
                }
            }

            /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$31$2 */
            class AnonymousClass2 implements DialogInterface.OnClickListener {
                public AnonymousClass2() {
                }

                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i16) {
                    LuckyMoneyPrepareUI.this.f137924u2 = false;
                }
            }

            public AnonymousClass31(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -2016047906;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                Show261AlertEvent show261AlertEvent = (Show261AlertEvent) iEvent;
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                Dialog dialog = luckyMoneyPrepareUI.f137916s;
                if (dialog != null && dialog.isShowing()) {
                    luckyMoneyPrepareUI.f137916s.dismiss();
                }
                rf4.a aVar2 = show261AlertEvent.f52123g.f213875a;
                if (aVar2 == null || !aVar2.a()) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "show 261 alert item", null);
                luckyMoneyPrepareUI.f137924u2 = true;
                tw4.e1.z(luckyMoneyPrepareUI.getContext(), aVar2.f344966a, "", aVar2.f344968c, aVar2.f344967b, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.31.1

                    /* renamed from: d */
                    public final /* synthetic */ rf4.a f137973d;

                    public AnonymousClass1(rf4.a aVar22) {
                        aVar = aVar22;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i16) {
                        rf4.a aVar22 = aVar;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "goto h5: %s", aVar22.f344969d);
                        AnonymousClass31 anonymousClass31 = AnonymousClass31.this;
                        com.tencent.mm.wallet_core.ui.r1.Y(LuckyMoneyPrepareUI.this.getContext(), aVar22.f344969d, false);
                        LuckyMoneyPrepareUI.this.f137924u2 = false;
                    }
                }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.31.2
                    public AnonymousClass2() {
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i16) {
                        LuckyMoneyPrepareUI.this.f137924u2 = false;
                    }
                });
                return false;
            }
        };
        this.f137930w2 = 0;
    }

    public static void M6(LuckyMoneyPrepareUI luckyMoneyPrepareUI, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[openLocalEnvelopeLayout]  mHasSource: %s", Integer.valueOf(luckyMoneyPrepareUI.P1));
        Dialog dialogF = com.tencent.mm.plugin.luckymoney.model.z4.F(luckyMoneyPrepareUI.getContext(), false);
        com.tencent.mm.plugin.luckymoney.model.j0 j0VarG = com.tencent.mm.plugin.luckymoney.model.j0.g();
        j0VarG.f200528c = new com.tencent.mm.plugin.luckymoney.model.h("", 1);
        j0VarG.c(new com.tencent.mm.wallet_core.model.d() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.20

            /* renamed from: a */
            public final /* synthetic */ Dialog f137960a;

            /* renamed from: b */
            public final /* synthetic */ boolean f137961b;

            public AnonymousClass20(Dialog dialogF2, boolean z162) {
                dialog = dialogF2;
                z = z162;
            }

            @Override // com.tencent.mm.wallet_core.model.d
            public /* bridge */ /* synthetic */ void a(Object obj) {
            }

            @Override // com.tencent.mm.wallet_core.model.d
            public void b(Object obj, int i16, int i17) {
                le3 le3Var = (le3) obj;
                Dialog dialog = dialog;
                if (dialog != null && dialog.isShowing()) {
                    dialog.dismiss();
                }
                LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                if (le3Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[openLocalEnvelopeLayout] netCallback failed", null);
                    com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyPrepareUI2.getContext(), "");
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[openLocalEnvelopeLayout] netCallback retcode: %s", Integer.valueOf(le3Var.f403999d));
                if (le3Var.f403999d != 0) {
                    com.tencent.mm.wallet_core.ui.r1.N(le3Var.f404000e);
                    return;
                }
                try {
                    LuckyMoneyPrepareUI.N6(luckyMoneyPrepareUI2, le3Var.toByteArray(), true, z);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuckyMoneyPrepareUI", e16, "", new Object[0]);
                }
                luckyMoneyPrepareUI2.M.setVisibility(8);
                ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                ke0.a.g().j(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_STRING_SYNC, com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_FIRST_NEW_FLAG_HOME_STRING_SYNC);
            }
        }, true);
    }

    public static void N6(LuckyMoneyPrepareUI luckyMoneyPrepareUI, byte[] bArr, boolean z16, boolean z17) throws ClassNotFoundException {
        luckyMoneyPrepareUI.I = true;
        Intent intent = new Intent(luckyMoneyPrepareUI.getContext(), (Class<?>) LuckyMoneyPickEnvelopeUI.class);
        if (bArr != null && bArr.length > 0) {
            intent.putExtra("key_has_resp", true);
        }
        intent.putExtra("key_session_id", luckyMoneyPrepareUI.S1);
        intent.putExtra("key_has_source", z16);
        intent.putExtra("key_has_reddot", z17);
        intent.putExtra("key_exchange_title", luckyMoneyPrepareUI.Q1);
        intent.putExtra("key_exchange_url", luckyMoneyPrepareUI.R1);
        luckyMoneyPrepareUI.startActivityForResult(intent, 5);
    }

    public static void O6(LuckyMoneyPrepareUI luckyMoneyPrepareUI) {
        luckyMoneyPrepareUI.getClass();
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        luckyMoneyPrepareUI.K1 = redEnvSendWithEmoticonClickStruct;
        redEnvSendWithEmoticonClickStruct.f57017d = 3L;
        redEnvSendWithEmoticonClickStruct.k();
        luckyMoneyPrepareUI.hideTenpayKB();
        luckyMoneyPrepareUI.hideVKB();
        luckyMoneyPrepareUI.G1.show();
        int i16 = ChatFooterPanel.f179466e;
        int i17 = luckyMoneyPrepareUI.M1;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 1) {
            luckyMoneyPrepareUI.F1.setHBScene(5);
        } else {
            luckyMoneyPrepareUI.F1.setHBScene(2);
        }
        h23.j.c(luckyMoneyPrepareUI.f137900m.getInput(), luckyMoneyPrepareUI.H1, luckyMoneyPrepareUI.F1, 0, new vj.w9() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.42
            public AnonymousClass42() {
            }

            @Override // vj.w9
            public void a(IEmojiInfo iEmojiInfo) throws Resources.NotFoundException {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
                IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(iEmojiInfo.getMd5());
                LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                luckyMoneyPrepareUI2.J1 = iEmojiInfoAa;
                luckyMoneyPrepareUI2.l7(luckyMoneyPrepareUI2.J1);
                onHide();
            }

            @Override // vj.w9
            public void onHide() throws Resources.NotFoundException {
                LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                h23.j.a(luckyMoneyPrepareUI2, luckyMoneyPrepareUI2.F1);
                luckyMoneyPrepareUI2.G1.dismiss();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x0026 A[PHI: r8
  0x0026: PHI (r8v6 double) = (r8v2 double), (r8v7 double) binds: [B:175:0x0056, B:164:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.plugin.luckymoney.ui.nj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void E4(boolean r19, int r20) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.E4(boolean, int):void");
    }

    public final boolean P6() {
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137911q1;
        return (x0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var.f136968s)) ? false : true;
    }

    public void Q6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[dismissDialogAfterCgi]", null);
        Dialog dialog = this.f137919t;
        if (dialog != null && dialog.isShowing()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[dismissDialogAfterCgi] dismiss coperationTipDialog", null);
            this.f137919t.dismiss();
        }
        Dialog dialog2 = this.f137922u;
        if (dialog2 == null || !dialog2.isShowing()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[dismissDialogAfterCgi] dismiss coperationTipDialogNoTransparent", null);
        this.f137922u.dismiss();
    }

    public final void R6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "do business callback", null);
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.h5(this.f137938z1, str, this.A1), false);
        } else {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.g5(this.f137938z1, str, this.A1), false);
        }
    }

    public final void S6() {
        Dialog dialog = this.f137916s;
        if (dialog != null) {
            dialog.show();
            return;
        }
        Dialog dialogH = com.tencent.mm.wallet_core.ui.b2.h(getContext(), true, new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.16
            public AnonymousClass16() {
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                Dialog dialog2 = luckyMoneyPrepareUI.f137916s;
                if (dialog2 != null && dialog2.isShowing()) {
                    luckyMoneyPrepareUI.f137916s.dismiss();
                }
                if (luckyMoneyPrepareUI.getContentView().getVisibility() == 8 || luckyMoneyPrepareUI.getContentView().getVisibility() == 4) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "usr cancel, & visibility not visiable, so finish", null);
                    luckyMoneyPrepareUI.finish();
                }
                luckyMoneyPrepareUI.forceCancel();
            }
        });
        this.f137916s = dialogH;
        dialogH.setCancelable(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T6(boolean r9) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.T6(boolean):void");
    }

    public final void U6(int i16, Intent intent) {
        com.tencent.mm.plugin.luckymoney.model.q5 q5Var;
        String stringExtra = getIntent().getStringExtra("key_username");
        String strS = nt0.w1.s();
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "onActivityResult() resultCode == RESULT_OK", null);
            this.f137930w2 = 1;
            String str = this.f137938z1;
            String str2 = this.C1;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str, str2, 1, strS, stringExtra == null ? "" : stringExtra);
        } else {
            if (intent != null) {
                this.f137930w2 = intent.getIntExtra("key_pay_reslut_type", 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "doNetSceneLuckyMoneyReport() data == null", null);
                this.f137930w2 = 3;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "onActivityResult() resultCode != RESULT_OK  payType:%s", Integer.valueOf(this.f137930w2));
            String str3 = this.f137938z1;
            String str4 = this.C1;
            int i17 = this.f137930w2;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str3, str4, i17, strS, stringExtra == null ? "" : stringExtra);
        }
        rg0.j1.n().f345592b.g(q5Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V6(int r26) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.V6(int):void");
    }

    public final void W6(int i16, String str, int i17, long j16, long j17, String str2) {
        String md52;
        int type;
        IEmojiInfo iEmojiInfo = this.J1;
        if (iEmojiInfo != null) {
            md52 = iEmojiInfo.getMd5();
            type = this.J1.getType();
        } else {
            md52 = "";
            type = 0;
        }
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137914r1;
        String str3 = mVar != null ? mVar.f136782b : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "currency is RMB. userConfirmJump:%s\uff0clastPayResult:%s\uff0clastSendId:%s\uff0cmUniqueId:%s", Integer.valueOf(i16), Integer.valueOf(this.f137930w2), this.f137938z1, this.C1);
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doRMBPrePareBtnClick] type: union", null);
            doSceneProgress((!this.f137898l1 || com.tencent.mm.sdk.platformtools.x8.K0(str)) ? new com.tencent.mm.plugin.luckymoney.model.v5(i17, j16, j17, this.Z, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), null, null, nt0.w1.s(), nt0.w1.m(), this.f137907p0, str3, this.C1, i16, this.f137930w2, this.f137938z1, md52, type) : new com.tencent.mm.plugin.luckymoney.model.v5(i17, j16, j17, this.Z, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), str, com.tencent.mm.plugin.luckymoney.model.z4.m(str), nt0.w1.s(), nt0.w1.m(), this.f137907p0, str3, this.C1, i16, this.f137930w2, this.f137938z1, md52, type), false);
        } else if (this.f137908p1 == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doRMBPrePareBtnClick] type: live", null);
            doSceneProgress(new a23.c(i17, j16, j17, this.Z, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), str, com.tencent.mm.plugin.luckymoney.model.z4.m(str), nt0.w1.s(), nt0.w1.m(), this.f137907p0, str3, this.C1, i16, this.f137930w2, this.f137938z1, md52, type, this.E1, getIntent().getStringExtra("key_live_id"), getIntent().getStringExtra("key_live_attach"), getIntent().getIntExtra("key_live_anchor_type", 0)), false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doRMBPrePareBtnClick] type: normal", null);
            doSceneProgress((!this.f137898l1 || com.tencent.mm.sdk.platformtools.x8.K0(str)) ? new com.tencent.mm.plugin.luckymoney.model.u5(i17, j16, j17, this.Z, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), null, null, nt0.w1.s(), nt0.w1.m(), this.f137907p0, str3, this.C1, i16, this.f137930w2, this.f137938z1, md52, type, this.E1) : new com.tencent.mm.plugin.luckymoney.model.u5(i17, j16, j17, this.Z, str2, com.tencent.mm.plugin.luckymoney.model.z4.l(), str, com.tencent.mm.plugin.luckymoney.model.z4.m(str), nt0.w1.s(), nt0.w1.m(), this.f137907p0, str3, this.C1, i16, this.f137930w2, this.f137938z1, md52, type, this.E1), false);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doRMBPrePareBtnClick] do not has showSourceMac", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[doRMBPrePareBtnClick] has showSourceMac", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 11);
        }
        S6();
    }

    public final int X6() {
        if (this.f137898l1) {
            return getIntent().getIntExtra("key_chatroom_num", 0) > 0 ? 2 : 1;
        }
        return 3;
    }

    public ja5 Y6() {
        if (this.f137889e2 == null) {
            this.f137889e2 = com.tencent.mm.plugin.luckymoney.model.z4.n();
        }
        return this.f137889e2;
    }

    public final void Z6() {
        com.tencent.mm.plugin.luckymoney.model.m0 m0Var;
        if (this.f137926v1 == 1) {
            addIconOptionMenu(0, R.string.w_, R.raw.icons_outlined_more, new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.17
                public AnonymousClass17() {
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    String str = LuckyMoneyPrepareUI.f137883x2;
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                    luckyMoneyPrepareUI.getClass();
                    y45.j0 j0Var = new y45.j0(luckyMoneyPrepareUI, 1, false);
                    j0Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.25
                        public AnonymousClass25() {
                        }

                        @Override // tw4.o4
                        public void onCreateMMMenu(tw4.g4 g4Var) {
                            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                            g4Var.add(0, 0, 0, luckyMoneyPrepareUI2.getString(R.string.gjn));
                            g4Var.add(0, 1, 0, luckyMoneyPrepareUI2.getString(R.string.kmx));
                        }
                    };
                    j0Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.26
                        public AnonymousClass26() {
                        }

                        @Override // tw4.t4
                        public void onMMMenuItemSelected(MenuItem menuItem2, int i16) {
                            LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                            if (i16 == 0) {
                                Intent intent = new Intent();
                                intent.setClass(luckyMoneyPrepareUI2.getContext(), LuckyMoneyMyRecordUI.class);
                                intent.putExtra("key_username", luckyMoneyPrepareUI2.getIntent().getStringExtra("key_username"));
                                intent.putExtra("key_type", 2);
                                LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = LuckyMoneyPrepareUI.this;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(intent);
                                Collections.reverse(arrayList);
                                ie0.a.d(luckyMoneyPrepareUI3, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$26", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                luckyMoneyPrepareUI3.startActivity((Intent) arrayList.get(0));
                                ie0.a.f(luckyMoneyPrepareUI3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$26", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                                return;
                            }
                            if (i16 == 1) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15511, Integer.valueOf(luckyMoneyPrepareUI2.f137926v1), 1);
                                if (luckyMoneyPrepareUI2.f137926v1 == 1) {
                                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), LuckyMoneyPrepareUI.f137883x2, false);
                                    return;
                                }
                                Object[] objArr = new Object[1];
                                com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyPrepareUI2.f137911q1;
                                objArr[0] = x0Var != null ? x0Var.f136967r : "";
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "show qa foreign, config url: %s", objArr);
                                com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = luckyMoneyPrepareUI2.f137911q1;
                                if (x0Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var2.f136967r)) {
                                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), "https://hkwallet.moneydata.hk/hybrid/www/weixin/hongbao_hk_v2/zh_hk/faq.shtml", false);
                                } else {
                                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI2.getContext(), luckyMoneyPrepareUI2.f137911q1.f136967r, false);
                                }
                            }
                        }
                    };
                    j0Var.u();
                    return true;
                }
            });
        } else {
            addIconOptionMenu(0, R.string.kmx, R.drawable.ama, new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.18
                public AnonymousClass18() {
                }

                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                    com.tencent.mm.plugin.luckymoney.model.x0 x0Var = luckyMoneyPrepareUI.f137911q1;
                    if (x0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var.f136967r)) {
                        com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI.getContext(), "https://hkwallet.moneydata.hk/hybrid/www/weixin/hongbao_hk_v2/zh_hk/faq.shtml", false);
                        return true;
                    }
                    com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI.getContext(), luckyMoneyPrepareUI.f137911q1.f136967r, false);
                    return true;
                }
            });
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[initCustomEnvelopeEntranceView] showCount: %s", Integer.valueOf(((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_CUSTOM_ENVELOPE_ENTRANCE_INT_SYNC, 0)).intValue()));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((yn) d05.z.f207384a.a(activity).a(yn.class)).C3()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[initCustomEnvelopeEntranceView] use cover_jumpactionV2", null);
            m0Var = this.f137911q1.B;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[initCustomEnvelopeEntranceView] use cover_jumpactionV1", null);
            m0Var = this.f137911q1.f136972w;
        }
        if (this.f137911q1 == null || m0Var == null || this.f137908p1 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[initCustomEnvelopeEntranceView] not show", null);
            this.U.setVisibility(8);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(m0Var.f136786e)) {
            this.U.setVisibility(8);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18890, 11, Integer.valueOf(f7()), this.S1, h7(), e7(), g7());
        this.W.setText(m0Var.f136786e);
        int iB = is4.a.B(getContext()) - is4.a.b(getContext(), 70);
        if (iB > 0) {
            this.W.setMaxWidth(iB);
        }
        this.U.setVisibility(0);
        this.X1 = true;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(m0Var.f136787f)) {
            wu0.f fVar = new wu0.f();
            fVar.f417286g = j13.m.ma().Ca();
            fVar.f417281b = true;
            fVar.f417299t = false;
            fVar.f417280a = true;
            fVar.f417294o = R.raw.icons_filled_red_envelope;
            vu0.a.b().h(m0Var.f136787f, this.V, fVar.a());
        }
        this.U.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.11

            /* renamed from: d */
            public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.m0 f137944d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(com.tencent.mm.plugin.luckymoney.model.m0 m0Var2) {
                super(false);
                m0Var = m0Var2;
            }

            @Override // com.tencent.mm.wallet_core.ui.z1
            public void onRealClick(View view) {
                com.tencent.mm.plugin.luckymoney.model.m0 m0Var2 = m0Var;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "jump to action type: %s", Integer.valueOf(m0Var2.f136788g));
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                String str = LuckyMoneyPrepareUI.f137883x2;
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                g0Var.c(18890, 12, Integer.valueOf(luckyMoneyPrepareUI.f7()), luckyMoneyPrepareUI.S1, luckyMoneyPrepareUI.h7(), luckyMoneyPrepareUI.e7(), luckyMoneyPrepareUI.g7());
                switch (m0Var2.f136788g) {
                    case 1:
                        com.tencent.mm.wallet_core.ui.r1.Y(luckyMoneyPrepareUI.getContext(), m0Var2.f136789h, false);
                        break;
                    case 2:
                        com.tencent.mm.wallet_core.ui.r1.c0(luckyMoneyPrepareUI.getContext(), m0Var2.f136790i);
                        break;
                    case 3:
                        com.tencent.mm.wallet_core.ui.r1.d0(m0Var2.f136790i, m0Var2.f136789h, 0, 1100);
                        break;
                    case 4:
                        Intent intent = new Intent();
                        intent.putExtra("finder_username", m0Var2.f136790i);
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        b32.a1.f11528a.t(luckyMoneyPrepareUI.getContext(), intent);
                        break;
                    case 5:
                    case 6:
                        String str2 = m0Var2.f136790i;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                            vj.c0 c0Var = new vj.c0(str2);
                            c0Var.f383223f = 21;
                            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
                            if (p6Var != null) {
                                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(luckyMoneyPrepareUI.getContext(), c0Var);
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "emoticon liteapp service not found", null);
                                break;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "emoticon liteapp service not found", null);
                            break;
                        }
                }
            }
        });
    }

    public final boolean a7() {
        return this.f137898l1 && getIntent().getIntExtra("key_chatroom_num", 0) > 0;
    }

    public boolean b7() {
        em3 em3Var;
        fm3 fm3Var;
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137914r1;
        return (mVar == null || (em3Var = mVar.f136781a) == null || (fm3Var = em3Var.f398299g) == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399167d)) ? false : true;
    }

    public void c7(int i16, Intent intent) {
        em3 em3Var;
        em3 em3Var2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onResultPay] call back pay result", null);
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137914r1;
        if (mVar != null && (em3Var2 = mVar.f136781a) != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(22296, em3Var2.f398298f);
        }
        if (intent != null && intent.hasExtra("key_realname_guide_helper")) {
            this.f137936y1 = (RealnameGuideHelper) intent.getParcelableExtra("key_realname_guide_helper");
        }
        if (i16 != -1) {
            U6(i16, intent);
            return;
        }
        String str = "";
        R6(intent != null ? intent.getStringExtra("key_trans_id") : "");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(11701, 4, 0, 0, Integer.valueOf(X6()), 5);
        String stringExtra = getIntent().getStringExtra("key_username");
        if ((!this.f137898l1 || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) && this.f137908p1 != 3) {
            K6();
            View viewFindViewById = findViewById(R.id.j5h);
            View view = this.f137925v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onResultPay", "(ILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onResultPay", "(ILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.luckymoney.model.z4.B(viewFindViewById, null);
            this.f137906p.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.45

                /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$45$1 */
                class AnonymousClass1 implements Runnable {
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass45 anonymousClass45 = AnonymousClass45.this;
                        View view2 = LuckyMoneyPrepareUI.this.f137925v;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        LuckyMoneyPrepareUI.this.L6();
                    }
                }

                public AnonymousClass45() {
                }

                @Override // com.tencent.mm.wallet_core.ui.z1
                public void onRealClick(View view2) throws ClassNotFoundException {
                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    String str2 = LuckyMoneyPrepareUI.f137883x2;
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                    g0Var2.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyPrepareUI.X6()), 6);
                    com.tencent.mm.plugin.luckymoney.model.z4.o(luckyMoneyPrepareUI, 2, luckyMoneyPrepareUI.Z, luckyMoneyPrepareUI.f137935y0, true);
                    luckyMoneyPrepareUI.f137925v.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.45.1
                        public AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass45 anonymousClass45 = AnonymousClass45.this;
                            View view22 = LuckyMoneyPrepareUI.this.f137925v;
                            ArrayList arrayList2 = new ArrayList();
                            ThreadLocal threadLocal2 = je0.c.f279565a;
                            arrayList2.add(8);
                            Collections.reverse(arrayList2);
                            ie0.a.d(view22, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view22.setVisibility(((Integer) arrayList2.get(0)).intValue());
                            ie0.a.f(view22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$45$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            LuckyMoneyPrepareUI.this.L6();
                        }
                    }, 100L);
                }
            });
            ((ImageView) findViewById(R.id.j59)).setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.46
                public AnonymousClass46() {
                }

                @Override // com.tencent.mm.wallet_core.ui.z1
                public void onRealClick(View view2) {
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                    View view22 = luckyMoneyPrepareUI.f137925v;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view22, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$46", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view22.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$46", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    luckyMoneyPrepareUI.L6();
                }
            });
            U6(i16, intent);
            return;
        }
        tw4.e1.S(this, getString(R.string.fw6));
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(this.f137917s1, "msg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "luckymoneyPrepareUI onActivityResult values is null", null);
            finish();
            return;
        }
        String str2 = (String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid");
        if (j13.m.ma().ya().a(str2)) {
            g0Var.c(31063, str2, 1, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onResultPay] need insert a local msg for luckymoney", null);
            if (!com.tencent.mm.plugin.luckymoney.model.z4.C(this.f137917s1, stringExtra, 1)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[onResultPay] LuckyMoneyUtil.sendLocalMsg fail!", null);
                j13.m.ma().ya().b(str2);
                g0Var.c(31063, str2, 1, 2);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[onResultPay] do not need insert a local msg for luckymoney, new xml has insert", null);
        }
        U6(i16, intent);
        f23.e eVar = new f23.e();
        eVar.field_send_id = str2;
        if (!j13.m.ma().sa().get(eVar, new String[0])) {
            eVar.field_open_count = 0;
            j13.m.ma().sa().insert(eVar);
        }
        if (a7()) {
            j13.m.f276047q = this.Z;
        }
        if (this.V1) {
            if (this.W1) {
                g0Var.c(22237, 4);
            } else if (this.Z != 1) {
                g0Var.c(22237, 3);
            }
        }
        RedEnvSendWithEmoticonDataStruct redEnvSendWithEmoticonDataStruct = new RedEnvSendWithEmoticonDataStruct();
        this.L1 = redEnvSendWithEmoticonDataStruct;
        redEnvSendWithEmoticonDataStruct.f57018d = this.N1;
        IEmojiInfo iEmojiInfo = this.J1;
        String md52 = iEmojiInfo == null ? "" : iEmojiInfo.getMd5();
        RedEnvSendWithEmoticonDataStruct redEnvSendWithEmoticonDataStruct2 = this.L1;
        redEnvSendWithEmoticonDataStruct2.f57019e = redEnvSendWithEmoticonDataStruct2.b("emoticonMd5", md52, true);
        this.L1.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "Report RedEnvSendWithEmoticonDataStruct, Scene: %d, md5: %s", Integer.valueOf(this.N1), md52);
        if (this.Y1) {
            String stringExtra2 = getIntent().getStringExtra("key_quick_send_packet_origin_materialid");
            com.tencent.mm.plugin.luckymoney.model.m mVar2 = this.f137914r1;
            if (mVar2 != null && (em3Var = mVar2.f136781a) != null && !com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398298f)) {
                str = this.f137914r1.f136781a.f398298f;
            }
            String str3 = str;
            if (this.f137907p0 == 11) {
                g0Var.c(27809, 5, stringExtra2, str3, getIntent().getStringExtra("key_username"), this.S1, Long.valueOf(System.currentTimeMillis()), 12);
            } else {
                g0Var.c(27809, 5, stringExtra2, str3, getIntent().getStringExtra("key_username"), this.S1, Long.valueOf(System.currentTimeMillis()), 10);
            }
            Intent intent2 = new Intent();
            intent2.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_PAY_SUCCESS");
            setResult(-1, intent2);
        }
        finish();
    }

    public final void d7(int i16, double d16, boolean z16) {
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "has showing error tips, ignore repeat report", null);
            return;
        }
        int i17 = ((int) d16) * 100;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "report scene = " + i16 + " amount =" + i17, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22775, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || this.f137925v.getVisibility() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        View view = this.f137925v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        L6();
        return true;
    }

    public final String e7() {
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        if (((ao) zVar.a(activity).a(ao.class)).I3()) {
            AppCompatActivity activity2 = getContext();
            kotlin.jvm.internal.o.g(activity2, "activity");
            return ((ao) zVar.a(activity2).a(ao.class)).F3();
        }
        AppCompatActivity activity3 = getContext();
        kotlin.jvm.internal.o.g(activity3, "activity");
        return ((ao) zVar.a(activity3).a(ao.class)).J3() ? com.tencent.mm.plugin.luckymoney.model.z4.g(Y6()) : "";
    }

    public final int f7() {
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        boolean zI3 = ((ao) d05.z.f207384a.a(activity).a(ao.class)).I3();
        AppCompatActivity activity2 = getContext();
        kotlin.jvm.internal.o.g(activity2, "activity");
        boolean zJ3 = ((ao) d05.z.f207384a.a(activity2).a(ao.class)).J3();
        AppCompatActivity activity3 = getContext();
        kotlin.jvm.internal.o.g(activity3, "activity");
        boolean zK3 = ((ao) d05.z.f207384a.a(activity3).a(ao.class)).K3();
        if (zI3) {
            return 5;
        }
        if (!zJ3) {
            return zK3 ? 2 : 1;
        }
        ja5 ja5VarY6 = Y6();
        if (ja5VarY6 != null && ja5VarY6.f402207g) {
            return ja5VarY6.f402204d == 1 ? 3 : 4;
        }
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.f137936y1 != null) {
            Intent intent = new Intent();
            intent.putExtra("key_realname_guide_helper", this.f137936y1);
            oq4.l.j(this, "wallet_core", ".id_verify.RealnameDialogActivity", intent, null);
        }
        super.finish();
    }

    @Override // v95.v
    public void g4(float f16) {
        if (f16 > 0.0f && this.f137885a2 <= 0.0f) {
            this.f137885a2 = f16;
        }
        if (f16 > 0.0f || this.f137885a2 <= 0.0f) {
            return;
        }
        this.f137885a2 = f16;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 6, Integer.valueOf(this.f137887c2), Float.valueOf(this.f137886b2), this.f137894i.getEditText().getText(), this.f137892h.getEditText().getText());
    }

    public final String g7() {
        ja5 ja5VarY6;
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        return (!((ao) d05.z.f207384a.a(activity).a(ao.class)).J3() || (ja5VarY6 = Y6()) == null || com.tencent.mm.sdk.platformtools.x8.K0(ja5VarY6.f402205e)) ? "" : ja5VarY6.f402205e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bv5;
    }

    public final String h7() {
        com.tencent.mm.plugin.luckymoney.model.m mVar;
        em3 em3Var;
        return (!b7() || (mVar = this.f137914r1) == null || (em3Var = mVar.f136781a) == null) ? "" : em3Var.f398298f;
    }

    public void hideTenpayKB() {
        View view = this.f137910q;
        if (view == null || !view.isShown()) {
            return;
        }
        View view2 = this.f137910q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "hideTenpayKB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void i7(boolean z16) {
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra)) {
            this.f137911q1 = j13.m.ma().ga().a();
            if (z16) {
                this.f137914r1 = j13.m.ma().ga().c();
            }
        } else if (this.f137908p1 == 3) {
            this.f137911q1 = j13.m.ma().fa().a();
            if (z16) {
                this.f137914r1 = j13.m.ma().fa().c();
            }
        } else {
            ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                com.tencent.mm.plugin.luckymoney.model.x3 x3VarDa = j13.m.ma().da();
                if (x3VarDa.f136982a == null) {
                    x3VarDa.a();
                }
                this.f137911q1 = x3VarDa.f136982a;
            } else {
                this.f137911q1 = j13.m.ma().aa().a();
                if (z16) {
                    this.f137914r1 = j13.m.ma().aa().c();
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[resetConfig] Config: %s", this.f137911q1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        int i16;
        setBackBtn(new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.3
            public AnonymousClass3() {
            }

            @Override // android.view.MenuItem.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                LuckyMoneyPrepareUI.this.finish();
                return true;
            }
        });
        this.f137925v = findViewById(R.id.j5g);
        this.f137928w = findViewById(R.id.j5k);
        this.f137906p = (Button) findViewById(R.id.j5j);
        LuckyMoneyTextInputView luckyMoneyTextInputView = (LuckyMoneyTextInputView) findViewById(R.id.j7e);
        this.f137900m = luckyMoneyTextInputView;
        luckyMoneyTextInputView.setHintText(getString(R.string.gjq));
        LuckyMoneyTextInputView luckyMoneyTextInputView2 = this.f137900m;
        com.tencent.mm.wallet_core.ui.y yVar = new com.tencent.mm.wallet_core.ui.y(75);
        InputFilter[] filters = luckyMoneyTextInputView2.f138017d.getFilters();
        InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
        System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
        inputFilterArr[filters.length] = yVar;
        luckyMoneyTextInputView2.f138017d.setFilters(inputFilterArr);
        this.f137904o = (Button) findViewById(R.id.j58);
        this.f137910q = findViewById(R.id.o1v);
        this.f137913r = (TextView) findViewById(R.id.j56);
        this.f137892h = (LuckyMoneyNumInputView) findViewById(R.id.j4z);
        this.f137894i = (LuckyMoneyMoneyInputView) findViewById(R.id.iy1);
        this.f137902n = (TextView) findViewById(R.id.j5l);
        this.f137931x = (ViewGroup) findViewById(R.id.j5e);
        this.f137934y = (MMScrollView) findViewById(R.id.j6v);
        this.f137937z = (TextView) findViewById(R.id.j5c);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.j13);
        this.A = relativeLayout;
        t55.b.a(t55.b.f361673a, relativeLayout, is4.a.b(getContext(), 8), false, false, 12, null);
        this.B = (TextView) findViewById(R.id.j1b);
        this.C = (TextView) findViewById(R.id.j1_);
        this.D = (ImageView) findViewById(R.id.j11);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.j16);
        this.F = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.E = findViewById(R.id.j17);
        this.f137884J = (LinearLayout) findViewById(R.id.j2f);
        this.K = (ImageView) findViewById(R.id.j0x);
        this.L = (WeImageView) findViewById(R.id.j0y);
        this.f137893h2 = (LinearLayout) findViewById(R.id.iy5);
        this.M = (TextView) findViewById(R.id.j15);
        this.N = (ViewGroup) findViewById(R.id.j2j);
        this.P = (TextView) findViewById(R.id.j2k);
        this.Q = (ViewGroup) findViewById(R.id.j1g);
        this.R = (TextView) findViewById(R.id.j5d);
        this.S = (ImageView) findViewById(R.id.j1f);
        this.T = (TextView) findViewById(R.id.j1i);
        this.U = (ViewGroup) findViewById(R.id.iyu);
        this.V = (WeImageView) findViewById(R.id.iyt);
        this.W = (TextView) findViewById(R.id.iyv);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.X = wcPayBannerView;
        wcPayBannerView.a();
        this.G1 = new b(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.buc, (ViewGroup) null);
        this.I1 = viewInflate;
        this.G1.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.I1.findViewById(R.id.j0q).setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.4
            public AnonymousClass4() {
            }

            @Override // com.tencent.mm.wallet_core.ui.z1
            public void onRealClick(View view) throws Resources.NotFoundException {
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                h23.j.a(luckyMoneyPrepareUI, luckyMoneyPrepareUI.F1);
                luckyMoneyPrepareUI.G1.dismiss();
            }
        });
        b bVar = this.G1;
        bVar.f138091f = new a() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.5
            public AnonymousClass5() {
            }

            @Override // com.tencent.mm.plugin.luckymoney.ui.a
            public void a() throws Resources.NotFoundException {
                LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                h23.j.a(luckyMoneyPrepareUI, luckyMoneyPrepareUI.F1);
                luckyMoneyPrepareUI.G1.dismiss();
            }
        };
        Window window = bVar.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
        this.H1 = (ViewGroup) this.I1.findViewById(R.id.j0s);
        this.F1 = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        String stringExtra = getIntent().getStringExtra("key_username");
        this.D1 = stringExtra;
        this.F1.setTalkerName(stringExtra);
        h23.j.b(this.F1);
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ao aoVar = (ao) zVar.a(activity).a(ao.class);
        AppCompatActivity activity2 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI = activity2 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity2 : null;
        TextView textView = luckyMoneyPrepareUI != null ? (TextView) luckyMoneyPrepareUI.findViewById(R.id.tg1) : null;
        aoVar.f138090n = textView;
        com.tencent.mm.ui.oj.p0(textView != null ? textView.getPaint() : null);
        AppCompatActivity activity3 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = activity3 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity3 : null;
        aoVar.f138083d = luckyMoneyPrepareUI2 != null ? (LinearLayout) luckyMoneyPrepareUI2.findViewById(R.id.qwf) : null;
        AppCompatActivity activity4 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI3 = activity4 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity4 : null;
        aoVar.f138084e = luckyMoneyPrepareUI3 != null ? (CdnImageView) luckyMoneyPrepareUI3.findViewById(R.id.qwh) : null;
        AppCompatActivity activity5 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI4 = activity5 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity5 : null;
        TextView textView2 = luckyMoneyPrepareUI4 != null ? (TextView) luckyMoneyPrepareUI4.findViewById(R.id.qwi) : null;
        aoVar.f138085f = textView2;
        if (textView2 != null) {
            textView2.setTextSize(1, 14.0f);
        }
        AppCompatActivity activity6 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI5 = activity6 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity6 : null;
        aoVar.f138086g = luckyMoneyPrepareUI5 != null ? (TextView) luckyMoneyPrepareUI5.findViewById(R.id.qwg) : null;
        AppCompatActivity activity7 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI6 = activity7 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity7 : null;
        if (luckyMoneyPrepareUI6 != null) {
        }
        AppCompatActivity activity8 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI7 = activity8 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity8 : null;
        aoVar.f138087h = luckyMoneyPrepareUI7 != null ? (LinearLayout) luckyMoneyPrepareUI7.findViewById(R.id.tm9) : null;
        AppCompatActivity activity9 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI8 = activity9 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity9 : null;
        TextView textView3 = luckyMoneyPrepareUI8 != null ? (TextView) luckyMoneyPrepareUI8.findViewById(R.id.tma) : null;
        aoVar.f138088i = textView3;
        if (textView3 != null) {
            textView3.setTextSize(1, 14.0f);
        }
        AppCompatActivity activity10 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI9 = activity10 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity10 : null;
        aoVar.f138089m = luckyMoneyPrepareUI9 != null ? (TextView) luckyMoneyPrepareUI9.findViewById(R.id.tm_) : null;
        AppCompatActivity activity11 = aoVar.getActivity();
        LuckyMoneyPrepareUI luckyMoneyPrepareUI10 = activity11 instanceof LuckyMoneyPrepareUI ? (LuckyMoneyPrepareUI) activity11 : null;
        if (luckyMoneyPrepareUI10 != null) {
        }
        if (this.Z == 1) {
            setMMTitle(R.string.gl_);
            this.f137894i.setTitle(getString(R.string.go8));
            this.f137894i.setShowGroupIcon(true);
        } else {
            setMMTitle(R.string.gm9);
            this.f137894i.setTitle(getString(R.string.go9));
            this.f137894i.setShowGroupIcon(false);
        }
        String stringExtra2 = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra2)) {
            this.f137894i.setRtxLuckyMoney(1);
        } else if (this.f137908p1 == 3) {
            this.f137894i.setRtxLuckyMoney(2);
        } else {
            this.f137894i.setRtxLuckyMoney(0);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, is4.a.h(this, R.dimen.a4y));
        if (this.Z == 1) {
            layoutParams.topMargin = is4.a.b(getContext(), 13);
            layoutParams2.topMargin = is4.a.b(getContext(), 13);
        } else {
            layoutParams.topMargin = is4.a.b(getContext(), 16);
            layoutParams2.topMargin = is4.a.b(getContext(), 16);
        }
        this.f137900m.setLayoutParams(layoutParams);
        this.A.setLayoutParams(layoutParams2);
        this.f137894i.setOnInputValidChangerListener(this);
        n7();
        this.f137892h.setOnInputValidChangerListener(this);
        this.f137892h.setHint(getString(R.string.gmc));
        if (nt0.b2.Q(getIntent().getStringExtra("key_username"))) {
            this.f137892h.setRtxLuckyMoney(1);
        } else if (this.f137908p1 == 3) {
            this.f137892h.setRtxLuckyMoney(2);
        } else {
            this.f137892h.setRtxLuckyMoney(0);
        }
        this.f137900m.setOnInputValidChangerListener(this);
        ((MMEditText) this.f137900m.findViewById(R.id.j6x)).setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.6
            public AnonymousClass6(final LuckyMoneyPrepareUI this) {
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z16) {
                if (z16) {
                    i13.k.f266230a.a(6);
                }
            }
        });
        if (!this.f137898l1 || getIntent().getIntExtra("key_chatroom_num", 0) > 1) {
            this.f137892h.setNum("");
        } else {
            this.f137892h.setNum("1");
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.f137908p1)) {
            this.f137892h.setMaxNum(this.f137911q1.f136973x);
        } else {
            this.f137892h.setMaxNum(this.f137911q1.f136956d);
        }
        if (this.Z == 1) {
            this.f137892h.setMinNum(1);
        } else {
            this.f137892h.setMinNum(1);
        }
        this.f137892h.getInput();
        this.f137894i.setMaxLen(12);
        if (P6()) {
            this.f137904o.setText(getString(R.string.gn5, this.f137911q1.f136968s));
        }
        boolean z16 = this.f137898l1;
        z5 z5Var = this.Y;
        if (z16 || (i16 = this.f137908p1) == 2 || i16 == 3) {
            if (P6()) {
                setMMTitle(getString(R.string.go5, this.f137911q1.f136968s));
            } else {
                setMMTitle(R.string.go4);
            }
            int intExtra = getIntent().getIntExtra("key_chatroom_num", 0);
            if (this.f137898l1 && intExtra == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[hbtype] single hb", null);
                this.f137892h.setVisibility(8);
                this.N.setVisibility(8);
                this.Q.setVisibility(8);
                z5Var.d(this.f137894i);
            } else {
                if (getIntent().getIntExtra("key_chatroom_num", 0) > 0 || !this.f137898l1) {
                    this.N.setVisibility(0);
                    q7(-1);
                    this.N.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.12

                        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$12$1 */
                        class AnonymousClass1 implements tw4.o4 {
                            public AnonymousClass1() {
                            }

                            @Override // tw4.o4
                            public void onCreateMMMenu(tw4.g4 g4Var) {
                                LuckyMoneyPrepareUI luckyMoneyPrepareUI2;
                                int i16;
                                i13.k.f266230a.a(11);
                                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                                g4Var.f(1, LuckyMoneyPrepareUI.this.getString(R.string.glr));
                                g4Var.f(2, LuckyMoneyPrepareUI.this.getString(R.string.gls));
                                ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_exclusive_lucky_money, 0);
                                int intExtra = LuckyMoneyPrepareUI.this.getIntent().getIntExtra("key_chatroom_num", 0);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "%s: isOpenImIncludeAssociateRoom:%s", LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"), Boolean.valueOf(nt0.b2.P(LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"))));
                                LuckyMoneyPrepareUI luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this;
                                if (!luckyMoneyPrepareUI22.f137911q1.f136971v || luckyMoneyPrepareUI22.f137926v1 != 1 || nt0.b2.P(luckyMoneyPrepareUI22.getIntent().getStringExtra("key_username")) || (i16 = (luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this).f137908p1) == 2 || i16 == 3 || intExtra <= 1) {
                                    return;
                                }
                                g4Var.f(3, luckyMoneyPrepareUI2.getString(R.string.glp));
                            }
                        }

                        /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$12$2 */
                        class AnonymousClass2 implements tw4.t4 {
                            public AnonymousClass2() {
                            }

                            @Override // tw4.t4
                            public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                                int itemId = menuItem.getItemId();
                                AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                                LuckyMoneyPrepareUI luckyMoneyPrepareUI2 = LuckyMoneyPrepareUI.this;
                                int i17 = luckyMoneyPrepareUI2.Z;
                                i13.k kVar = i13.k.f266230a;
                                if (itemId == 1) {
                                    luckyMoneyPrepareUI2.Z = 1;
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 2);
                                    LuckyMoneyPrepareUI.this.f137887c2 = 3;
                                    i13.k.f266234e = 2;
                                    kVar.a(12);
                                } else if (itemId == 2) {
                                    luckyMoneyPrepareUI2.Z = 0;
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 3);
                                    LuckyMoneyPrepareUI.this.f137887c2 = 2;
                                    i13.k.f266234e = 1;
                                    kVar.a(13);
                                } else if (itemId == 3) {
                                    luckyMoneyPrepareUI2.Z = 3;
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 13);
                                    LuckyMoneyPrepareUI.this.f137887c2 = 4;
                                    i13.k.f266234e = 3;
                                    kVar.a(14);
                                }
                                LuckyMoneyPrepareUI luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this;
                                if (luckyMoneyPrepareUI22.V1 && i17 != luckyMoneyPrepareUI22.Z) {
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 2);
                                    LuckyMoneyPrepareUI.this.W1 = true;
                                }
                                LuckyMoneyPrepareUI.this.q7(i17);
                            }
                        }

                        public AnonymousClass12() {
                        }

                        @Override // com.tencent.mm.wallet_core.ui.z1
                        public void onRealClick(View view) {
                            i13.k.f266230a.a(10);
                            LuckyMoneyPrepareUI luckyMoneyPrepareUI11 = LuckyMoneyPrepareUI.this;
                            luckyMoneyPrepareUI11.hideTenpayKB();
                            luckyMoneyPrepareUI11.hideVKB();
                            luckyMoneyPrepareUI11.Z1.i();
                            y45.j0 j0Var = new y45.j0(luckyMoneyPrepareUI11.getContext(), false, 1);
                            j0Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.12.1
                                public AnonymousClass1() {
                                }

                                @Override // tw4.o4
                                public void onCreateMMMenu(tw4.g4 g4Var) {
                                    LuckyMoneyPrepareUI luckyMoneyPrepareUI22;
                                    int i162;
                                    i13.k.f266230a.a(11);
                                    AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                                    g4Var.f(1, LuckyMoneyPrepareUI.this.getString(R.string.glr));
                                    g4Var.f(2, LuckyMoneyPrepareUI.this.getString(R.string.gls));
                                    ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_exclusive_lucky_money, 0);
                                    int intExtra2 = LuckyMoneyPrepareUI.this.getIntent().getIntExtra("key_chatroom_num", 0);
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "%s: isOpenImIncludeAssociateRoom:%s", LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"), Boolean.valueOf(nt0.b2.P(LuckyMoneyPrepareUI.this.getIntent().getStringExtra("key_username"))));
                                    LuckyMoneyPrepareUI luckyMoneyPrepareUI222 = LuckyMoneyPrepareUI.this;
                                    if (!luckyMoneyPrepareUI222.f137911q1.f136971v || luckyMoneyPrepareUI222.f137926v1 != 1 || nt0.b2.P(luckyMoneyPrepareUI222.getIntent().getStringExtra("key_username")) || (i162 = (luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this).f137908p1) == 2 || i162 == 3 || intExtra2 <= 1) {
                                        return;
                                    }
                                    g4Var.f(3, luckyMoneyPrepareUI22.getString(R.string.glp));
                                }
                            };
                            j0Var.f198469q = new tw4.t4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.12.2
                                public AnonymousClass2() {
                                }

                                @Override // tw4.t4
                                public void onMMMenuItemSelected(MenuItem menuItem, int i162) {
                                    int itemId = menuItem.getItemId();
                                    AnonymousClass12 anonymousClass12 = AnonymousClass12.this;
                                    LuckyMoneyPrepareUI luckyMoneyPrepareUI22 = LuckyMoneyPrepareUI.this;
                                    int i17 = luckyMoneyPrepareUI22.Z;
                                    i13.k kVar = i13.k.f266230a;
                                    if (itemId == 1) {
                                        luckyMoneyPrepareUI22.Z = 1;
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 2);
                                        LuckyMoneyPrepareUI.this.f137887c2 = 3;
                                        i13.k.f266234e = 2;
                                        kVar.a(12);
                                    } else if (itemId == 2) {
                                        luckyMoneyPrepareUI22.Z = 0;
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 3);
                                        LuckyMoneyPrepareUI.this.f137887c2 = 2;
                                        i13.k.f266234e = 1;
                                        kVar.a(13);
                                    } else if (itemId == 3) {
                                        luckyMoneyPrepareUI22.Z = 3;
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(LuckyMoneyPrepareUI.this.X6()), 13);
                                        LuckyMoneyPrepareUI.this.f137887c2 = 4;
                                        i13.k.f266234e = 3;
                                        kVar.a(14);
                                    }
                                    LuckyMoneyPrepareUI luckyMoneyPrepareUI222 = LuckyMoneyPrepareUI.this;
                                    if (luckyMoneyPrepareUI222.V1 && i17 != luckyMoneyPrepareUI222.Z) {
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 2);
                                        LuckyMoneyPrepareUI.this.W1 = true;
                                    }
                                    LuckyMoneyPrepareUI.this.q7(i17);
                                }
                            };
                            j0Var.u();
                        }
                    });
                    this.Q.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.13
                        public AnonymousClass13() {
                        }

                        @Override // com.tencent.mm.wallet_core.ui.z1
                        public void onRealClick(View view) throws ClassNotFoundException {
                            LuckyMoneyPrepareUI luckyMoneyPrepareUI11 = LuckyMoneyPrepareUI.this;
                            luckyMoneyPrepareUI11.hideTenpayKB();
                            luckyMoneyPrepareUI11.hideVKB();
                            luckyMoneyPrepareUI11.Z1.i();
                            Intent intent = new Intent(luckyMoneyPrepareUI11.getContext(), (Class<?>) LuckyMoneyExclusiveSelectContactUI.class);
                            intent.putExtra("chatroomName", luckyMoneyPrepareUI11.D1);
                            luckyMoneyPrepareUI11.startActivityForResult(intent, 6);
                        }
                    });
                } else {
                    this.N.setVisibility(8);
                    this.Q.setVisibility(8);
                }
                if (this.f137898l1 && intExtra > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[hbtype] group hb\uff0cnum\uff1a%s", Integer.valueOf(intExtra));
                    this.R.setText(getString(R.string.gmb, Integer.valueOf(getIntent().getIntExtra("key_chatroom_num", 8))));
                } else if (this.f137908p1 == 2) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[hbtype] f2f hb", null);
                    this.f137900m.setVisibility(8);
                }
                this.f137894i.setGroupIconIv(R.drawable.c_i);
            }
        } else {
            int i17 = this.Z;
            if (i17 == 1) {
                this.f137913r.setText(this.f137911q1.f136958f);
                this.f137913r.setVisibility(0);
            } else if (i17 == 0) {
                this.f137913r.setText(this.f137911q1.f136959g);
                this.f137913r.setVisibility(0);
            }
        }
        this.f137904o.setOnClickListener(new com.tencent.mm.ui.sb() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.7
            public AnonymousClass7() {
            }

            @Override // com.tencent.mm.ui.sb
            public void a(View view) {
                i13.k.f266230a.a(9);
                RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
                LuckyMoneyPrepareUI luckyMoneyPrepareUI11 = LuckyMoneyPrepareUI.this;
                luckyMoneyPrepareUI11.K1 = redEnvSendWithEmoticonClickStruct;
                RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct2 = luckyMoneyPrepareUI11.K1;
                redEnvSendWithEmoticonClickStruct2.f57017d = 6L;
                redEnvSendWithEmoticonClickStruct2.k();
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(25925, 8, Integer.valueOf(luckyMoneyPrepareUI11.f137887c2), Float.valueOf(luckyMoneyPrepareUI11.f137886b2), luckyMoneyPrepareUI11.f137894i.getEditText().getText(), luckyMoneyPrepareUI11.f137892h.getEditText().getText());
                if (!((mq4.p) bv4.n0.c(mq4.p.class)).canOpenKindaCashier(luckyMoneyPrepareUI11)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyPrepareUI", "can not request hb while authen", null);
                    g0Var.y(965, 55);
                    return;
                }
                z5 z5Var2 = luckyMoneyPrepareUI11.Y;
                if ((z5Var2.f139085b || z5Var2.b()) ? false : true) {
                    luckyMoneyPrepareUI11.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "doPrePareBtnClick()", null);
                    luckyMoneyPrepareUI11.V6(0);
                }
            }
        });
        TextView textView4 = (TextView) findViewById(R.id.j5_);
        if (textView4 != null) {
            z5Var.f139087d = textView4;
        } else {
            z5Var.getClass();
        }
        this.f137923u1 = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.8
            public AnonymousClass8() {
            }

            @Override // com.tencent.mm.sdk.platformtools.d4
            public boolean onTimerExpired() {
                /*
                    this = this;
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI r0 = com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.this
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMoneyInputView r1 = r0.f137894i
                    int r1 = r1.c()
                    r2 = 3
                    r3 = 0
                    if (r1 == r2) goto L32
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNumInputView r1 = r0.f137892h
                    int r1 = r1.c()
                    if (r1 == r2) goto L32
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNumInputView r1 = r0.f137892h
                    int r1 = r1.getInput()
                    com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyMoneyInputView r5 = r0.f137894i
                    double r5 = r5.getInput()
                    int r7 = r0.Z
                    if (r7 != 0) goto L28
                    double r1 = (double) r1
                    double r5 = r5 * r1
                    goto L33
                L28:
                    if (r7 != r2) goto L33
                    java.lang.String r1 = r0.E1
                    boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
                    if (r1 == 0) goto L33
                L32:
                    r5 = r3
                L33:
                    int r1 = r0.f137908p1
                    boolean r1 = com.tencent.mm.plugin.luckymoney.model.z4.r(r1)
                    if (r1 == 0) goto L40
                    com.tencent.mm.plugin.luckymoney.model.x0 r1 = r0.f137911q1
                    double r1 = r1.A
                    goto L44
                L40:
                    com.tencent.mm.plugin.luckymoney.model.x0 r1 = r0.f137911q1
                    double r1 = r1.f136957e
                L44:
                    int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    if (r3 == 0) goto L60
                    int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                    if (r1 > 0) goto L60
                    com.tencent.mm.plugin.luckymoney.ui.z5 r1 = r0.Y
                    boolean r1 = r1.c()
                    if (r1 == 0) goto L55
                    goto L60
                L55:
                    android.widget.Button r1 = r0.f137904o
                    r2 = 1
                    r1.setClickable(r2)
                    android.widget.Button r1 = r0.f137904o
                    r1.setEnabled(r2)
                L60:
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    java.lang.String r2 = "onTimeExpired & check: amount="
                    r1.<init>(r2)
                    r1.append(r5)
                    java.lang.String r2 = ", hasErr="
                    r1.append(r2)
                    com.tencent.mm.plugin.luckymoney.ui.z5 r2 = r0.Y
                    boolean r2 = r2.c()
                    r1.append(r2)
                    java.lang.String r1 = r1.toString()
                    r2 = 0
                    java.lang.String r3 = "MicroMsg.LuckyMoneyPrepareUI"
                    com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
                    com.tencent.mm.sdk.platformtools.e4 r0 = r0.f137923u1
                    r0.e()
                    r0 = 0
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.AnonymousClass8.onTimerExpired():boolean");
            }
        }, false);
        MMScrollView mMScrollView = this.f137934y;
        if (mMScrollView != null) {
            mMScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.9
                public AnonymousClass9() {
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    arrayList.add(motionEvent);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
                    if (motionEvent.getAction() == 0) {
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI11 = LuckyMoneyPrepareUI.this;
                        luckyMoneyPrepareUI11.hideTenpayKB();
                        luckyMoneyPrepareUI11.hideVKB();
                        luckyMoneyPrepareUI11.Z1.i();
                    }
                    ie0.a.i(false, this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$9", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                    return false;
                }
            });
        }
        this.f137894i.setType(this.Z);
        Z6();
        AppCompatActivity activity12 = getContext();
        kotlin.jvm.internal.o.g(activity12, "activity");
        boolean zK3 = ((ao) zVar.a(activity12).a(ao.class)).K3();
        AppCompatActivity activity13 = getContext();
        kotlin.jvm.internal.o.g(activity13, "activity");
        boolean zI3 = ((ao) zVar.a(activity13).a(ao.class)).I3();
        if (zI3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(182, 219);
        }
        this.A.setOnClickListener(new AnonymousClass19(zI3, zK3));
        com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137914r1;
        if (mVar != null) {
            o7(mVar.f136781a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "do not has envelopSourceMac", null);
            o7(null);
        }
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) findViewById(R.id.pok);
        this.Z1 = wcPayKeyboard;
        wcPayKeyboard.setActionText(getString(R.string.gli));
        this.Z1.setActionBtnColor(R.drawable.jw);
        WcPayKeyboard wcPayKeyboard2 = this.Z1;
        if (wcPayKeyboard2 != null) {
            wcPayKeyboard2.setHeightListener(this);
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.Z1.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.addRule(12);
        }
        this.f137894i.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$$a
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i18, KeyEvent keyEvent) {
                String str = LuckyMoneyPrepareUI.f137883x2;
                LuckyMoneyPrepareUI luckyMoneyPrepareUI11 = this.f137939d;
                luckyMoneyPrepareUI11.getClass();
                if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
                    luckyMoneyPrepareUI11.Z1.i();
                }
                return true;
            }
        });
        this.f137892h.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$$b
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i18, KeyEvent keyEvent) {
                String str = LuckyMoneyPrepareUI.f137883x2;
                LuckyMoneyPrepareUI luckyMoneyPrepareUI11 = this.f137940d;
                luckyMoneyPrepareUI11.getClass();
                if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66) {
                    luckyMoneyPrepareUI11.Z1.i();
                }
                return true;
            }
        });
        this.f137894i.getEditText().setTag("mAmountEt");
        this.f137892h.getEditText().setTag("mNumEt");
        k7(this.f137894i.getEditText(), this.Z1, false, true, false);
        k7(this.f137892h.getEditText(), this.Z1, false, true, true);
        EditText editText = (EditText) this.f137894i.findViewById(R.id.j1d);
        EditText editText2 = (EditText) this.f137892h.findViewById(R.id.j1d);
        com.tencent.mm.wallet_core.ui.r1.x0(editText);
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText, 0);
        editText.addTextChangedListener(new TextWatcher(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.27

            /* renamed from: d */
            public final /* synthetic */ EditText f137969d;

            public AnonymousClass27(final LuckyMoneyPrepareUI this, EditText editText3) {
                editText = editText3;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                String string = editable.toString();
                Matcher matcher = Pattern.compile("(\\d+\\.?\\d{0,2})").matcher(string);
                if (matcher.find()) {
                    String strGroup = matcher.group();
                    if (!strGroup.equals(string) && !string.startsWith(".")) {
                        editable.replace(0, editable.length(), strGroup);
                        return;
                    }
                }
                boolean zStartsWith = string.startsWith(".");
                EditText editText3 = editText;
                if (zStartsWith) {
                    editable.insert(0, "0");
                } else if (WalletFormView.f(string, editText3)) {
                    return;
                }
                String string2 = editable.toString();
                int iIndexOf = string2.indexOf(".");
                int length = string2.length();
                if (iIndexOf >= 0 && length - iIndexOf > 3) {
                    editable.delete(iIndexOf + 3, length);
                } else if (iIndexOf > 6) {
                    editable.delete(6, iIndexOf);
                } else if (iIndexOf == -1 && length > 6) {
                    editable.delete(6, length);
                }
                editText3.setContentDescription(editable.toString());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
            }
        });
        editText2.addTextChangedListener(new TextWatcher(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.28

            /* renamed from: d */
            public final /* synthetic */ EditText f137970d;

            public AnonymousClass28(final LuckyMoneyPrepareUI this, EditText editText22) {
                editText = editText22;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                editText.setContentDescription(editable.toString());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i162, int i172, int i18) {
            }
        });
        com.tencent.mm.wallet_core.ui.r1.x0(editText22);
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(editText22, 0);
        int intExtra2 = getIntent().getIntExtra("key_chatroom_num", 0);
        if (intExtra2 > 0) {
            this.f137892h.setGroupChatNumber(intExtra2);
        }
    }

    public void j7(double d16, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f137902n.setText(com.tencent.mm.wallet_core.ui.r1.m(d16));
            return;
        }
        this.f137902n.setText(str + com.tencent.mm.wallet_core.ui.r1.o(d16));
    }

    public void k7(EditText editText, WcPayKeyboard wcPayKeyboard, boolean z16, boolean z17, boolean z18) {
        if (wcPayKeyboard == null || editText == null) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = z17 ? editText.getOnFocusChangeListener() : null;
        com.tencent.mm.wallet_core.ui.r1.x0(editText);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.47

            /* renamed from: d */
            public final /* synthetic */ WcPayKeyboard f137999d;

            /* renamed from: e */
            public final /* synthetic */ boolean f138000e;

            /* renamed from: f */
            public final /* synthetic */ EditText f138001f;

            /* renamed from: g */
            public final /* synthetic */ View.OnFocusChangeListener f138002g;

            /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$47$1 */
            class AnonymousClass1 implements Runnable {

                /* renamed from: d */
                public final /* synthetic */ View f138004d;

                public AnonymousClass1(View view2) {
                    view = view2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass47 anonymousClass47 = AnonymousClass47.this;
                    WcPayKeyboard wcPayKeyboard = wcPayKeyboard;
                    ObjectAnimator objectAnimator = wcPayKeyboard.F;
                    if (objectAnimator != null) {
                        objectAnimator.end();
                    }
                    ObjectAnimator objectAnimator2 = wcPayKeyboard.G;
                    if (objectAnimator2 != null) {
                        objectAnimator2.end();
                    }
                    WcPayKeyboard wcPayKeyboard2 = wcPayKeyboard;
                    boolean zIsShown = wcPayKeyboard2.isShown();
                    View view2 = view;
                    if (!zIsShown && view2.isShown()) {
                        wcPayKeyboard2.setIsOnlySupportInteger(z);
                        wcPayKeyboard2.u();
                    }
                    wcPayKeyboard2.setInputEditText(editText);
                    ((InputMethodManager) LuckyMoneyPrepareUI.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view2.getWindowToken(), 0);
                }
            }

            /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$47$2 */
            class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    wcPayKeyboard.i();
                }
            }

            public AnonymousClass47(WcPayKeyboard wcPayKeyboard2, boolean z182, EditText editText2, View.OnFocusChangeListener onFocusChangeListener2) {
                wcPayKeyboard = wcPayKeyboard2;
                z = z182;
                editText = editText2;
                onFocusChangeListener = onFocusChangeListener2;
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z162) {
                if (z162) {
                    boolean zEquals = "mAmountEt".equals(view2.getTag());
                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                    if (zEquals) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 4, Integer.valueOf(luckyMoneyPrepareUI.f137887c2), Float.valueOf(luckyMoneyPrepareUI.f137886b2), luckyMoneyPrepareUI.f137894i.getEditText().getText(), luckyMoneyPrepareUI.f137892h.getEditText().getText());
                    } else if ("mNumEt".equals(view2.getTag())) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 5, Integer.valueOf(luckyMoneyPrepareUI.f137887c2), Float.valueOf(luckyMoneyPrepareUI.f137886b2), luckyMoneyPrepareUI.f137894i.getEditText().getText(), luckyMoneyPrepareUI.f137892h.getEditText().getText());
                    }
                    ((InputMethodManager) luckyMoneyPrepareUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view2.getWindowToken(), 0);
                    new com.tencent.mm.sdk.platformtools.q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.47.1

                        /* renamed from: d */
                        public final /* synthetic */ View f138004d;

                        public AnonymousClass1(View view22) {
                            view = view22;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass47 anonymousClass47 = AnonymousClass47.this;
                            WcPayKeyboard wcPayKeyboard2 = wcPayKeyboard;
                            ObjectAnimator objectAnimator = wcPayKeyboard2.F;
                            if (objectAnimator != null) {
                                objectAnimator.end();
                            }
                            ObjectAnimator objectAnimator2 = wcPayKeyboard2.G;
                            if (objectAnimator2 != null) {
                                objectAnimator2.end();
                            }
                            WcPayKeyboard wcPayKeyboard22 = wcPayKeyboard;
                            boolean zIsShown = wcPayKeyboard22.isShown();
                            View view22 = view;
                            if (!zIsShown && view22.isShown()) {
                                wcPayKeyboard22.setIsOnlySupportInteger(z);
                                wcPayKeyboard22.u();
                            }
                            wcPayKeyboard22.setInputEditText(editText);
                            ((InputMethodManager) LuckyMoneyPrepareUI.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view22.getWindowToken(), 0);
                        }
                    }, 300L);
                } else {
                    new com.tencent.mm.sdk.platformtools.q3().postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.47.2
                        public AnonymousClass2() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            wcPayKeyboard.i();
                        }
                    }, 200L);
                }
                View.OnFocusChangeListener onFocusChangeListener2 = onFocusChangeListener;
                if (onFocusChangeListener2 != null) {
                    onFocusChangeListener2.onFocusChange(view22, z162);
                }
            }
        });
        if (eo.h.c(28) && z16) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_target28_pay_keyboard_focus, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "ifAutoReqFocusTarget28() swt:%s", Integer.valueOf(iSa));
            if (iSa == 1) {
                editText2.post(new Runnable(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.48

                    /* renamed from: d */
                    public final /* synthetic */ EditText f138007d;

                    public AnonymousClass48(LuckyMoneyPrepareUI this, EditText editText2) {
                        editText = editText2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        EditText editText2 = editText;
                        if (editText2.findFocus() == null) {
                            editText2.requestFocus();
                        }
                    }
                });
            }
        }
        editText2.setOnClickListener(new View.OnClickListener(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.49

            /* renamed from: d */
            public final /* synthetic */ WcPayKeyboard f138008d;

            /* renamed from: e */
            public final /* synthetic */ boolean f138009e;

            public AnonymousClass49(LuckyMoneyPrepareUI this, WcPayKeyboard wcPayKeyboard2, boolean z182) {
                wcPayKeyboard = wcPayKeyboard2;
                z = z182;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$49", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                boolean z162 = z;
                WcPayKeyboard wcPayKeyboard2 = wcPayKeyboard;
                wcPayKeyboard2.setIsOnlySupportInteger(z162);
                wcPayKeyboard2.u();
                ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$49", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }

    public final void l7(IEmojiInfo iEmojiInfo) {
        this.f137900m.g(iEmojiInfo);
        int i16 = this.O1;
        if (i16 == 0 || i16 == 2) {
            ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
            if (ru1.m.j(iEmojiInfo)) {
                this.N1 = 2;
            } else {
                ((com.tencent.mm.feature.emoji.z1) ((com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class))).getClass();
                if (ru1.m.o(iEmojiInfo)) {
                    this.N1 = 4;
                } else {
                    this.N1 = 3;
                }
            }
        } else if (i16 == 1) {
            this.N1 = 2;
        }
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
        this.K1 = redEnvSendWithEmoticonClickStruct;
        redEnvSendWithEmoticonClickStruct.f57017d = 1L;
        redEnvSendWithEmoticonClickStruct.k();
    }

    public void m7(String str) {
        TextView textView = (TextView) this.f137931x.findViewById(R.id.j71);
        if (textView == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        textView.setText(str);
    }

    public void n7() {
        double d16;
        double d17;
        double d18;
        int i16;
        if (this.f137911q1 == null) {
            this.f137894i.setHint(getString(R.string.glv));
            this.f137894i.setCurrencyUnitPrefix(getString(R.string.kyi));
            return;
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.f137908p1)) {
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137911q1;
            d16 = x0Var.A;
            d17 = x0Var.f136974y;
            d18 = x0Var.f136975z;
            i16 = x0Var.f136973x;
        } else {
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = this.f137911q1;
            d16 = x0Var2.f136957e;
            d17 = x0Var2.f136960h;
            d18 = x0Var2.f136962m;
            i16 = x0Var2.f136956d;
        }
        this.f137892h.setMaxNum(i16);
        if (this.Z == 1) {
            this.f137894i.setMaxAmount(d16);
        } else {
            this.f137894i.setMaxAmount(d17);
        }
        this.f137894i.setMinAmount(d18);
        String str = this.f137911q1.f136965p;
        if (str == null || str.length() <= 0) {
            this.f137894i.setHint(getString(R.string.glv));
            this.f137894i.setCurrencyUnitPrefix(getString(R.string.kyi));
            return;
        }
        this.f137894i.setHint(str + getString(R.string.glu));
        this.f137894i.setCurrencyUnitPrefix(str);
    }

    public final void o7(em3 em3Var) throws Throwable {
        fm3 fm3Var;
        em3 em3Var2;
        em3 em3Var3;
        if (isFinishing() || isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[updateEnvelopeLayout] isFinishing() || isDestroyed()", null);
            return;
        }
        if (this.f137914r1 == null || em3Var == null || this.f137908p1 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[updateEnvelopeLayout] hide entrance", null);
            this.A.setVisibility(8);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[updateEnvelopeLayout] show entrance", null);
            this.A.setVisibility(0);
            if (!this.T1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18890, 1, Integer.valueOf(f7()), this.S1, h7(), e7(), g7());
                this.T1 = true;
            }
            boolean z16 = em3Var.A == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(em3Var.B);
            this.f137891g2 = z16;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[updateEnvelopeLayout] mSourceDisableStatus: %s", Boolean.valueOf(z16));
            AppCompatActivity activity = getContext();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((ao) d05.z.f207384a.a(activity).a(ao.class)).L3();
            com.tencent.mm.plugin.luckymoney.model.m mVar = this.f137914r1;
            if (mVar.f136783c && !com.tencent.mm.sdk.platformtools.x8.K0(mVar.f136784d)) {
                List<String> listO1 = com.tencent.mm.sdk.platformtools.x8.O1((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_ILLEGAL_STRING_SYNC, ""), ",");
                for (String str : listO1) {
                    com.tencent.mm.plugin.luckymoney.model.m mVar2 = this.f137914r1;
                    if (mVar2 != null && (em3Var3 = mVar2.f136781a) != null && str.equals(em3Var3.f398298f)) {
                        return;
                    }
                }
                com.tencent.mm.plugin.luckymoney.model.m mVar3 = this.f137914r1;
                if (mVar3 != null && (em3Var2 = mVar3.f136781a) != null) {
                    listO1.add(em3Var2.f398298f);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "show alert illegal: %s", this.f137914r1.f136781a.f398298f);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_ILLEGAL_STRING_SYNC, com.tencent.mm.sdk.platformtools.x8.c1(listO1, ","));
                }
                if (this.f137914r1 != null) {
                    tw4.e1.x(getContext(), this.f137914r1.f136784d, "", getString(R.string.l_e), new DialogInterface.OnClickListener(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.21
                        public AnonymousClass21(LuckyMoneyPrepareUI this) {
                        }

                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i16) {
                        }
                    });
                }
            }
        }
        if (em3Var != null && em3Var.A == 1) {
            this.A.setEnabled(false);
            if (com.tencent.mm.sdk.platformtools.x8.K0(em3Var.B)) {
                this.B.setVisibility(8);
                this.f137884J.setVisibility(8);
            } else {
                this.B.setText(em3Var.B);
                this.B.setVisibility(0);
                this.f137884J.setVisibility(0);
            }
            this.D.setImageBitmap(null);
            View view = this.E;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "updateEnvelopeLayout", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "updateEnvelopeLayout", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.K.setVisibility(8);
            this.L.setVisibility(8);
            this.B.setTextColor(getResources().getColor(R.color.BW_0_Alpha_0_3));
            com.tencent.mm.ui.oj.q0(this.B.getPaint());
        } else if (em3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398296d)) {
            p7(false);
            this.A.setEnabled(true);
            this.D.setImageBitmap(null);
            this.f137884J.setVisibility(8);
            this.K.setVisibility(8);
            this.L.setVisibility(0);
            this.L.setIconColor(is4.a.d(getContext(), R.color.FG_2));
            this.f137893h2.setPadding(is4.a.b(getContext(), 12), is4.a.b(getContext(), 6), is4.a.b(getContext(), 2), is4.a.b(getContext(), 6));
            this.B.setVisibility(8);
            View view2 = this.E;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "updateEnvelopeLayout", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "updateEnvelopeLayout", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) findViewById(R.id.j1a);
            if (textView != null) {
                textView.setTextColor(getResources().getColor(R.color.a0c));
                textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                com.tencent.mm.ui.oj.q0(textView.getPaint());
            }
        } else {
            p7(true);
            this.A.setEnabled(true);
            this.f137884J.setVisibility(0);
            i13.f fVar = (i13.f) bv4.n0.c(i13.f.class);
            ImageView imageView = this.D;
            com.tencent.mm.plugin.luckymoney.model.r2 r2Var = (com.tencent.mm.plugin.luckymoney.model.r2) fVar;
            r2Var.getClass();
            if (imageView != null) {
                r2Var.ma(em3Var, 3, new com.tencent.mm.plugin.luckymoney.model.d1(r2Var, imageView), 0, 0);
            }
            this.K.setVisibility(8);
            this.L.setVisibility(0);
            this.L.setIconColor(Color.parseColor("#806B48"));
            this.f137893h2.setPadding(is4.a.b(getContext(), 12), is4.a.b(getContext(), 6), is4.a.b(getContext(), 8), is4.a.b(getContext(), 6));
            View view3 = this.E;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "renderEnvelopDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "renderEnvelopDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.F.n();
            if (!com.tencent.mm.plugin.luckymoney.model.z4.z() && (fm3Var = em3Var.f398299g) != null && !com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399182v)) {
                View view4 = this.E;
                float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);
                if (view4 != null) {
                    view4.setOutlineProvider(new t55.a(true, true, fB));
                }
                if (view4 != null) {
                    view4.setClipToOutline(true);
                }
                if (this.G == null) {
                    AnonymousClass22 anonymousClass22 = new s65.v1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.22
                        public AnonymousClass22() {
                        }

                        @Override // s65.v1
                        public void a(MMPAGView mMPAGView) {
                        }

                        @Override // s65.v1
                        public void b(MMPAGView mMPAGView) {
                            View view5 = LuckyMoneyPrepareUI.this.E;
                            ArrayList arrayList4 = new ArrayList();
                            ThreadLocal threadLocal4 = je0.c.f279565a;
                            arrayList4.add(0);
                            Collections.reverse(arrayList4);
                            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$22", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                            ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$22", "onAnimationStart", "(Lcom/tencent/mm/view/MMPAGView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        }

                        @Override // s65.v1
                        public void c(MMPAGView mMPAGView) {
                        }

                        @Override // s65.v1
                        public void e(MMPAGView mMPAGView) {
                        }
                    };
                    this.G = anonymousClass22;
                    this.F.a(anonymousClass22);
                    this.F.setRepeatCount(1);
                    this.F.setScaleMode(3);
                    this.F.b(new s65.u1(this) { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.23
                        public AnonymousClass23(LuckyMoneyPrepareUI this) {
                        }

                        @Override // s65.u1
                        public void onFlush() {
                        }
                    });
                }
                if (this.H == null) {
                    this.H = com.tencent.mm.wallet_core.model.z1.f200684a.b();
                }
                com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 3, this.H, new com.tencent.mm.wallet_core.model.y1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.24

                    /* renamed from: a */
                    public final /* synthetic */ long f137964a;

                    /* renamed from: b */
                    public final /* synthetic */ em3 f137965b;

                    public AnonymousClass24(long j16, em3 em3Var4) {
                        j = j16;
                        em3Var = em3Var4;
                    }

                    @Override // com.tencent.mm.wallet_core.model.y1
                    public void a(com.tencent.mm.wallet_core.model.s1 s1Var) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - j;
                        boolean z162 = s1Var instanceof com.tencent.mm.wallet_core.model.r1;
                        em3 em3Var4 = em3Var;
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                        if (z162) {
                            String str2 = ((com.tencent.mm.wallet_core.model.r1) s1Var).f200630a;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "downloadComplete success\uff0cfile path: %s", str2);
                            com.tencent.mm.plugin.luckymoney.model.d3.f136561a.h(3, str2, luckyMoneyPrepareUI.F);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var4.f398299g.f399182v, 1, 4, Long.valueOf(jCurrentTimeMillis));
                            return;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "downloadComplete failed\uff0cerrorCode: %s", Integer.valueOf(((com.tencent.mm.wallet_core.model.q1) s1Var).f200628a));
                        View view5 = luckyMoneyPrepareUI.E;
                        ArrayList arrayList4 = new ArrayList();
                        ThreadLocal threadLocal4 = je0.c.f279565a;
                        arrayList4.add(8);
                        Collections.reverse(arrayList4);
                        ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$24", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$24", "downloadComplete", "(Lcom/tencent/mm/wallet_core/model/WalletPagDownloader$Result;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28153, em3Var4.f398299g.f399182v, 2, 4, Long.valueOf(jCurrentTimeMillis));
                    }
                });
            }
            TextView textView2 = (TextView) findViewById(R.id.j1a);
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setTextColor(Color.parseColor("#FFF6E5"));
                textView2.setShadowLayer(12.0f, 0.0f, 0.0f, Color.parseColor("#FA755411"));
                com.tencent.mm.ui.oj.p0(textView2.getPaint());
            }
            this.B.setText(em3Var4.f398296d);
            this.B.setVisibility(0);
            this.B.setTextColor(Color.parseColor("#FFF6E5"));
            this.B.setShadowLayer(12.0f, 0.0f, 0.0f, Color.parseColor("#FA755411"));
            com.tencent.mm.ui.oj.p0(this.B.getPaint());
        }
        if (em3Var4 == null || em3Var4.f398304o != 2) {
            this.C.setVisibility(8);
        } else {
            this.C.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1111) {
            switch (i16) {
                case 1:
                    if (intent != null && intent.hasExtra("key_realname_guide_helper")) {
                        this.f137936y1 = (RealnameGuideHelper) intent.getParcelableExtra("key_realname_guide_helper");
                    }
                    if (i17 != -1) {
                        if (!com.tencent.mm.wallet_core.model.b2.b(intent)) {
                            if (!com.tencent.mm.wallet_core.model.b2.c(intent)) {
                                U6(i17, intent);
                                break;
                            } else {
                                return;
                            }
                        } else {
                            finish();
                            return;
                        }
                    } else {
                        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                        g0Var.c(11701, 4, 0, 0, Integer.valueOf(X6()), 5);
                        String stringExtra = getIntent().getStringExtra("key_username");
                        if ((!this.f137898l1 || com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) && this.f137908p1 != 3) {
                            K6();
                            View viewFindViewById = findViewById(R.id.j5h);
                            View view = this.f137925v;
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(0);
                            Collections.reverse(arrayList);
                            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            view.setVisibility(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            com.tencent.mm.plugin.luckymoney.model.z4.B(viewFindViewById, null);
                            this.f137906p.setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.43

                                /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI$43$1 */
                                class AnonymousClass1 implements Runnable {
                                    public AnonymousClass1() {
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass43 anonymousClass43 = AnonymousClass43.this;
                                        View view2 = LuckyMoneyPrepareUI.this.f137925v;
                                        ArrayList arrayList = new ArrayList();
                                        ThreadLocal threadLocal = je0.c.f279565a;
                                        arrayList.add(8);
                                        Collections.reverse(arrayList);
                                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                                        ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                        LuckyMoneyPrepareUI.this.L6();
                                    }
                                }

                                public AnonymousClass43() {
                                }

                                @Override // com.tencent.mm.wallet_core.ui.z1
                                public void onRealClick(View view2) throws ClassNotFoundException {
                                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                    String str = LuckyMoneyPrepareUI.f137883x2;
                                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                                    g0Var2.c(11701, 4, 0, 0, Integer.valueOf(luckyMoneyPrepareUI.X6()), 6);
                                    com.tencent.mm.plugin.luckymoney.model.z4.o(luckyMoneyPrepareUI, 2, luckyMoneyPrepareUI.Z, luckyMoneyPrepareUI.f137935y0, true);
                                    luckyMoneyPrepareUI.f137925v.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.43.1
                                        public AnonymousClass1() {
                                        }

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            AnonymousClass43 anonymousClass43 = AnonymousClass43.this;
                                            View view22 = LuckyMoneyPrepareUI.this.f137925v;
                                            ArrayList arrayList2 = new ArrayList();
                                            ThreadLocal threadLocal2 = je0.c.f279565a;
                                            arrayList2.add(8);
                                            Collections.reverse(arrayList2);
                                            ie0.a.d(view22, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                            view22.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                            ie0.a.f(view22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$43$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                            LuckyMoneyPrepareUI.this.L6();
                                        }
                                    }, 100L);
                                }
                            });
                            ((ImageView) findViewById(R.id.j59)).setOnClickListener(new com.tencent.mm.wallet_core.ui.z1() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.44
                                public AnonymousClass44() {
                                }

                                @Override // com.tencent.mm.wallet_core.ui.z1
                                public void onRealClick(View view2) {
                                    LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                                    View view22 = luckyMoneyPrepareUI.f137925v;
                                    ArrayList arrayList2 = new ArrayList();
                                    ThreadLocal threadLocal2 = je0.c.f279565a;
                                    arrayList2.add(8);
                                    Collections.reverse(arrayList2);
                                    ie0.a.d(view22, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$44", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    view22.setVisibility(((Integer) arrayList2.get(0)).intValue());
                                    ie0.a.f(view22, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI$44", "onRealClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                    luckyMoneyPrepareUI.L6();
                                }
                            });
                            U6(i17, intent);
                        } else {
                            Map mapC = com.tencent.mm.sdk.platformtools.da.c(this.f137917s1, "msg", null);
                            if (mapC == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "luckymoneyPrepareUI onActivityResult values is null", null);
                                finish();
                                return;
                            }
                            String str = (String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid");
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onActivityResult] pay result", null);
                            if (j13.m.ma().ya().a(str)) {
                                g0Var.c(31063, str, 1, 1);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onActivityResult] need insert a local msg for luckymoney", null);
                                if (!com.tencent.mm.plugin.luckymoney.model.z4.C(this.f137917s1, stringExtra, 1)) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[onActivityResult] LuckyMoneyUtil.sendLocalMsg fail!", null);
                                    j13.m.ma().ya().b(str);
                                    g0Var.c(31063, str, 1, 2);
                                }
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "[onActivityResult] do not need insert a local msg for luckymoney, new xml has insert", null);
                            }
                            U6(i17, intent);
                            RedEnvSendWithEmoticonDataStruct redEnvSendWithEmoticonDataStruct = new RedEnvSendWithEmoticonDataStruct();
                            this.L1 = redEnvSendWithEmoticonDataStruct;
                            redEnvSendWithEmoticonDataStruct.f57018d = this.N1;
                            IEmojiInfo iEmojiInfo = this.J1;
                            String md52 = iEmojiInfo == null ? "" : iEmojiInfo.getMd5();
                            RedEnvSendWithEmoticonDataStruct redEnvSendWithEmoticonDataStruct2 = this.L1;
                            redEnvSendWithEmoticonDataStruct2.f57019e = redEnvSendWithEmoticonDataStruct2.b("emoticonMd5", md52, true);
                            this.L1.k();
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "Report RedEnvSendWithEmoticonDataStruct, Scene: %d, md5: %s", Integer.valueOf(this.N1), md52);
                            finish();
                        }
                        R6(intent != null ? intent.getStringExtra("key_trans_id") : "");
                        break;
                    }
                    break;
                case 2:
                    if (i17 == -1 && intent != null) {
                        String stringExtra2 = intent.getStringExtra("Select_Conv_User");
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 4, 0, 0, Integer.valueOf(X6()), 7, stringExtra2);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra2)) {
                            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.a6(stringExtra2.replaceAll(",", "|"), this.f137932x0, 1, "v1.0"));
                            break;
                        } else {
                            finish();
                            break;
                        }
                    } else if (i17 == 0) {
                        Intent intent2 = new Intent();
                        intent2.setClass(getContext(), LuckyMoneyMyRecordUI.class);
                        intent2.putExtra("key_username", getIntent().getStringExtra("key_username"));
                        intent2.putExtra("key_type", 1);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent2);
                        Collections.reverse(arrayList2);
                        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        break;
                    }
                    break;
                case 3:
                    if (intent != null && intent.hasExtra("result_data")) {
                        Bundle bundleExtra = intent.getBundleExtra("result_data");
                        if (bundleExtra == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "onActivityResult REQUEST_CODE_H5_PAY bundle is null", null);
                            break;
                        } else {
                            int iO = com.tencent.mm.sdk.platformtools.x8.O(bundleExtra.getString("payState", "2"), 0);
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPrepareUI", "onActivityResult REQUEST_CODE_H5_PAY payState is " + iO + ";STATE_H5_PAY_SUCC=0", null);
                            if (iO == 0) {
                                int i18 = this.Z;
                                j13.m.f276047q = i18;
                                if (this.V1) {
                                    if (this.W1) {
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 4);
                                    } else if (i18 != 1) {
                                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22237, 3);
                                    }
                                }
                                finish();
                                break;
                            }
                        }
                    }
                    break;
                case 4:
                    if (i17 == -1) {
                        R6(intent != null ? intent.getStringExtra("key_trans_id") : "");
                    }
                    finish();
                    break;
                case 5:
                    if (i17 != -1) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onActivityResult] REQUEST_CODE_PICK_ENVELOPE: cancel", null);
                        AppCompatActivity activity = getContext();
                        kotlin.jvm.internal.o.g(activity, "activity");
                        ((yn) d05.z.f207384a.a(activity).a(yn.class)).B3(false);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16822, 2);
                        break;
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[onActivityResult] REQUEST_CODE_PICK_ENVELOPE: ok", null);
                        this.f137931x.removeAllViews();
                        AppCompatActivity activity2 = getContext();
                        kotlin.jvm.internal.o.g(activity2, "activity");
                        ((yn) d05.z.f207384a.a(activity2).a(yn.class)).B3(true);
                        break;
                    }
                case 6:
                    if (i17 == -1) {
                        String stringExtra3 = intent.getStringExtra("Select_Contact");
                        this.E1 = stringExtra3;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "select user: %s", stringExtra3);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.E1)) {
                            x05.a.a(this.S, this.E1);
                            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                            String str2 = this.E1;
                            String str3 = this.D1;
                            ((o53.a) u0Var).getClass();
                            String strH = com.tencent.mm.wallet_core.ui.r1.h(nt0.x1.d(str2, str3), 8);
                            TextView textView = this.T;
                            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                            AppCompatActivity context = getContext();
                            float textSize = this.T.getTextSize();
                            ((w90.e) xVar).getClass();
                            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, strH, textSize));
                            this.S.setVisibility(0);
                            this.T.setVisibility(0);
                        }
                    }
                    E4(true, 0);
                    break;
            }
        } else if (i17 == -1) {
            String stringExtra4 = intent != null ? intent.getStringExtra("gif_md5") : "";
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra4)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "md5 == null go emoji capture failed!", null);
            } else {
                IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(stringExtra4);
                this.J1 = iEmojiInfoAa;
                l7(iEmojiInfoAa);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "go emoji capture failed!", null);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("KEY_FINISH_ACTIVITY_REASON", "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED");
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x018b  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        z5 z5Var = this.Y;
        ((LinkedList) z5Var.f139084a).clear();
        z5Var.f139087d = null;
        this.f137923u1.e();
        Dialog dialog = this.f137916s;
        if (dialog != null && dialog.isShowing()) {
            this.f137916s.dismiss();
        }
        if (this.F1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "commentfooter release", null);
            this.F1.h();
            this.F1.getClass();
            this.F1.a();
        }
        this.f137927v2.dead();
        this.f137896j2.dead();
        this.f137897k2.dead();
        if (this.X1) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_CUSTOM_ENVELOPE_ENTRANCE_INT_SYNC;
            rg0.j1.u().d().x(y2Var, Integer.valueOf(((Integer) r2VarD.m(y2Var, 0)).intValue() + 1));
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25925, 7, Integer.valueOf(this.f137887c2), Float.valueOf(this.f137886b2), this.f137894i.getEditText().getText(), this.f137892h.getEditText().getText());
        this.F.n();
        this.F.i(this.G);
        this.G = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.H);
        this.H = null;
        i13.k.f266231b = "";
        i13.k.f266232c = 0;
        i13.k.f266233d = 0;
        i13.k.f266234e = 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            View view = this.f137910q;
            if (view != null && view.isShown()) {
                View view2 = this.f137910q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return true;
            }
            WcPayKeyboard wcPayKeyboard = this.Z1;
            if (wcPayKeyboard != null && wcPayKeyboard.isShown()) {
                this.Z1.i();
                return true;
            }
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!this.I || this.E == null) {
            return;
        }
        this.F.n();
        View view = this.E;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPrepareUI", "onPause", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.I = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.I = false;
        addSceneEndListener(1970);
        Button button = this.f137904o;
        if (300 > 0) {
            WeakReference weakReference = new WeakReference(button);
            WeakReference weakReference2 = new WeakReference(this);
            ((rd5.t0) rd5.t0.f344539d).k(new tm4.h(weakReference2, weakReference, 0, "ViewId_Do_Luckymoney_Btn"), 300L, "wcpay_report_check_btn_no_response");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:446:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0295  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r26, int r27, java.lang.String r28, com.tencent.mm.modelbase.n1 r29) {
        /*
            Method dump skipped, instructions count: 1782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        removeSceneEndListener(1970);
    }

    public final void p7(boolean z16) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.A.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.E.getLayoutParams();
        int iB = is4.a.b(getContext(), 56);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "[updateSkinSelectedCellSize] using new skin", null);
            int iB2 = (int) ((com.tencent.mm.ui.nk.b(getContext()).x - is4.a.b(getContext(), 32)) * 0.2194f);
            layoutParams.height = iB2;
            layoutParams2.height = iB2;
        } else {
            layoutParams.height = iB;
            layoutParams2.height = iB;
        }
        this.A.setLayoutParams(layoutParams);
        this.E.setLayoutParams(layoutParams2);
    }

    public final void q7(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPrepareUI", "update view by mode: %s, %s", Integer.valueOf(this.Z), Integer.valueOf(i16));
        int i17 = this.Z;
        if (i16 == i17) {
            return;
        }
        z5 z5Var = this.Y;
        if (i17 == 0) {
            i13.k.f266234e = 1;
            this.P.setText(R.string.gls);
            this.Q.setVisibility(8);
            this.f137892h.setVisibility(0);
            this.R.setVisibility(0);
            this.f137913r.setVisibility(8);
            z5Var.e();
            z5Var.d(this.f137892h);
            z5Var.d(this.f137894i);
            z5Var.d(this.f137900m);
            int input = this.f137892h.getInput();
            double input2 = this.f137894i.getInput();
            this.f137894i.setType(this.Z);
            this.f137894i.setShowGroupIcon(false);
            this.f137894i.setTitle(getString(R.string.go9));
            if (input2 > 0.0d && input > 0) {
                this.f137894i.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input2 / input));
            }
            if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.f137908p1)) {
                this.f137894i.setMaxAmount(this.f137911q1.f136974y);
            } else {
                this.f137894i.setMaxAmount(this.f137911q1.f136960h);
            }
            m7(this.f137888d2);
        } else if (i17 == 1) {
            i13.k.f266234e = 2;
            this.P.setText(R.string.glr);
            this.Q.setVisibility(8);
            this.f137892h.setVisibility(0);
            this.R.setVisibility(0);
            this.f137913r.setVisibility(8);
            z5Var.e();
            z5Var.d(this.f137892h);
            z5Var.d(this.f137894i);
            z5Var.d(this.f137900m);
            int input3 = this.f137892h.getInput();
            double input4 = this.f137894i.getInput();
            this.f137894i.setType(this.Z);
            if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.f137908p1)) {
                this.f137894i.setMaxAmount(this.f137911q1.A);
            } else {
                this.f137894i.setMaxAmount(this.f137911q1.f136957e);
            }
            this.f137894i.setTitle(getString(R.string.go8));
            this.f137894i.setShowGroupIcon(true);
            if (i16 == 3 && input4 > 0.0d) {
                this.f137894i.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input4));
            } else if (input4 > 0.0d && input3 > 0) {
                this.f137894i.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input4 * input3));
            }
            m7(this.f137888d2);
        } else if (i17 == 3) {
            i13.k.f266234e = 3;
            this.P.setText(R.string.glp);
            this.Q.setVisibility(0);
            this.f137892h.setVisibility(8);
            this.R.setVisibility(8);
            this.f137913r.setVisibility(8);
            z5Var.e();
            z5Var.d((a6) this.Q);
            z5Var.d(this.f137894i);
            z5Var.d(this.f137900m);
            int input5 = this.f137892h.getInput();
            double input6 = this.f137894i.getInput();
            this.f137894i.setType(this.Z);
            this.f137894i.setShowGroupIcon(false);
            this.f137894i.setTitle(getString(R.string.go6));
            if (i16 == 0 && input6 > 0.0d && input5 > 0) {
                this.f137894i.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input6 * input5));
            } else if (input6 > 0.0d) {
                this.f137894i.setAmount(com.tencent.mm.wallet_core.ui.r1.o(input6));
            }
            if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.f137908p1)) {
                this.f137894i.setMaxAmount(this.f137911q1.f136974y);
            } else {
                this.f137894i.setMaxAmount(this.f137911q1.f136960h);
            }
            if (!this.U1) {
                this.Q.post(new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPrepareUI.14
                    public AnonymousClass14() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        LuckyMoneyPrepareUI luckyMoneyPrepareUI = LuckyMoneyPrepareUI.this;
                        TextView textView = (TextView) luckyMoneyPrepareUI.findViewById(R.id.j1h);
                        ImageView imageView = (ImageView) luckyMoneyPrepareUI.findViewById(R.id.j1e);
                        int left = (imageView.getLeft() - is4.a.b(luckyMoneyPrepareUI.getContext(), 8)) - (textView.getRight() + is4.a.b(luckyMoneyPrepareUI.getContext(), 52));
                        if (left > 0) {
                            luckyMoneyPrepareUI.T.setMaxWidth(left);
                        }
                    }
                });
                this.U1 = true;
            }
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_EXCLUSIVE_FIRST_BOOLEAN_SYNC;
            if (((Boolean) r2VarD.m(y2Var, Boolean.TRUE)).booleanValue()) {
                m7(getResources().getString(R.string.gl5));
                rg0.j1.u().d().x(y2Var, Boolean.FALSE);
            } else {
                m7(this.f137888d2);
            }
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.r(this.f137908p1)) {
            this.R.setVisibility(8);
        }
        E4(true, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(LuckyMoneyPrepareUIAccessibilityConfig.class);
        hashSet.add(ao.class);
        hashSet.add(yn.class);
    }
}
