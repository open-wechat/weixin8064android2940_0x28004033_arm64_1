package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public class hn extends wl {
    public final TextView A;
    public final ImageView B;
    public final TextView C;
    public final View D;
    public final ImageView E;
    public final ProgressBar F;
    public final TextView G;
    public final TextView H;
    public final TextView I;

    /* renamed from: J */
    public final ViewGroup f138368J;
    public final ProgressBar K;
    public final Button L;
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI M;

    /* renamed from: e */
    public final int f138369e;

    /* renamed from: f */
    public final ImageView f138370f;

    /* renamed from: g */
    public final ImageView f138371g;

    /* renamed from: h */
    public final ImageView f138372h;

    /* renamed from: i */
    public final View f138373i;

    /* renamed from: m */
    public final ListScrollPAGView f138374m;

    /* renamed from: n */
    public s65.v1 f138375n;

    /* renamed from: o */
    public s65.u1 f138376o;

    /* renamed from: p */
    public boolean f138377p;

    /* renamed from: q */
    public final View f138378q;

    /* renamed from: r */
    public final ListScrollPAGView f138379r;

    /* renamed from: s */
    public s65.v1 f138380s;

    /* renamed from: t */
    public final View f138381t;

    /* renamed from: u */
    public final ViewGroup f138382u;

    /* renamed from: v */
    public final View f138383v;

    /* renamed from: w */
    public final View f138384w;

    /* renamed from: x */
    public final ListScrollPAGView f138385x;

    /* renamed from: y */
    public s65.v1 f138386y;

    /* renamed from: z */
    public final View f138387z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, View view, int i16) {
        super(view);
        this.M = luckyMoneyPickEnvelopeUI;
        this.f138377p = false;
        this.f138369e = i16;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.ij9);
        this.f138368J = viewGroup;
        this.f138370f = (ImageView) view.findViewById(R.id.ik_);
        this.f138371g = (ImageView) view.findViewById(R.id.ikh);
        this.f138372h = (ImageView) view.findViewById(R.id.ikj);
        this.f138373i = view.findViewById(R.id.il1);
        this.f138374m = (ListScrollPAGView) view.findViewById(R.id.il0);
        this.f138378q = view.findViewById(R.id.ikw);
        this.f138379r = (ListScrollPAGView) view.findViewById(R.id.ikv);
        this.f138381t = view.findViewById(R.id.iku);
        this.f138382u = (ViewGroup) view.findViewById(R.id.ikg);
        this.f138383v = view.findViewById(R.id.qun);
        this.f138384w = view.findViewById(R.id.qum);
        this.f138385x = (ListScrollPAGView) view.findViewById(R.id.qul);
        this.f138387z = view.findViewById(R.id.ij8);
        this.A = (TextView) view.findViewById(R.id.ike);
        this.B = (ImageView) view.findViewById(R.id.ij7);
        this.C = (TextView) view.findViewById(R.id.ikt);
        View viewFindViewById = view.findViewById(R.id.ikz);
        this.D = viewFindViewById;
        this.E = (ImageView) view.findViewById(R.id.iks);
        this.F = (ProgressBar) view.findViewById(R.id.ij6);
        this.G = (TextView) view.findViewById(R.id.ikx);
        this.H = (TextView) view.findViewById(R.id.ika);
        this.I = (TextView) view.findViewById(R.id.iky);
        Button button = (Button) view.findViewById(R.id.ikf);
        this.L = button;
        String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (strN == null || strN.length() <= 0 || (!strN.equals("zh_CN") && !strN.equals("zh_TW") && !strN.equals("zh_HK"))) {
            button.setBackgroundResource(R.drawable.ccz);
            button.setText(R.string.gmm);
        }
        this.K = (ProgressBar) view.findViewById(R.id.ikr);
        if (com.tencent.mm.ui.oj.C()) {
            viewGroup.setBackgroundResource(R.drawable.amo);
        } else {
            viewGroup.setBackgroundResource(R.drawable.amm);
        }
        if (i16 == 0) {
            sm smVar = new sm(this, luckyMoneyPickEnvelopeUI);
            view.setOnLongClickListener(smVar);
            viewFindViewById.setOnLongClickListener(smVar);
        }
    }

    public static void l(hn hnVar, View view, int i16, String str) {
        em3 em3Var;
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = hnVar.M;
        if (luckyMoneyPickEnvelopeUI.f137879y) {
            if (i16 == 1) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    return;
                }
                if ("0".equals(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "can not delete default envelope", null);
                    return;
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyPickEnvelopeUI.getContext(), 1, true);
                TextView textView = new TextView(luckyMoneyPickEnvelopeUI.getContext());
                textView.setPadding(0, 0, 0, is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 9));
                textView.setMinHeight(is4.a.h(luckyMoneyPickEnvelopeUI.getContext(), R.dimen.v));
                textView.setTextSize(14.0f);
                textView.setTextColor(luckyMoneyPickEnvelopeUI.getResources().getColor(R.color.t_));
                textView.setText(R.string.gms);
                textView.setGravity(81);
                i1Var.r(textView, true);
                i1Var.f198461i = new bn(hnVar);
                i1Var.f198469q = new cn(hnVar, str);
                i1Var.u();
                return;
            }
            View viewK0 = luckyMoneyPickEnvelopeUI.f137863m.k0(view);
            int iT0 = luckyMoneyPickEnvelopeUI.f137863m.t0(viewK0);
            View viewN = luckyMoneyPickEnvelopeUI.E.n(luckyMoneyPickEnvelopeUI.f137864n);
            if (iT0 >= 0) {
                List list = luckyMoneyPickEnvelopeUI.f137874u;
                if (iT0 >= ((ArrayList) list).size() || viewK0 != viewN) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "delete pos: %s", Integer.valueOf(iT0));
                em emVar = (em) ((ArrayList) list).get(iT0);
                if (emVar == null || (em3Var = emVar.f138238b) == null) {
                    return;
                }
                if ("0".equals(em3Var.f398298f)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "can not delete default envelope", null);
                    return;
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyPickEnvelopeUI.getContext(), 1, true);
                TextView textView2 = new TextView(luckyMoneyPickEnvelopeUI.getContext());
                textView2.setPadding(0, 0, 0, is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 9));
                textView2.setMinHeight(is4.a.h(luckyMoneyPickEnvelopeUI.getContext(), R.dimen.v));
                textView2.setTextSize(14.0f);
                textView2.setTextColor(luckyMoneyPickEnvelopeUI.getResources().getColor(R.color.t_));
                textView2.setText(R.string.gms);
                textView2.setGravity(81);
                i1Var2.r(textView2, true);
                i1Var2.f198461i = new dn(hnVar);
                i1Var2.f198469q = new en(hnVar, emVar);
                i1Var2.u();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v62 */
    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void j(em emVar, int i16) throws Throwable {
        Integer num;
        int i17;
        ?? r26;
        boolean z16;
        this.itemView.setSelected(emVar.f138237a);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.B, nt0.w1.s(), 0.06f);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.M;
        this.C.setText(luckyMoneyPickEnvelopeUI.getString(R.string.god, ((w90.e) xVar).Ia(luckyMoneyPickEnvelopeUI.getContext(), nt0.w1.m(), is4.a.h(luckyMoneyPickEnvelopeUI.getContext(), R.dimen.j9))));
        ImageView imageView = this.f138370f;
        imageView.setVisibility(0);
        imageView.setImageBitmap(null);
        ImageView imageView2 = this.f138372h;
        imageView2.setImageBitmap(null);
        View view = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i18 = this.f138369e;
        ViewGroup viewGroup = this.f138382u;
        if (i18 == 1) {
            viewGroup.setBackgroundResource(R.drawable.am5);
        } else {
            viewGroup.setBackgroundResource(R.drawable.am4);
        }
        ViewGroup viewGroup2 = this.f138368J;
        viewGroup2.setBackgroundResource(R.drawable.amm);
        ImageView imageView3 = this.f138371g;
        imageView3.setVisibility(0);
        imageView3.setImageResource(R.drawable.c9t);
        ListScrollPAGView listScrollPAGView = this.f138379r;
        if (listScrollPAGView != null) {
            listScrollPAGView.n();
            listScrollPAGView.i(this.f138380s);
            this.f138380s = null;
            View view2 = this.f138378q;
            ArrayList arrayList2 = new ArrayList();
            num = 8;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            num = 8;
        }
        ListScrollPAGView listScrollPAGView2 = this.f138374m;
        if (listScrollPAGView2 != null) {
            listScrollPAGView2.n();
            listScrollPAGView2.i(this.f138375n);
            listScrollPAGView2.j(this.f138376o);
            this.f138375n = null;
            this.f138376o = null;
            View view3 = this.f138373i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(num);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ListScrollPAGView listScrollPAGView3 = this.f138385x;
        if (listScrollPAGView3 != null) {
            listScrollPAGView3.n();
            listScrollPAGView3.i(this.f138386y);
            this.f138386y = null;
            View view4 = this.f138383v;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(num);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "resetEnvelopeDecoration", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.A;
        View view5 = this.f138381t;
        View view6 = this.D;
        TextView textView2 = this.H;
        if (i18 == 1) {
            fm3 fm3Var = emVar.f138238b.f398299g;
            View view7 = this.f138387z;
            ViewGroup.LayoutParams layoutParams = view7.getLayoutParams();
            layoutParams.width = luckyMoneyPickEnvelopeUI.R;
            layoutParams.height = luckyMoneyPickEnvelopeUI.S;
            view7.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = view6.getLayoutParams();
            layoutParams2.width = luckyMoneyPickEnvelopeUI.R;
            layoutParams2.height = luckyMoneyPickEnvelopeUI.S;
            view6.setLayoutParams(layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = viewGroup2.getLayoutParams();
            layoutParams3.width = luckyMoneyPickEnvelopeUI.T;
            layoutParams3.height = luckyMoneyPickEnvelopeUI.U;
            viewGroup2.setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = imageView3.getLayoutParams();
            layoutParams4.height = luckyMoneyPickEnvelopeUI.V;
            imageView3.setLayoutParams(layoutParams4);
            Button button = this.L;
            ViewGroup.LayoutParams layoutParams5 = button.getLayoutParams();
            int i19 = luckyMoneyPickEnvelopeUI.Y;
            layoutParams5.width = i19;
            layoutParams5.height = i19;
            button.setLayoutParams(layoutParams5);
            if ((fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399175o) || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399176p)) ? false : true) {
                ViewGroup.LayoutParams layoutParams6 = imageView2.getLayoutParams();
                layoutParams6.width = luckyMoneyPickEnvelopeUI.W;
                layoutParams6.height = luckyMoneyPickEnvelopeUI.X;
                imageView2.setLayoutParams(layoutParams6);
                i17 = 8;
            } else {
                i17 = 8;
                imageView2.setVisibility(8);
            }
            if ((fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x) || fm3Var.D != 1) ? false : true) {
                float fB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 4);
                View view8 = this.f138378q;
                if (view8 == null) {
                    z16 = true;
                } else {
                    z16 = true;
                    view8.setOutlineProvider(new t55.a(true, true, fB));
                }
                if (view8 != null) {
                    view8.setClipToOutline(z16);
                }
                ViewGroup.LayoutParams layoutParams7 = view8.getLayoutParams();
                layoutParams7.width = luckyMoneyPickEnvelopeUI.T;
                layoutParams7.height = luckyMoneyPickEnvelopeUI.U;
                view8.setLayoutParams(layoutParams7);
                View view9 = this.f138373i;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(num);
                Collections.reverse(arrayList5);
                ie0.a.d(view9, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                if ((fm3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399184x) || fm3Var.D != 2) ? false : true) {
                    View view10 = this.f138373i;
                    ViewGroup.LayoutParams layoutParams8 = view10.getLayoutParams();
                    layoutParams8.width = luckyMoneyPickEnvelopeUI.W;
                    layoutParams8.height = luckyMoneyPickEnvelopeUI.X;
                    view10.setLayoutParams(layoutParams8);
                    ViewGroup.LayoutParams layoutParams9 = view5.getLayoutParams();
                    layoutParams9.width = luckyMoneyPickEnvelopeUI.T;
                    layoutParams9.height = luckyMoneyPickEnvelopeUI.U;
                    view5.setLayoutParams(layoutParams9);
                    View view11 = this.f138378q;
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(num);
                    Collections.reverse(arrayList6);
                    ie0.a.d(view11, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view11.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(view11, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    View view12 = this.f138378q;
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(num);
                    Collections.reverse(arrayList7);
                    ie0.a.d(view12, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view12.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(view12, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View view13 = this.f138373i;
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(num);
                    Collections.reverse(arrayList8);
                    ie0.a.d(view13, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view13.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(view13, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "initThumbItemSize", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSourceLocal;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            textView.setVisibility(i17);
            textView2.setVisibility(i17);
            zm zmVar = new zm(this, emVar);
            an anVar = new an(this, emVar);
            this.itemView.setOnClickListener(zmVar);
            this.itemView.setOnLongClickListener(anVar);
            view6.setOnClickListener(zmVar);
            view6.setOnLongClickListener(anVar);
        } else {
            i17 = 8;
        }
        em3 em3Var = emVar.f138238b;
        if (em3Var != null) {
            textView.setText(em3Var.f398296d);
            if (emVar.f138238b.f398299g != null) {
                imageView3.setImageResource(R.drawable.c9u);
                o(emVar.f138238b, false);
            }
            if (i18 == 0) {
                view6.setOnClickListener(new ym(this, emVar));
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(emVar.f138238b.f398300h)) {
                r26 = 0;
                textView2.setText("");
            } else {
                textView2.setText(emVar.f138238b.f398300h);
                r26 = 0;
                textView2.setVisibility(0);
            }
            textView2.setOnTouchListener(null);
            textView2.setClickable(r26);
            int i26 = emVar.f138238b.f398304o;
            TextView textView3 = this.I;
            if (i26 == 2) {
                textView3.setVisibility(r26);
            } else {
                textView3.setVisibility(i17);
            }
            em3 em3Var2 = emVar.f138238b;
            if (em3Var2.f398304o != 1 || com.tencent.mm.sdk.platformtools.x8.K0(em3Var2.f398307r)) {
                em3 em3Var3 = emVar.f138238b;
                if (em3Var3.f398305p == 1) {
                    this.itemView.setSelected(r26);
                    viewGroup2.setEnabled(r26);
                    textView2.setVisibility(r26);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(emVar.f138238b.f398306q)) {
                        textView2.setText(emVar.f138238b.f398306q);
                    }
                    n();
                } else if (em3Var3.f398301i == 1) {
                    this.itemView.setSelected(false);
                    viewGroup2.setEnabled(false);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(emVar.f138238b.f398300h)) {
                        textView2.setText(emVar.f138238b.f398300h);
                        textView2.setVisibility(0);
                    }
                    View view14 = this.D;
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(num);
                    Collections.reverse(arrayList9);
                    ie0.a.d(view14, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "showExpiredCover2", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view14.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(view14, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "showExpiredCover2", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.E.setVisibility(i17);
                    this.F.setVisibility(i17);
                    this.G.setVisibility(i17);
                    view6.setOnClickListener(null);
                } else {
                    String str = em3Var3.f398298f;
                    int i27 = LuckyMoneyPickEnvelopeUI.f137855r1;
                    if (luckyMoneyPickEnvelopeUI.W6(str)) {
                        this.itemView.setSelected(false);
                        viewGroup2.setEnabled(false);
                        textView2.setText(R.string.gkb);
                        textView2.setVisibility(0);
                        n();
                    } else {
                        viewGroup2.setEnabled(true);
                        if (com.tencent.mm.sdk.platformtools.x8.J0(textView2.getText())) {
                            textView2.setVisibility(4);
                        }
                        View view15 = this.D;
                        ArrayList arrayList10 = new ArrayList();
                        arrayList10.add(num);
                        Collections.reverse(arrayList10);
                        ie0.a.d(view15, arrayList10.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "setData", "(Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$EnvelopeModel;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view15.setVisibility(((Integer) arrayList10.get(0)).intValue());
                        ie0.a.f(view15, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "setData", "(Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$EnvelopeModel;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            } else {
                textView2.setVisibility(r26);
                textView2.setText(emVar.f138238b.f398307r);
            }
            if (i18 == 0) {
                if (!luckyMoneyPickEnvelopeUI.f137875v) {
                    int iB = is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 3);
                    RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
                    layoutParams10.topMargin = iB;
                    viewGroup2.setLayoutParams(layoutParams10);
                    if (view5 != null) {
                        RelativeLayout.LayoutParams layoutParams11 = (RelativeLayout.LayoutParams) view5.getLayoutParams();
                        layoutParams11.topMargin = iB;
                        view5.setLayoutParams(layoutParams11);
                        return;
                    }
                    return;
                }
                int iB2 = is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 256);
                int iB3 = is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), v2helper.EMethodSetSpkEnhance);
                float f16 = iB2 * 1.0993f;
                Math.round(f16);
                int iRound = (((Math.round(f16 * 1.72f) - iB3) / 2) - is4.a.b(luckyMoneyPickEnvelopeUI.getContext(), 12)) + ((int) (is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a) * 1.0f));
                RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
                layoutParams12.topMargin = iRound;
                viewGroup2.setLayoutParams(layoutParams12);
                if (view5 != null) {
                    RelativeLayout.LayoutParams layoutParams13 = (RelativeLayout.LayoutParams) view5.getLayoutParams();
                    layoutParams13.topMargin = iRound;
                    view5.setLayoutParams(layoutParams13);
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void k(boolean z16) {
        this.itemView.setSelected(z16);
    }

    public final void n() {
        View view = this.D;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "showExpiredCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "showExpiredCover", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.E.setVisibility(8);
        this.F.setVisibility(8);
        this.G.setVisibility(8);
        this.D.setOnClickListener(null);
    }

    public final void o(em3 em3Var, boolean z16) throws Throwable {
        int i16;
        int i17;
        int iB;
        ImageView imageView;
        fm3 fm3Var;
        View view;
        fm3 fm3Var2;
        int i18;
        int i19;
        if (z16) {
            this.E.setVisibility(8);
            this.F.setVisibility(0);
            this.G.setVisibility(8);
        } else if ("0".equals(em3Var.f398298f)) {
            return;
        } else {
            this.K.setVisibility(0);
        }
        ImageView imageView2 = this.f138372h;
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.M;
        int i26 = this.f138369e;
        if (imageView2 != null) {
            fm3 fm3Var3 = em3Var.f398299g;
            if (fm3Var3 == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var3.f399175o) || com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398299g.f399176p)) {
                imageView2.setVisibility(8);
            } else {
                imageView2.post(new vm(this));
                imageView2.setVisibility(0);
                if (i26 == 1) {
                    i18 = luckyMoneyPickEnvelopeUI.W;
                    i19 = luckyMoneyPickEnvelopeUI.X;
                } else {
                    i18 = 0;
                    i19 = 0;
                }
                ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Ia(this.f138372h, em3Var, new xm(this, em3Var), i18, i19);
            }
        }
        ImageView imageView3 = this.f138370f;
        imageView3.setVisibility(0);
        if (i26 == 1) {
            i16 = luckyMoneyPickEnvelopeUI.T;
            i17 = luckyMoneyPickEnvelopeUI.U;
            iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 3);
        } else {
            i16 = 0;
            i17 = 0;
            iB = 0;
        }
        ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Fa(this.f138370f, em3Var, new gn(this, em3Var), i16, i17, iB);
        if (i26 == 1 || (view = this.f138378q) == null || this.f138373i == null) {
            imageView = imageView3;
        } else {
            boolean z17 = luckyMoneyPickEnvelopeUI.Z;
            ListScrollPAGView listScrollPAGView = this.f138374m;
            ListScrollPAGView listScrollPAGView2 = this.f138379r;
            if (z17 || (fm3Var2 = em3Var.f398299g) == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var2.f399184x)) {
                imageView = imageView3;
                listScrollPAGView2.n();
                listScrollPAGView.n();
                View view2 = this.f138378q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.f138373i;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                int i27 = em3Var.f398299g.D;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (i27 == 2) {
                    hm hmVar = new hm(this);
                    this.f138375n = hmVar;
                    this.f138376o = new jm(this);
                    listScrollPAGView.a(hmVar);
                    listScrollPAGView.b(this.f138376o);
                    listScrollPAGView.setRepeatCount(0);
                    listScrollPAGView.setScaleMode(3);
                    View view4 = this.f138378q;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    listScrollPAGView2.n();
                    imageView2.post(new km(this));
                    com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 1, this.f20430d, new lm(this, jCurrentTimeMillis, em3Var));
                    imageView = imageView3;
                } else {
                    View view5 = this.f138378q;
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList4.add(4);
                    Collections.reverse(arrayList4);
                    ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    mm mmVar = new mm(this);
                    this.f138380s = mmVar;
                    listScrollPAGView2.a(mmVar);
                    listScrollPAGView2.b(new nm(this));
                    listScrollPAGView2.setRepeatCount(0);
                    listScrollPAGView2.setScaleMode(3);
                    View view6 = this.f138373i;
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    listScrollPAGView.n();
                    view.setOutlineProvider(new t55.a(true, true, is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 8)));
                    view.setClipToOutline(true);
                    imageView = imageView3;
                    imageView.post(new om(this));
                    com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 1, this.f20430d, new pm(this, jCurrentTimeMillis, em3Var));
                }
            }
        }
        if (i26 == 1 || this.f138383v == null) {
            return;
        }
        boolean z18 = luckyMoneyPickEnvelopeUI.f137867p0;
        ListScrollPAGView listScrollPAGView3 = this.f138385x;
        if (z18 || (fm3Var = em3Var.f398299g) == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.F)) {
            listScrollPAGView3.n();
            View view7 = this.f138383v;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeAtmosphereDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeAtmosphereDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(em3Var.f398299g.I)) {
            fm3 fm3Var4 = em3Var.f398299g;
            fm3Var4.F = fm3Var4.I;
        }
        ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).vb(luckyMoneyPickEnvelopeUI.f137863m, this.f138384w, true);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        View view8 = this.f138383v;
        ArrayList arrayList7 = new ArrayList();
        ThreadLocal threadLocal5 = je0.c.f279565a;
        arrayList7.add(4);
        Collections.reverse(arrayList7);
        ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeAtmosphereDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH", "renderEnvelopeAtmosphereDynamic", "(Lcom/tencent/mm/protocal/protobuf/HbEnvelopSource;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        qm qmVar = new qm(this);
        this.f138386y = qmVar;
        listScrollPAGView3.a(qmVar);
        listScrollPAGView3.b(new rm(this));
        listScrollPAGView3.setRepeatCount(0);
        listScrollPAGView3.setScaleMode(3);
        imageView.postDelayed(new tm(this, em3Var), 100L);
        com.tencent.mm.plugin.luckymoney.model.d3.f136561a.b(em3Var, 10, this.f20430d, new um(this, jCurrentTimeMillis2, em3Var));
    }
}
