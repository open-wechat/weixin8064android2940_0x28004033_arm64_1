package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RefreshLuckyMoneyEnvelopeListEvent;
import com.tencent.mm.plugin.luckymoney.scaledLayout.ScaleLayoutManager;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.em3;
import wq4.fm3;
import wq4.fx3;
import wq4.ja5;
import wq4.le3;

@tw4.a(1)
/* loaded from: classes10.dex */
public class LuckyMoneyPickEnvelopeUI extends MMActivity {

    /* renamed from: r1 */
    public static final /* synthetic */ int f137855r1 = 0;
    public String B;
    public Dialog C;
    public View D;
    public com.tencent.mm.plugin.luckymoney.scaledLayout.b E;
    public Button F;
    public TextView G;
    public LinkedList H;
    public androidx.recyclerview.widget.t2 I;
    public String K;
    public String L;
    public String M;
    public String N;
    public long P;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;

    /* renamed from: i */
    public View f137861i;

    /* renamed from: m */
    public LuckyMoneyEnvelopeTouchRecyclerView f137863m;

    /* renamed from: n */
    public ScaleLayoutManager f137864n;

    /* renamed from: o */
    public dm f137865o;

    /* renamed from: p */
    public View f137866p;

    /* renamed from: q */
    public RecyclerView f137869q;

    /* renamed from: r */
    public GridLayoutManager f137871r;

    /* renamed from: s */
    public dm f137872s;

    /* renamed from: t */
    public View f137873t;

    /* renamed from: y0 */
    public fx3 f137880y0;

    /* renamed from: e */
    public boolean f137857e = false;

    /* renamed from: f */
    public boolean f137858f = false;

    /* renamed from: g */
    public boolean f137859g = false;

    /* renamed from: h */
    public int f137860h = 0;

    /* renamed from: u */
    public final List f137874u = new ArrayList();

    /* renamed from: v */
    public boolean f137875v = false;

    /* renamed from: w */
    public int f137876w = -1;

    /* renamed from: x */
    public int f137877x = -1;

    /* renamed from: y */
    public boolean f137879y = false;

    /* renamed from: z */
    public boolean f137881z = false;
    public int A = 0;

    /* renamed from: J */
    public boolean f137856J = true;
    public boolean Q = false;
    public boolean Z = false;

    /* renamed from: p0 */
    public boolean f137867p0 = false;

    /* renamed from: x0 */
    public ja5 f137878x0 = null;

    /* renamed from: l1 */
    public boolean f137862l1 = false;

    /* renamed from: p1 */
    public final IListener f137868p1 = new AnonymousClass6(com.tencent.mm.app.b0.f50648d);

    /* renamed from: q1 */
    public boolean f137870q1 = false;

    /* renamed from: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI$6 */
    public class AnonymousClass6 extends IListener<RefreshLuckyMoneyEnvelopeListEvent> {
        public AnonymousClass6(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 220103977;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            com.tencent.mm.sdk.platformtools.x3.h(new sl(this));
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void K6(com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI r11) {
        /*
            r11.getClass()
            java.lang.String r0 = "MicroMsg.LuckyMoneyPickEnvelopeUI"
            java.lang.String r1 = "[doCancel]"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            int r0 = r11.f137876w
            if (r0 < 0) goto L26
            java.util.List r1 = r11.f137874u
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            if (r0 >= r2) goto L26
            int r0 = r11.f137876w
            java.lang.Object r0 = r1.get(r0)
            com.tencent.mm.plugin.luckymoney.ui.em r0 = (com.tencent.mm.plugin.luckymoney.ui.em) r0
            wq4.em3 r0 = r0.f138238b
            java.lang.String r0 = r0.f398298f
            goto L28
        L26:
            java.lang.String r0 = ""
        L28:
            r5 = r0
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r1 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r11.f137877x
            int r2 = r2 + 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r11.f137876w
            int r3 = r3 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = r11.L
            java.lang.String r6 = r11.K
            com.tencent.mm.plugin.luckymoney.ui.dm r7 = r11.f137865o
            int r7 = r7.getItemCount()
            int r7 = r7 + (-1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            int r8 = r11.R6()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r9 = r11.b7()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r10 = r11.a7()
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            r2 = 18892(0x49cc, float:2.6473E-41)
            r0.c(r2, r1)
            java.lang.String r1 = r11.N
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L93
            java.lang.String r1 = r11.N
            r2 = 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            long r3 = r11.P
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r5 = r5 - r3
            r3 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 / r3
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            r2 = 22104(0x5658, float:3.0974E-41)
            r0.c(r2, r1)
        L93:
            r0 = 0
            r11.setResult(r0)
            r11.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI.K6(com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI):void");
    }

    public static em3 L6(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, String str) {
        String str2;
        Iterator it = ((ArrayList) luckyMoneyPickEnvelopeUI.f137874u).iterator();
        while (it.hasNext()) {
            em emVar = (em) it.next();
            em3 em3Var = emVar.f138238b;
            if (em3Var != null && (str2 = em3Var.f398298f) != null && str2.equals(str)) {
                return emVar.f138238b;
            }
        }
        return null;
    }

    public static void M6(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "thumbMode doSelectItem newPos: %s lastSelect\uff1a%s", Integer.valueOf(i16), Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w));
        if (i16 == luckyMoneyPickEnvelopeUI.f137876w || i16 < 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) luckyMoneyPickEnvelopeUI.f137874u;
        if (i16 < arrayList.size()) {
            em emVar = (em) arrayList.get(i16);
            em3 em3Var = emVar.f138238b;
            if (em3Var != null && (em3Var.f398301i == 1 || em3Var.f398305p == 1)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "expired: %s", Integer.valueOf(i16));
                int i17 = luckyMoneyPickEnvelopeUI.f137876w;
                if (i17 < 0 || i17 >= arrayList.size()) {
                    return;
                }
                ((em) arrayList.get(luckyMoneyPickEnvelopeUI.f137876w)).f138237a = false;
                luckyMoneyPickEnvelopeUI.d7(luckyMoneyPickEnvelopeUI.f137876w, false);
                luckyMoneyPickEnvelopeUI.f137876w = -1;
                return;
            }
            if (emVar.f138239c) {
                luckyMoneyPickEnvelopeUI.f137876w = -2;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do select pos: %s", Integer.valueOf(i16));
                int i18 = luckyMoneyPickEnvelopeUI.f137876w;
                if (i18 >= 0 && i18 < arrayList.size()) {
                    ((em) arrayList.get(luckyMoneyPickEnvelopeUI.f137876w)).f138237a = false;
                    luckyMoneyPickEnvelopeUI.d7(luckyMoneyPickEnvelopeUI.f137876w, false);
                }
                emVar.f138237a = true;
                luckyMoneyPickEnvelopeUI.f137876w = i16;
                luckyMoneyPickEnvelopeUI.d7(i16, true);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "thumb mode finalSelect: %s", Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w));
        }
    }

    public static void N6(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, String str) {
        luckyMoneyPickEnvelopeUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do delete show source: %s", str);
        luckyMoneyPickEnvelopeUI.C = tw4.e1.N(luckyMoneyPickEnvelopeUI.getContext(), null, 3, R.style.i6, luckyMoneyPickEnvelopeUI.getString(R.string.ggc), true, false, new al(luckyMoneyPickEnvelopeUI));
        new com.tencent.mm.plugin.luckymoney.model.c(str).j().s(new cl(luckyMoneyPickEnvelopeUI, str));
    }

    public final void O6(em3 em3Var) {
        em3 em3Var2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "click confirm: %s", Integer.valueOf(this.f137876w));
        List list = this.f137874u;
        if (em3Var != null) {
            String str = !com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398298f) ? em3Var.f398298f : "0";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "thumbMode click confirm: %s", str);
            P6(str);
        } else {
            int i16 = this.f137876w;
            if (i16 >= 0 && i16 < ((ArrayList) list).size()) {
                em emVar = (em) ((ArrayList) list).get(this.f137876w);
                if (emVar.f138237a && (em3Var2 = emVar.f138238b) != null) {
                    String str2 = em3Var2.f398298f;
                    if (em3Var2.f398304o == 3) {
                        String str3 = em3Var2.D;
                        int i17 = this.f137876w;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do doCheckAndUseTimeLimitPromo: %s", str2);
                        this.C = tw4.e1.N(getContext(), null, 3, R.style.i6, getString(R.string.gk8), true, false, new sk(this));
                        new com.tencent.mm.plugin.luckymoney.model.a(str2, str3).j().s(new tk(this, str2, i17)).m(this);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22104, emVar.f138238b.f398298f, 3);
                    } else {
                        P6(str2);
                    }
                }
            }
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(16822, 3);
        int i18 = this.f137876w;
        if (i18 < 0 || i18 >= ((ArrayList) list).size()) {
            return;
        }
        g0Var.c(18892, 1, Integer.valueOf(this.f137877x + 1), Integer.valueOf(this.f137876w + 1), this.L, ((em) ((ArrayList) list).get(this.f137876w)).f138238b.f398298f, this.K, Integer.valueOf(this.f137865o.getItemCount() - 1), Integer.valueOf(R6()), Integer.valueOf(b7()), a7());
    }

    public final void P6(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do confirm source: %s", str);
        this.C = tw4.e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, false, new xk(this));
        ma5.g gVarJ = new com.tencent.mm.plugin.luckymoney.model.b(str).j();
        gVarJ.m(this);
        gVarJ.s(new zk(this, str));
    }

    public final void Q6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "do get show source: %s, %s", Boolean.valueOf(z16), this.B);
        if (z16) {
            this.B = "";
        }
        this.C = tw4.e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, false, new tl(this));
        this.f137881z = true;
        com.tencent.mm.plugin.luckymoney.model.j0 j0VarG = com.tencent.mm.plugin.luckymoney.model.j0.g();
        j0VarG.f200528c = new com.tencent.mm.plugin.luckymoney.model.h(this.B, 1);
        j0VarG.c(new ul(this, z16), true);
    }

    public final int R6() {
        return this.f137860h == 1 ? 2 : 1;
    }

    public final String S6() {
        int i16 = this.f137876w;
        if (i16 < 0) {
            return "";
        }
        List list = this.f137874u;
        if (i16 >= ((ArrayList) list).size()) {
            return "";
        }
        if (((em) ((ArrayList) list).get(this.f137876w)).f138238b == null) {
            return "";
        }
        return ((em) ((ArrayList) list).get(this.f137876w)).f138238b.f398298f;
    }

    public ja5 T6() {
        if (this.f137878x0 == null) {
            this.f137878x0 = com.tencent.mm.plugin.luckymoney.model.z4.n();
        }
        return this.f137878x0;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean U6() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI.U6():boolean");
    }

    public final void V6(boolean z16) throws Resources.NotFoundException {
        Drawable drawableE;
        Drawable drawableE2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "initActionBarModeSwitch\uff0c mViewMode: %s isInitial:%s", Integer.valueOf(this.f137860h), Boolean.valueOf(z16));
        if (this.f137857e) {
            return;
        }
        if (getSupportActionBar() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "getSupportActionBar() == null", null);
            return;
        }
        View viewJ = getSupportActionBar().j();
        if (viewJ == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "actionBarCustomView() == null", null);
            return;
        }
        View viewFindViewById = viewJ.findViewById(R.id.oct);
        TextView textView = (TextView) viewJ.findViewById(android.R.id.text1);
        WeImageView weImageView = (WeImageView) viewJ.findViewById(R.id.ocr);
        if (viewFindViewById == null || textView == null || weImageView == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "subview == null", null);
            return;
        }
        if (!z16) {
            if (this.f137860h == 1) {
                viewFindViewById.setContentDescription(getResources().getString(R.string.lf9));
                drawableE = com.tencent.mm.ui.gk.e(getContext(), R.raw.lucky_money_pick_top_title_icon_thumb, getResources().getColor(R.color.FG_0));
            } else {
                viewFindViewById.setContentDescription(getResources().getString(R.string.lf8));
                drawableE = com.tencent.mm.ui.gk.e(getContext(), R.raw.lucky_money_pick_top_title_icon_normal, getResources().getColor(R.color.FG_0));
            }
            weImageView.setImageDrawable(drawableE);
            return;
        }
        textView.setPadding(0, 0, 0, 0);
        textView.setTextColor(getResources().getColor(R.color.FG_0));
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
        viewFindViewById.setPadding(iB2, iB, iB2, iB);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.height = -2;
        viewFindViewById.setLayoutParams(layoutParams);
        if (com.tencent.mm.ui.oj.C()) {
            viewFindViewById.setBackgroundResource(R.drawable.amr);
        } else {
            viewFindViewById.setBackgroundResource(R.drawable.ams);
        }
        viewFindViewById.setOnClickListener(new ml(this));
        viewFindViewById.post(new nl(this, viewFindViewById));
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) weImageView.getLayoutParams();
        layoutParams2.height = com.tencent.mm.ui.lk.a(getContext(), 16);
        layoutParams2.width = com.tencent.mm.ui.lk.a(getContext(), 16);
        layoutParams2.rightMargin = com.tencent.mm.ui.lk.a(getContext(), 4);
        weImageView.setLayoutParams(layoutParams2);
        if (this.f137860h == 1) {
            viewFindViewById.setContentDescription(getResources().getString(R.string.lf9));
            drawableE2 = com.tencent.mm.ui.gk.e(getContext(), R.raw.lucky_money_pick_top_title_icon_thumb, getResources().getColor(R.color.FG_0));
        } else {
            viewFindViewById.setContentDescription(getResources().getString(R.string.lf8));
            drawableE2 = com.tencent.mm.ui.gk.e(getContext(), R.raw.lucky_money_pick_top_title_icon_normal, getResources().getColor(R.color.FG_0));
        }
        weImageView.setImageDrawable(drawableE2);
        weImageView.setVisibility(0);
    }

    public final boolean W6(String str) {
        LinkedList linkedList = this.H;
        if (linkedList == null || linkedList.isEmpty()) {
            return false;
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[isIllegalEnvelope] illegalId: %s", str);
                return true;
            }
        }
        return false;
    }

    public final boolean X6() {
        em3 em3Var;
        int i16 = this.f137876w;
        if (i16 >= 0) {
            List list = this.f137874u;
            if (i16 < ((ArrayList) list).size()) {
                em emVar = (em) ((ArrayList) list).get(this.f137876w);
                if (emVar.f138237a && (em3Var = emVar.f138238b) != null && em3Var.f398304o == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean Y6() {
        em3 em3Var;
        int i16 = this.f137876w;
        if (i16 >= 0) {
            List list = this.f137874u;
            if (i16 < ((ArrayList) list).size()) {
                em emVar = (em) ((ArrayList) list).get(this.f137876w);
                if (emVar.f138237a && (em3Var = emVar.f138238b) != null && em3Var.f398304o == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public void Z6(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, Integer.valueOf(i16), Integer.valueOf(this.f137877x + 1), Integer.valueOf(this.f137876w + 1), this.L, S6(), this.K, Integer.valueOf(this.f137865o.getItemCount() - 1), Integer.valueOf(R6()), Integer.valueOf(b7()), a7());
    }

    public final String a7() {
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((on) d05.z.f207384a.a(activity).a(on.class)).B3() ? com.tencent.mm.plugin.luckymoney.model.z4.g(T6()) : "";
    }

    public final int b7() {
        ja5 ja5VarT6;
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((on) d05.z.f207384a.a(activity).a(on.class)).B3() && (ja5VarT6 = T6()) != null && ja5VarT6.f402210m) {
            return ja5VarT6.f402204d == 1 ? 3 : 4;
        }
        return 1;
    }

    public final void c7() {
        dm dmVar;
        int i16;
        if (!(this.f137860h == 1) || this.f137866p.getVisibility() != 0 || (dmVar = this.f137872s) == null || this.f137869q == null || this.f137871r == null || (i16 = this.f137876w) < 0 || i16 >= dmVar.getItemCount()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "thumb scroll\uff0cpos: %s", Integer.valueOf(this.f137876w));
        GridLayoutManager gridLayoutManager = this.f137871r;
        int i17 = this.f137876w;
        int i18 = this.S / 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(gridLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "runScrollThumb", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        gridLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(gridLayoutManager, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "runScrollThumb", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d7(int r6, boolean r7) {
        /*
            r5 = this;
            com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyEnvelopeTouchRecyclerView r0 = r5.f137863m
            androidx.recyclerview.widget.h3 r0 = r0.o0(r6)
            com.tencent.mm.plugin.luckymoney.ui.wl r0 = (com.tencent.mm.plugin.luckymoney.ui.wl) r0
            androidx.recyclerview.widget.RecyclerView r1 = r5.f137869q
            androidx.recyclerview.widget.h3 r6 = r1.o0(r6)
            com.tencent.mm.plugin.luckymoney.ui.wl r6 = (com.tencent.mm.plugin.luckymoney.ui.wl) r6
            if (r0 == 0) goto L82
            r0.k(r7)
            boolean r1 = r0 instanceof com.tencent.mm.plugin.luckymoney.ui.hn
            if (r1 == 0) goto L82
            com.tencent.mm.plugin.luckymoney.ui.hn r0 = (com.tencent.mm.plugin.luckymoney.ui.hn) r0
            r1 = 1
            r2 = 0
            com.tencent.mm.chatting.component.ListScrollPAGView r3 = r0.f138379r
            if (r3 == 0) goto L3f
            int r3 = r3.getVisibility()
            if (r3 != 0) goto L3f
            com.tencent.mm.chatting.component.ListScrollPAGView r3 = r0.f138379r
            if (r7 == 0) goto L3a
            int r4 = r5.f137860h
            if (r4 != r1) goto L31
            r4 = r1
            goto L32
        L31:
            r4 = r2
        L32:
            if (r4 != 0) goto L3a
            com.tencent.mm.plugin.luckymoney.model.d3 r4 = com.tencent.mm.plugin.luckymoney.model.d3.f136561a
            r4.i(r3)
            goto L3f
        L3a:
            com.tencent.mm.plugin.luckymoney.model.d3 r4 = com.tencent.mm.plugin.luckymoney.model.d3.f136561a
            r4.j(r3)
        L3f:
            com.tencent.mm.chatting.component.ListScrollPAGView r3 = r0.f138374m
            if (r3 == 0) goto L63
            int r4 = r3.getVisibility()
            if (r4 != 0) goto L63
            if (r7 == 0) goto L5c
            int r4 = r5.f137860h
            if (r4 != r1) goto L51
            r4 = r1
            goto L52
        L51:
            r4 = r2
        L52:
            if (r4 != 0) goto L5c
            r0.f138377p = r2
            com.tencent.mm.plugin.luckymoney.model.d3 r4 = com.tencent.mm.plugin.luckymoney.model.d3.f136561a
            r4.i(r3)
            goto L63
        L5c:
            r0.f138377p = r2
            com.tencent.mm.plugin.luckymoney.model.d3 r4 = com.tencent.mm.plugin.luckymoney.model.d3.f136561a
            r4.j(r3)
        L63:
            com.tencent.mm.chatting.component.ListScrollPAGView r0 = r0.f138385x
            if (r0 == 0) goto L82
            int r3 = r0.getVisibility()
            if (r3 != 0) goto L82
            if (r7 == 0) goto L7d
            int r3 = r5.f137860h
            if (r3 != r1) goto L74
            goto L75
        L74:
            r1 = r2
        L75:
            if (r1 != 0) goto L7d
            com.tencent.mm.plugin.luckymoney.model.d3 r1 = com.tencent.mm.plugin.luckymoney.model.d3.f136561a
            r1.i(r0)
            goto L82
        L7d:
            com.tencent.mm.plugin.luckymoney.model.d3 r1 = com.tencent.mm.plugin.luckymoney.model.d3.f136561a
            r1.j(r0)
        L82:
            if (r6 == 0) goto L87
            r6.k(r7)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI.d7(int, boolean):void");
    }

    public final void e7() {
        View view = this.f137873t;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "setEmptyStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "setEmptyStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f137861i;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "setEmptyStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "setEmptyStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = this.f137866p;
        if (view3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "setEmptyStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "setEmptyStyle", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void f7(fx3 fx3Var, String str) {
        if (fx3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fx3Var.f399471d)) {
            String stringExtra = getIntent().getStringExtra("key_exchange_url");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[dealOpenExchangeUrl] url \uff1a%s , exchangeUrlDefault\uff1a%s", str, stringExtra);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUI", "[dealOpenExchangeUrl] exchangeUrl is null", null);
                    return;
                }
                str = stringExtra;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, 21, Integer.valueOf(this.f137877x + 1), Integer.valueOf(this.f137876w + 1), this.L, S6(), this.K, Integer.valueOf(this.f137865o.getItemCount() - 1), Integer.valueOf(R6()), Integer.valueOf(b7()), a7());
            addTextOptionMenu(1, getString(R.string.gk6), is4.a.d(getContext(), R.color.vr), new il(this, str));
            return;
        }
        this.f137880y0 = fx3Var;
        boolean zYc = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).yc(fx3Var.f399471d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[dealOpenLiteApp] enableLiteApp\uff1a%s, appid\uff1a%s\uff0cquery\uff1a%s\uff0cpath\uff1a%s", Boolean.valueOf(zYc), fx3Var.f399471d, fx3Var.f399472e, fx3Var.f399473f);
        if (!zYc) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUI", "[dealOpenLiteApp] enableLiteApp failed", null);
            tw4.u7.m(getContext(), getString(R.string.lha));
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, 23, Integer.valueOf(this.f137877x + 1), Integer.valueOf(this.f137876w + 1), this.L, S6(), this.K, Integer.valueOf(this.f137865o.getItemCount() - 1), Integer.valueOf(R6()), Integer.valueOf(b7()), a7());
        addTextOptionMenu(1, getString(R.string.lf7), is4.a.d(getContext(), R.color.FG_0), new dl(this));
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        on onVar = (on) d05.z.f207384a.a(activity).a(on.class);
        androidx.appcompat.app.b supportActionBar = onVar.getActivity().getSupportActionBar();
        if (supportActionBar == null || supportActionBar.j() == null) {
            return;
        }
        supportActionBar.j().postDelayed(new nn(onVar), 100L);
    }

    public final void g7(le3 le3Var, boolean z16) {
        List list;
        boolean z17;
        fl flVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp]", null);
        this.f137879y = le3Var.f404006n == 1;
        String str = "";
        if (!com.tencent.mm.sdk.platformtools.x8.K0(le3Var.f404004i)) {
            ArrayList arrayList = new ArrayList(com.tencent.mm.sdk.platformtools.x8.O1((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_ILLEGAL2_STRING_SYNC, ""), ","));
            LinkedList linkedList = le3Var.f404005m;
            this.H = linkedList;
            if (linkedList == null || linkedList.isEmpty()) {
                z17 = false;
            } else {
                Iterator it = this.H.iterator();
                z17 = false;
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    if (!arrayList.contains(str2)) {
                        arrayList.add(str2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "show illegal id: %s", str2);
                        z17 = true;
                    }
                }
            }
            if (z17) {
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_ILLEGAL2_STRING_SYNC, com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ","));
                tw4.e1.D(this, le3Var.f404004i, "", getString(R.string.vj), false, new vl(this));
            }
        }
        LinkedList linkedList2 = le3Var.f404001f;
        if (linkedList2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] resp list is null", null);
        } else if (linkedList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] resp.sourcelist.isEmpty()", null);
            e7();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] original resp list size: %s", Integer.valueOf(linkedList2.size()));
            fx3 fx3Var = new fx3();
            boolean z18 = !com.tencent.mm.sdk.platformtools.x8.K0(this.M);
            Iterator it5 = linkedList2.iterator();
            int i16 = -1;
            int i17 = 0;
            while (true) {
                boolean zHasNext = it5.hasNext();
                list = this.f137874u;
                if (!zHasNext) {
                    break;
                }
                em3 em3Var = (em3) it5.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] id: %s , flag: %s , is_expired: %s", em3Var.f398298f, Integer.valueOf(em3Var.f398305p), Integer.valueOf(em3Var.f398301i));
                if (em3Var.f398305p == 1 || em3Var.f398301i == 1 || W6(em3Var.f398298f)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] filter unused envelope: %s", em3Var.f398298f);
                } else {
                    em emVar = new em(flVar);
                    emVar.f138238b = em3Var;
                    if (z16) {
                        if (z18) {
                            String str3 = em3Var.f398298f;
                            if (str3 != null && str3.equals(this.M)) {
                                emVar.f138237a = true;
                            }
                        } else {
                            boolean z19 = (em3Var.f398301i == 1 || em3Var.f398305p == 1 || W6(em3Var.f398298f)) ? false : true;
                            emVar.f138237a = em3Var.f398302m == 1 && z19;
                            if (i16 < 0 && z19) {
                                em3 em3Var2 = emVar.f138238b;
                                fx3 fx3Var2 = em3Var2.E;
                                str = em3Var2.f398313x;
                                fx3Var = fx3Var2;
                                i16 = i17;
                            }
                        }
                        if (emVar.f138237a) {
                            this.f137876w = i17;
                            em3 em3Var3 = emVar.f138238b;
                            f7(em3Var3.E, em3Var3.f398313x);
                        }
                    }
                    if (em3Var.f398304o == 3) {
                        String str4 = em3Var.f398298f;
                        this.N = str4;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22104, str4, 1);
                    }
                    fm3 fm3Var = em3Var.f398299g;
                    if (fm3Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399175o)) {
                        this.f137875v = true;
                    }
                    fm3 fm3Var2 = em3Var.f398299g;
                    if (fm3Var2 != null && !com.tencent.mm.sdk.platformtools.x8.K0(fm3Var2.F)) {
                        this.f137863m.setClipChildren(false);
                        this.f137863m.setClipToPadding(false);
                    }
                    ((ArrayList) list).add(emVar);
                    i17++;
                }
                flVar = null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] final resp list size: %s, mSelectPos\uff1a%s, is_show_expired_entry\uff1a%s", Integer.valueOf(((ArrayList) list).size()), Integer.valueOf(this.f137876w), Integer.valueOf(le3Var.f404008p));
            if (((ArrayList) list).isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyPickEnvelopeUI", "[updateByResp] final envelopeModelList isEmpty", null);
                e7();
            } else {
                if (this.f137876w < 0) {
                    if (i16 >= 0) {
                        this.f137876w = i16;
                    } else {
                        this.f137876w = 0;
                    }
                    f7(fx3Var, str);
                    int i18 = this.f137876w;
                    if (i18 >= 0 && i18 < ((ArrayList) list).size()) {
                        ((em) ((ArrayList) list).get(this.f137876w)).f138237a = true;
                    }
                }
                if (le3Var.f404008p == 1) {
                    em emVar2 = new em(null);
                    emVar2.f138238b = new em3();
                    emVar2.f138239c = true;
                    ((ArrayList) list).add(emVar2);
                }
                if (this.f137856J) {
                    this.f137856J = false;
                    int i19 = this.f137876w;
                    this.f137877x = i19;
                    if (i19 >= 0 && i19 < ((ArrayList) list).size()) {
                        this.L = ((em) ((ArrayList) list).get(this.f137877x)).f138238b.f398298f;
                    }
                }
            }
        }
        this.f137865o.notifyDataSetChanged();
        this.f137872s.notifyDataSetChanged();
        h7();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, 11, Integer.valueOf(this.f137877x + 1), Integer.valueOf(this.f137876w + 1), this.L, S6(), this.K, Integer.valueOf(this.f137865o.getItemCount() - 1), Integer.valueOf(R6()), Integer.valueOf(b7()), a7());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bv3;
    }

    public final void h7() {
        int i16 = this.f137876w;
        if (i16 == -1) {
            this.F.setEnabled(false);
            this.F.setText(R.string.gko);
            this.F.setVisibility(0);
        } else if (i16 == -2) {
            if (!this.Q) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22302, 2);
                this.Q = true;
            }
            this.G.setVisibility(4);
            this.F.setVisibility(4);
        } else if (Y6()) {
            this.G.setVisibility(4);
            this.F.setVisibility(4);
        } else {
            this.F.setEnabled(true);
            if (X6()) {
                this.F.setText(R.string.gkd);
            } else {
                this.F.setText(R.string.gko);
            }
            if (this.f137876w == 0) {
                this.G.setVisibility(4);
            } else {
                this.G.setVisibility(0);
            }
            this.F.setVisibility(0);
        }
        List list = this.f137874u;
        if (list == null || !((ArrayList) list).isEmpty()) {
            return;
        }
        this.F.setVisibility(4);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f137861i = findViewById(R.id.il5);
        this.f137863m = (LuckyMoneyEnvelopeTouchRecyclerView) findViewById(R.id.il_);
        this.f137873t = findViewById(R.id.il6);
        this.F = (Button) findViewById(R.id.il7);
        this.G = (TextView) findViewById(R.id.il9);
        dm dmVar = new dm(this, 0);
        this.f137865o = dmVar;
        dmVar.setHasStableIds(true);
        this.f137863m.setAdapter(this.f137865o);
        this.f137863m.setItemAnimator(null);
        ol olVar = new ol(this, this, 0);
        this.f137864n = olVar;
        olVar.assertNotInLayoutOrScroll(null);
        if (olVar.Q != 0.8f) {
            olVar.Q = 0.8f;
            olVar.removeAllViews();
        }
        this.f137863m.setLayoutManager(this.f137864n);
        com.tencent.mm.plugin.luckymoney.scaledLayout.b bVar = new com.tencent.mm.plugin.luckymoney.scaledLayout.b();
        this.E = bVar;
        bVar.f137061g = this;
        bVar.b(this.f137863m);
        this.f137863m.U1 = new pl(this);
        getIntent().getStringExtra("key_exchange_title");
        getIntent().getStringExtra("key_exchange_url");
        this.F.setOnClickListener(new ql(this));
        String string = getResources().getString(R.string.gn9);
        com.tencent.mm.wallet_core.ui.r1.y0(this.G, string, 0, string.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new rl(this), true), getContext());
        int iA = ba5.c.a(8);
        int i16 = com.tencent.mm.ui.qg.a(getContext()).f196354a;
        if (i16 <= 0) {
            Rect rect = new Rect();
            getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            i16 = rect.right - rect.left;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "calculateThumbItemSize : %s", Integer.valueOf(i16));
        int i17 = (i16 - (iA * 4)) / 3;
        this.R = i17;
        float f16 = i17;
        int i18 = (int) (1.72f * f16);
        this.S = i18;
        int i19 = (int) (f16 / 1.0993f);
        this.T = i19;
        float f17 = i19;
        this.U = (int) (1.656f * f17);
        this.V = (int) (1.38f * f17);
        this.W = i17;
        this.X = i18;
        this.Y = (int) (f17 / 2.9f);
        this.f137866p = findViewById(R.id.ila);
        dm dmVar2 = new dm(this, 1);
        this.f137872s = dmVar2;
        dmVar2.setHasStableIds(true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ilb);
        this.f137869q = recyclerView;
        recyclerView.setAdapter(this.f137872s);
        this.f137869q.setItemAnimator(null);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        this.f137871r = gridLayoutManager;
        gridLayoutManager.B = new jl(this);
        this.f137869q.f(new kl(this));
        this.f137869q.setLayoutManager(this.f137871r);
        this.f137869q.N(new ll(this));
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_thumb_mode_close_config, false);
        boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_thumb_machine_close_config, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "initThumbMode, isOpenOldMachineCheck\uff1a%s", Boolean.valueOf(zNa2));
        boolean zBooleanValue = ((!zNa2 || Runtime.getRuntime().maxMemory() > 268435456 || Build.VERSION.SDK_INT >= 26) ? Boolean.FALSE : Boolean.TRUE).booleanValue();
        this.f137857e = zNa || zBooleanValue;
        this.f137858f = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_thumb_mode_pag_close_config, false);
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        boolean zNa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_atmosphere_thumb_mode_detail_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyAtmosphereDynamicConfigPickThumb\uff1a%s ", Boolean.valueOf(zNa3));
        this.f137859g = zNa3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "initThumbMode, closeThumbModeConfig1 \uff1a%s, oldMachine:%s, needCloseThumbMode:%s isCloseThumbPagView\uff1a%s\uff0cisCloseThumbAtmospherePagView \uff1a%s", Boolean.valueOf(zNa), Boolean.valueOf(zBooleanValue), Boolean.valueOf(this.f137857e), Boolean.valueOf(this.f137858f), Boolean.valueOf(this.f137859g));
        if (this.f137857e) {
            this.f137860h = 0;
        } else {
            this.f137860h = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_PICK_UI_MODE_SWITCH_INT_SYNC, 0)).intValue();
        }
        if (this.f137860h == 1) {
            View view = this.f137866p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f137861i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = this.f137861i;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f137866p;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI", "initThumbMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        V6(true);
        AppCompatActivity activity = getContext();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((on) d05.z.f207384a.a(activity).a(on.class)).getClass();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2 && i17 == -1 && intent != null) {
            em3 em3Var = new em3();
            em3Var.f398298f = intent.getStringExtra("key_source_materialId");
            em3Var.f398304o = intent.getIntExtra("key_source_material_flag", 0);
            em3Var.D = intent.getStringExtra("key_source_timelimit_promo_signature");
            O6(em3Var);
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        le3 le3VarA;
        fixStatusbar(true);
        super.onCreate(bundle);
        hideActionbarLine();
        setActionbarColor(getContext().getResources().getColor(R.color.a));
        initView();
        setMMTitle(R.string.gmw);
        this.P = SystemClock.elapsedRealtime();
        getIntent().getByteArrayExtra("key_source_resp");
        getIntent().getBooleanExtra("key_has_source", true);
        boolean z16 = false;
        getIntent().getBooleanExtra("key_has_reddot", false);
        this.K = getIntent().getStringExtra("key_session_id");
        this.M = getIntent().getStringExtra("packetId");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lucky_money_dynamic_pick_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyDynamicConfigPick\uff1a%s ", Boolean.valueOf(zNa));
        this.Z = zNa;
        boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_atmosphere_dynamic_pick_close_switch, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyUtil", "needCloseLuckyMoneyDynamicConfigPick\uff1a%s ", Boolean.valueOf(zNa2));
        this.f137867p0 = zNa2;
        boolean booleanExtra = getIntent().getBooleanExtra("key_has_resp", false);
        if (bundle != null) {
            this.f137862l1 = bundle.getBoolean("hasRestoredState", false);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[onCreate] shouldScrollPacketId: %s \uff0c hasResp: %s , isRestoreCreate: %s", this.M, Boolean.valueOf(booleanExtra), Boolean.valueOf(this.f137862l1));
        if (booleanExtra && !this.f137862l1 && (le3VarA = com.tencent.mm.plugin.luckymoney.model.j0.g().a()) != null && le3VarA.f403999d == 0) {
            this.B = le3VarA.f404002g;
            this.A = le3VarA.f404003h;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[onCreate] updateByResp use cache", null);
            g7(le3VarA, true);
            this.f137863m.post(new rk(this));
            c7();
            z16 = true;
        }
        if (!z16) {
            Q6(true);
        }
        setBackBtn(new fl(this));
        h7();
        this.f137868p1.alive();
        com.tencent.mm.wallet_core.ui.b0.c(getClass().getSimpleName());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f137868p1.dead();
        com.tencent.mm.wallet_core.ui.b0.d(getClass().getSimpleName());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "onRestoreInstanceState", null);
        this.f137862l1 = true;
        super.onRestoreInstanceState(bundle);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "onSaveInstanceState", null);
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.putBoolean("hasRestoredState", true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(on.class);
    }
}
