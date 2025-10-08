package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.HKCashierJSApiPayResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import com.tencent.mm.autogen.mmdata.rpt.HbSessionReportStruct;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Map;
import java.util.Random;

@tw4.a(3)
/* loaded from: classes10.dex */
public class LuckyMoneyNewYearSendUI extends LuckyMoneyBaseUI {

    /* renamed from: z1 */
    public static final /* synthetic */ int f137692z1 = 0;
    public LuckyMoneyAutoScrollView A;
    public TextView B;
    public Button C;
    public String D;
    public int E;
    public String F;
    public int H;
    public String I;

    /* renamed from: J */
    public int f137693J;
    public LinkedList N;
    public ChatFooterPanel Q;
    public b R;
    public ViewGroup S;
    public View T;
    public IEmojiInfo U;
    public IEmojiInfo V;
    public HBReportNewStruct W;
    public HbSessionReportStruct X;
    public int Y;
    public int Z;

    /* renamed from: h */
    public View f137694h;

    /* renamed from: i */
    public ImageView f137695i;

    /* renamed from: l1 */
    public int f137696l1;

    /* renamed from: m */
    public View f137697m;

    /* renamed from: n */
    public TextView f137698n;

    /* renamed from: o */
    public View f137699o;

    /* renamed from: p */
    public BaseEmojiView f137700p;

    /* renamed from: p0 */
    public int f137701p0;

    /* renamed from: p1 */
    public int f137702p1;

    /* renamed from: q */
    public ImageView f137703q;

    /* renamed from: q1 */
    public long f137704q1;

    /* renamed from: r */
    public ImageView f137705r;

    /* renamed from: r1 */
    public boolean f137706r1;

    /* renamed from: s */
    public TextView f137707s;

    /* renamed from: s1 */
    public String f137708s1;

    /* renamed from: t */
    public LinearLayout f137709t;

    /* renamed from: t1 */
    public String f137710t1;

    /* renamed from: u */
    public MMAnimateView f137711u;

    /* renamed from: u1 */
    public final IListener f137712u1;

    /* renamed from: v */
    public TextView f137713v;

    /* renamed from: v1 */
    public final View.OnClickListener f137714v1;

    /* renamed from: w */
    public LinearLayout f137715w;

    /* renamed from: w1 */
    public int f137716w1;

    /* renamed from: x */
    public LinearLayout f137717x;

    /* renamed from: x0 */
    public int f137718x0;

    /* renamed from: x1 */
    public final kq.a f137719x1;

    /* renamed from: y */
    public TextView f137720y;

    /* renamed from: y0 */
    public int f137721y0;

    /* renamed from: y1 */
    public int f137722y1;

    /* renamed from: z */
    public TextView f137723z;
    public Dialog G = null;
    public boolean K = true;
    public int L = 0;
    public int M = 0;
    public int P = 0;

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUI$1 */
    public class AnonymousClass1 extends IListener<HKCashierJSApiPayResultEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -1594159370;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            HKCashierJSApiPayResultEvent hKCashierJSApiPayResultEvent = (HKCashierJSApiPayResultEvent) iEvent;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "hkCashierPayResultIListener callback", null);
            if (hKCashierJSApiPayResultEvent.f51775g.f212701a == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "hkCashierPayResultIListener callback paysucc", null);
                hKCashierJSApiPayResultEvent.f51775g.f212702b = 1;
                rd5.u0 u0Var = rd5.t0.f344539d;
                Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewYearSendUI$1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        LuckyMoneyNewYearSendUI.this.finish();
                    }
                };
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(runnable, 200L, false);
            }
            LuckyMoneyNewYearSendUI.this.f137712u1.dead();
            return true;
        }
    }

    public LuckyMoneyNewYearSendUI() {
        new com.tencent.mm.sdk.platformtools.q3();
        this.Y = 1;
        this.Z = 0;
        this.f137701p0 = 0;
        this.f137718x0 = 0;
        this.f137721y0 = 0;
        this.f137696l1 = 0;
        this.f137702p1 = 0;
        this.f137704q1 = 0L;
        this.f137706r1 = false;
        this.f137708s1 = "";
        this.f137710t1 = "";
        this.f137712u1 = new AnonymousClass1(com.tencent.mm.app.b0.f50648d);
        this.f137714v1 = new gg(this);
        this.f137716w1 = 0;
        this.f137719x1 = new dg(this);
        this.f137722y1 = 0;
    }

    public static void M6(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        int i16 = luckyMoneyNewYearSendUI.M;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 1) {
            if (!(luckyMoneyNewYearSendUI.L == 1)) {
                luckyMoneyNewYearSendUI.S6();
                return;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyNewYearSendUI.getContext(), 1, false);
            i1Var.f198461i = new ig(luckyMoneyNewYearSendUI);
            i1Var.f198469q = new jg(luckyMoneyNewYearSendUI);
            i1Var.u();
        }
    }

    public final void N6(int i16) {
        String md52;
        int type;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "doSend()", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 15, 3, 0, 1, 1);
        Dialog dialog = this.G;
        if (dialog == null) {
            this.G = com.tencent.mm.wallet_core.ui.b2.h(getContext(), true, new kg(this));
        } else if (!dialog.isShowing()) {
            this.G.show();
        }
        String strS = nt0.w1.s();
        IEmojiInfo iEmojiInfo = this.U;
        if (iEmojiInfo != null) {
            md52 = iEmojiInfo.getMd5();
            type = this.U.getType();
        } else {
            md52 = "";
            type = 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "doSend() mUniqueId:%s userConfirmJump:%s lastPayResult:%s mSendId:%s", this.f137710t1, Integer.valueOf(i16), Integer.valueOf(this.f137722y1), this.f137708s1);
        if (!this.f137706r1) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.x5(this.f137693J, this.I, com.tencent.mm.plugin.luckymoney.model.z4.j(strS), this.D, strS, nt0.w1.m(), this.E, md52, type, this.f137710t1, i16, this.f137722y1, this.f137708s1, null), false);
        } else {
            int i17 = this.f137693J;
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.m5(1, i17, i17, 3, this.I, this.D, com.tencent.mm.plugin.luckymoney.model.z4.l(), nt0.w1.s(), 2), false);
        }
    }

    public final void O6() {
        int iCurrentTimeMillis;
        this.f137701p0++;
        LinkedList linkedList = this.N;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "genRandomAmountIndex yearMessList is empty!", null);
            iCurrentTimeMillis = -1;
        } else {
            rg0.j1.i();
            int iH = rg0.j1.b().h();
            int size = this.N.size();
            iCurrentTimeMillis = (((int) (System.currentTimeMillis() % size)) + new Random(iH).nextInt(size)) % size;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "genRandomAmountIndex retRand:" + iCurrentTimeMillis, null);
        }
        this.P = iCurrentTimeMillis;
        if (iCurrentTimeMillis >= 0 && iCurrentTimeMillis < this.N.size()) {
            this.f137693J = ((com.tencent.mm.plugin.luckymoney.model.s4) this.N.get(this.P)).f136877a;
            this.I = ((com.tencent.mm.plugin.luckymoney.model.s4) this.N.get(this.P)).f136878b;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "mSelectIndex:" + this.P + " randomAmount:" + this.f137693J + " randomWishing:" + this.I, null);
        this.A.setFinalText(com.tencent.mm.wallet_core.ui.r1.o(((double) this.f137693J) / 100.0d));
        T6(false);
        this.A.setFocusable(false);
        this.A.setContentDescription("");
        LuckyMoneyAutoScrollView luckyMoneyAutoScrollView = this.A;
        luckyMoneyAutoScrollView.f137283y = new mg(this);
        com.tencent.mm.sdk.platformtools.x3.h(new j(luckyMoneyAutoScrollView));
    }

    public final void P6(int i16) {
        int i17 = this.M;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 0) {
            this.f137695i.setVisibility(0);
            View view = this.f137697m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f137699o;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f137695i.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "exchangeExpressionState() state:%s", Integer.valueOf(i16));
        if (i16 == 0) {
            View view3 = this.f137697m;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137698n.setText(R.string.gj7);
            View view4 = this.f137699o;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (i16 == 1) {
            View view5 = this.f137697m;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f137699o;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137703q.setVisibility(0);
            this.f137700p.setVisibility(8);
            this.f137705r.setVisibility(8);
            this.f137707s.setVisibility(8);
            this.f137709t.setVisibility(8);
            return;
        }
        if (i16 == 2) {
            if (this.V != null) {
                HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
                this.W = hBReportNewStruct;
                hBReportNewStruct.f55579d = 4L;
                hBReportNewStruct.k();
            }
            this.V = this.U;
            int i18 = this.Z;
            if (i18 == 0) {
                com.tencent.mm.feature.emoji.api.j6 j6Var = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                IEmojiInfo iEmojiInfo = this.U;
                ((com.tencent.mm.feature.emoji.z1) j6Var).getClass();
                if (ru1.m.j(iEmojiInfo)) {
                    this.Y = 2;
                } else {
                    com.tencent.mm.feature.emoji.api.j6 j6Var2 = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                    IEmojiInfo iEmojiInfo2 = this.U;
                    ((com.tencent.mm.feature.emoji.z1) j6Var2).getClass();
                    if (ru1.m.o(iEmojiInfo2)) {
                        this.Y = 4;
                    } else {
                        this.Y = 3;
                    }
                }
            } else if (i18 == 1) {
                this.Y = 2;
                this.f137718x0++;
            } else if (i18 == 2) {
                com.tencent.mm.feature.emoji.api.j6 j6Var3 = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                IEmojiInfo iEmojiInfo3 = this.U;
                ((com.tencent.mm.feature.emoji.z1) j6Var3).getClass();
                if (ru1.m.j(iEmojiInfo3)) {
                    this.Y = 2;
                    this.f137702p1++;
                } else {
                    com.tencent.mm.feature.emoji.api.j6 j6Var4 = (com.tencent.mm.feature.emoji.api.j6) bv4.n0.c(com.tencent.mm.feature.emoji.api.j6.class);
                    IEmojiInfo iEmojiInfo4 = this.U;
                    ((com.tencent.mm.feature.emoji.z1) j6Var4).getClass();
                    if (ru1.m.o(iEmojiInfo4)) {
                        this.Y = 4;
                        this.f137696l1++;
                    } else {
                        this.Y = 3;
                        this.f137721y0++;
                    }
                }
            }
            View view7 = this.f137697m;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view8 = this.f137699o;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137703q.setVisibility(8);
            this.f137700p.setVisibility(0);
            this.f137705r.setVisibility(0);
            this.f137707s.setVisibility(8);
            this.f137709t.setVisibility(8);
            return;
        }
        if (i16 == 3) {
            View view9 = this.f137697m;
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view10 = this.f137699o;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137703q.setVisibility(8);
            this.f137700p.setVisibility(8);
            this.f137705r.setVisibility(8);
            this.f137707s.setVisibility(0);
            this.f137709t.setVisibility(8);
            return;
        }
        if (i16 != 4) {
            if (i16 != 5) {
                return;
            }
            View view11 = this.f137697m;
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f137698n.setText(R.string.gm1);
            View view12 = this.f137699o;
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(8);
            Collections.reverse(arrayList12);
            ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view12, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view13 = this.f137697m;
        ArrayList arrayList13 = new ArrayList();
        ThreadLocal threadLocal7 = je0.c.f279565a;
        arrayList13.add(8);
        Collections.reverse(arrayList13);
        ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
        ie0.a.f(view13, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view14 = this.f137699o;
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(0);
        Collections.reverse(arrayList14);
        ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
        ie0.a.f(view14, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI", "exchangeExpressionState", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f137703q.setVisibility(8);
        this.f137700p.setVisibility(8);
        this.f137705r.setVisibility(8);
        this.f137707s.setVisibility(8);
        this.f137709t.setVisibility(0);
        this.f137711u.setImageResource(R.raw.lucky_money_newyear_creat_loading);
    }

    public final void Q6(int i16) {
        HbSessionReportStruct hbSessionReportStruct = new HbSessionReportStruct();
        this.X = hbSessionReportStruct;
        hbSessionReportStruct.f55580d = i16;
        hbSessionReportStruct.f55581e = this.Y;
        hbSessionReportStruct.f55582f = this.f137701p0;
        hbSessionReportStruct.f55583g = this.f137718x0;
        hbSessionReportStruct.f55584h = this.f137721y0;
        hbSessionReportStruct.f55587k = this.f137696l1;
        hbSessionReportStruct.f55585i = this.f137702p1;
        IEmojiInfo iEmojiInfo = this.U;
        hbSessionReportStruct.f55586j = hbSessionReportStruct.b("EmoticonMd5", iEmojiInfo == null ? "" : iEmojiInfo.getMd5(), true);
        this.X.k();
    }

    public final void R6(String str) {
        IEmojiInfo iEmojiInfoAa = ((com.tencent.mm.feature.emoji.r1) ((com.tencent.mm.feature.emoji.api.g6) bv4.n0.c(com.tencent.mm.feature.emoji.api.g6.class))).aa(str);
        this.U = iEmojiInfoAa;
        this.f137700p.setEmojiInfo(iEmojiInfoAa);
        P6(2);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_NEW_YEAR_LAST_SEND_EMOJI_MD5_STRING, str);
    }

    public final void S6() {
        HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
        this.W = hBReportNewStruct;
        hBReportNewStruct.f55579d = 10L;
        hBReportNewStruct.k();
        this.Z = 2;
        this.R.show();
        int i16 = ChatFooterPanel.f179466e;
        int i17 = this.L;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i17 == 1) {
            this.Q.setHBScene(4);
        } else {
            this.Q.setHBScene(1);
        }
        h23.j.c("", this.S, this.Q, 0, new hg(this));
    }

    public final void T6(boolean z16) {
        this.C.setClickable(z16);
        if (z16) {
            if (this.C.getBackground() != null && this.C.getBackground().mutate() != null) {
                this.C.getBackground().mutate().setAlpha(255);
            }
            this.C.setTextColor(getResources().getColor(R.color.xh));
            return;
        }
        if (this.C.getBackground() != null && this.C.getBackground().mutate() != null) {
            this.C.getBackground().mutate().setAlpha(128);
        }
        this.C.setTextColor(getResources().getColor(R.color.xi));
    }

    public void U6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "ljd:updateView", null);
        LinkedList linkedList = this.N;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "ljd:year mess list is not valid!", null);
            this.f137715w.setVisibility(8);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "ljd:year mess list is valid!", null);
            this.f137715w.setVisibility(0);
        }
        this.B.setTextSize(1, 21.0f);
        this.f137713v.setTextSize(1, 15.0f);
        this.A.c(getResources().getDimensionPixelOffset(R.dimen.a58), getResources().getDimensionPixelOffset(R.dimen.a56));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.a50);
        this.A.setLayoutParams(layoutParams);
        this.A.invalidate();
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f137715w.getLayoutParams();
        layoutParams2.topMargin = getResources().getDimensionPixelOffset(R.dimen.a52);
        this.f137715w.setLayoutParams(layoutParams2);
        this.f137715w.invalidate();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bus;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setActionbarColor(-839716110);
        setContentViewVisibility(8);
        this.f137694h = findViewById(R.id.j4q);
        this.f137713v = (TextView) findViewById(R.id.iy4);
        this.A = (LuckyMoneyAutoScrollView) findViewById(R.id.j3c);
        this.B = (TextView) findViewById(R.id.j4a);
        Button button = (Button) findViewById(R.id.j43);
        this.C = button;
        View.OnClickListener onClickListener = this.f137714v1;
        button.setOnClickListener(onClickListener);
        ((ImageView) findViewById(R.id.j46)).setOnClickListener(onClickListener);
        this.f137695i = (ImageView) findViewById(R.id.j3p);
        this.f137697m = findViewById(R.id.j3n);
        this.f137698n = (TextView) findViewById(R.id.j3o);
        ((ImageView) findViewById(R.id.j3g)).setOnClickListener(onClickListener);
        ((TextView) findViewById(R.id.j3o)).setOnClickListener(onClickListener);
        this.f137699o = findViewById(R.id.j3m);
        BaseEmojiView baseEmojiView = (BaseEmojiView) findViewById(R.id.j3f);
        this.f137700p = baseEmojiView;
        baseEmojiView.setOnClickListener(onClickListener);
        ImageView imageView = (ImageView) findViewById(R.id.j3k);
        this.f137705r = imageView;
        imageView.setOnClickListener(onClickListener);
        this.f137703q = (ImageView) findViewById(R.id.j3j);
        TextView textView = (TextView) findViewById(R.id.j41);
        this.f137707s = textView;
        textView.setOnClickListener(onClickListener);
        this.f137709t = (LinearLayout) findViewById(R.id.j3e);
        this.f137711u = (MMAnimateView) findViewById(R.id.im5);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.j40);
        this.f137715w = linearLayout;
        linearLayout.setOnClickListener(onClickListener);
        this.R = new b(this);
        View viewInflate = getLayoutInflater().inflate(R.layout.buc, (ViewGroup) null);
        this.T = viewInflate;
        this.R.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        this.T.findViewById(R.id.j0q).setOnClickListener(new eg(this));
        this.R.f138091f = new fg(this);
        this.S = (ViewGroup) this.T.findViewById(R.id.j0s);
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(getContext());
        this.Q = chatFooterPanelAa;
        chatFooterPanelAa.setTalkerName(this.D);
        h23.j.b(this.Q);
        this.f137717x = (LinearLayout) findViewById(R.id.j3q);
        this.f137720y = (TextView) findViewById(R.id.j22);
        this.f137723z = (TextView) findViewById(R.id.j21);
        if (this.f137706r1) {
            this.f137717x.setVisibility(4);
            this.f137694h.setBackgroundResource(R.drawable.c_n);
            this.f137720y.setVisibility(0);
            this.f137723z.setVisibility(4);
            this.f137713v.setVisibility(8);
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.plugin.luckymoney.model.q5 q5Var;
        RealnameGuideHelper realnameGuideHelper;
        if (i16 != 1) {
            if (i16 == 5) {
                if (intent == null || !intent.hasExtra("result_data")) {
                    return;
                }
                Bundle bundleExtra = intent.getBundleExtra("result_data");
                if (bundleExtra == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "onActivityResult REQUEST_CODE_H5_PAY bundle is null", null);
                    return;
                }
                int iO = com.tencent.mm.sdk.platformtools.x8.O(bundleExtra.getString("payState", "2"), 0);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "onActivityResult REQUEST_CODE_H5_PAY payState is " + iO, null);
                if (iO == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 15, 3, 0, 1, 2);
                    finish();
                    return;
                }
                return;
            }
            if (i16 != 1111) {
                return;
            }
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "go emoji capture failed!", null);
                return;
            }
            if (intent != null) {
                this.f137704q1 = intent.getLongExtra("key_enter_time", 0L);
            }
            if (com.tencent.mm.sdk.platformtools.x8.B0(this.f137704q1, 0L)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "mTimeEnter == 0L go emoji capture failed!", null);
                return;
            }
            P6(4);
            T6(false);
            kq.e eVar = kq.e.f293510a;
            long j16 = this.f137704q1;
            kq.a callback = this.f137719x1;
            kotlin.jvm.internal.o.g(callback, "callback");
            ah0.v.V(new kq.c(j16, callback));
            return;
        }
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "do pay success!", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 15, 3, 0, 1, 2);
            boolean z16 = (intent == null || !intent.hasExtra("key_realname_guide_helper") || (realnameGuideHelper = (RealnameGuideHelper) intent.getParcelableExtra("key_realname_guide_helper")) == null) ? false : !realnameGuideHelper.a(this, null, new cg(this), null);
            if (this.U == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "dealXmlAddEmojiInfo() mEmojiInfo == null", null);
            } else {
                try {
                    int iIndexOf = this.F.indexOf("<wcpayinfo>");
                    if (iIndexOf > 0 && iIndexOf < this.F.length()) {
                        StringBuilder sb6 = new StringBuilder();
                        IEmojiInfo emojiInfo = this.U;
                        if (emojiInfo == null) {
                            ((com.tencent.mm.feature.emoji.k0) ((com.tencent.mm.feature.emoji.api.v5) bv4.n0.c(com.tencent.mm.feature.emoji.api.v5.class))).getClass();
                            emojiInfo = new EmojiInfo();
                        }
                        i13.l.a(sb6, emojiInfo, 0);
                        StringBuilder sb7 = new StringBuilder(this.F.substring(0, iIndexOf));
                        String strTrim = this.F.substring(iIndexOf).trim();
                        sb7.append((CharSequence) sb6);
                        sb7.append(strTrim);
                        this.F = sb7.toString();
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "dealXmlAddEmojiInfo() success", null);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "dealXmlAddEmojiInfo() Exception:%s", e16.getMessage());
                }
            }
            Map mapC = com.tencent.mm.sdk.platformtools.da.c(this.F, "msg", null);
            if (mapC == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "luckymoneyNewYearSendUI onActivityResult values is null", null);
                finish();
                return;
            }
            if (j13.m.ma().ya().a((String) mapC.get(".msg.appmsg.wcpayinfo.paymsgid"))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "sendLocalMsg() for hb! mMsgXml:%s", this.F);
                com.tencent.mm.plugin.luckymoney.model.z4.C(this.F, this.D, 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "it is a duplicate msg", null);
            }
            if (!z16) {
                finish();
            }
            HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
            this.W = hBReportNewStruct;
            int i18 = this.Y;
            if (i18 == 1) {
                hBReportNewStruct.f55579d = 8L;
            } else if (i18 == 2) {
                hBReportNewStruct.f55579d = 6L;
            } else if (i18 == 3) {
                hBReportNewStruct.f55579d = 7L;
            } else if (i18 == 4) {
                hBReportNewStruct.f55579d = 14L;
            }
            hBReportNewStruct.k();
            Q6(1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "do pay cancel or failed!", null);
        }
        String strS = nt0.w1.s();
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onActivityResult() resultCode == RESULT_OK", null);
            this.f137722y1 = 1;
            String str = this.f137708s1;
            String str2 = this.f137710t1;
            String str3 = this.D;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str, str2, 1, strS, str3 == null ? "" : str3);
        } else {
            if (intent != null) {
                this.f137722y1 = intent.getIntExtra("key_pay_reslut_type", 3);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "doNetSceneLuckyMoneyReport() data == null", null);
                this.f137722y1 = 3;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onActivityResult() resultCode != RESULT_OK  payType:%s", Integer.valueOf(this.f137722y1));
            String str4 = this.f137708s1;
            String str5 = this.f137710t1;
            int i19 = this.f137722y1;
            String str6 = this.D;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            q5Var = new com.tencent.mm.plugin.luckymoney.model.q5(str4, str5, i19, strS, str6 == null ? "" : str6);
        }
        rg0.j1.n().f345592b.g(q5Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Q6(2);
        finish();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "lucky send ui create", null);
        this.D = getIntent().getStringExtra("key_username");
        this.E = getIntent().getIntExtra("key_way", 0);
        this.H = getIntent().getIntExtra("pay_channel", -1);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.D)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNewYearSendUI", "name null finish", null);
            finish();
        }
        this.f137706r1 = com.tencent.mm.plugin.luckymoney.model.z4.s();
        initView();
        boolean z16 = this.f137706r1;
        IListener iListener = this.f137712u1;
        if (z16) {
            doSceneProgress(new a23.f());
            iListener.alive();
        } else {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.k5(8, "v1.0", ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0)).intValue()));
            iListener.dead();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13079, 1, 1);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Dialog dialog = this.G;
        if (dialog != null && dialog.isShowing()) {
            this.G.dismiss();
        }
        if (this.Q != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "commentfooter release", null);
            this.Q.h();
            this.Q.getClass();
            this.Q.a();
        }
        kq.e.f293510a.b(this.f137704q1, this.f137719x1);
        this.f137712u1.dead();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.k5) {
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.plugin.luckymoney.model.k5 k5Var = (com.tencent.mm.plugin.luckymoney.model.k5) n1Var;
                this.f137693J = k5Var.f136744m;
                this.I = k5Var.f136742h;
                int i18 = k5Var.f136757z;
                this.L = i18;
                this.M = k5Var.A;
                this.f137710t1 = k5Var.f136750s;
                this.N = k5Var.D;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "enableSelfIe is %s", Integer.valueOf(i18));
                O6();
                U6();
                String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_NEW_YEAR_LAST_SEND_EMOJI_MD5_STRING, "");
                if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    P6(0);
                } else {
                    R6(str2);
                }
                setContentViewVisibility(0);
                com.tencent.mm.plugin.luckymoney.model.z4.B(this.f137694h, null);
                return true;
            }
            finish();
        } else if (n1Var instanceof a23.f) {
            if (i16 == 0 && i17 == 0) {
                a23.f fVar = (a23.f) n1Var;
                int i19 = fVar.f805p;
                if (i19 == 1) {
                    this.f137693J = fVar.f802m;
                    this.I = fVar.f803n;
                    this.N = fVar.f806q;
                    O6();
                    U6();
                    setContentViewVisibility(0);
                    com.tencent.mm.plugin.luckymoney.model.z4.B(this.f137694h, null);
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "hk sceneSwitch is %d", Integer.valueOf(i19));
                finish();
            } else {
                finish();
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.m5) {
            Dialog dialog = this.G;
            if (dialog != null && dialog.isShowing()) {
                this.G.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                String str3 = ((com.tencent.mm.plugin.luckymoney.model.m5) n1Var).f136798h;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "payUrl is null", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "payUrl is not null", null);
                    com.tencent.mm.wallet_core.ui.r1.Z(getContext(), str3, false, 5);
                }
            }
        } else if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.u5) {
            Dialog dialog2 = this.G;
            if (dialog2 != null && dialog2.isShowing()) {
                this.G.dismiss();
            }
            if (i16 == 0 && i17 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "send hb success!", null);
                com.tencent.mm.plugin.luckymoney.model.u5 u5Var = (com.tencent.mm.plugin.luckymoney.model.u5) n1Var;
                this.F = u5Var.f136938m;
                PayInfo payInfo = new PayInfo();
                payInfo.f181654m = u5Var.f136937i;
                payInfo.f181649e = 37;
                payInfo.f181651g = this.H;
                mq4.z.e(this, payInfo, 1);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "send hb failed!", null);
        } else {
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.x5) {
                Dialog dialog3 = this.G;
                if (dialog3 != null && dialog3.isShowing()) {
                    this.G.dismiss();
                }
                if (i16 != 0 || i17 != 0) {
                    if (i17 == 268502454) {
                        tw4.e1.s(this, str, "", new ag(this, n1Var));
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewYearSendUI", "send hb failed!", null);
                    this.f137722y1 = 2;
                    if (TextUtils.isEmpty(str)) {
                        str = getString(R.string.l0g);
                    }
                    setContentViewVisibility(4);
                    tw4.e1.F(this, str, null, false, new bg(this, this));
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "send hb success!", null);
                com.tencent.mm.plugin.luckymoney.model.x5 x5Var = (com.tencent.mm.plugin.luckymoney.model.x5) n1Var;
                this.F = x5Var.f136987m;
                this.f137708s1 = x5Var.f136985h;
                if (x5Var.isJumpRemind()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "onSceneEnd() NetScenePrepareNewYearLuckyMoney show JumpRemind Alert", null);
                    x5Var.f136535f.h(this, new zf(this));
                    return true;
                }
                PayInfo payInfo2 = new PayInfo();
                payInfo2.f181654m = x5Var.f136986i;
                payInfo2.f181649e = 37;
                payInfo2.f181651g = this.H;
                mq4.z.e(this, payInfo2, 1);
                return true;
            }
            if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.q5) {
                return true;
            }
        }
        return false;
    }
}
