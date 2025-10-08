package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.em3;

/* loaded from: classes10.dex */
public class am extends wl {

    /* renamed from: e, reason: collision with root package name */
    public View f138062e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f138063f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f138064g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f138065h;

    /* renamed from: i, reason: collision with root package name */
    public View f138066i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f138067m;

    /* renamed from: n, reason: collision with root package name */
    public View f138068n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f138069o;

    /* renamed from: p, reason: collision with root package name */
    public ProgressBar f138070p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f138071q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f138072r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f138073s;

    /* renamed from: t, reason: collision with root package name */
    public ProgressBar f138074t;

    /* renamed from: u, reason: collision with root package name */
    public Button f138075u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f138076v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f138077w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f138078x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f138079y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138080z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, View view, int i16) {
        super(view);
        this.f138080z = luckyMoneyPickEnvelopeUI;
        this.f138062e = view.findViewById(R.id.f42077ik5);
        this.f138073s = (ViewGroup) view.findViewById(R.id.ij9);
        this.f138063f = (ImageView) view.findViewById(R.id.ik_);
        this.f138066i = view.findViewById(R.id.ikh);
        this.f138064g = (TextView) view.findViewById(R.id.ike);
        this.f138065h = (ImageView) view.findViewById(R.id.ij7);
        this.f138067m = (TextView) view.findViewById(R.id.ikt);
        this.f138068n = view.findViewById(R.id.ikz);
        this.f138069o = (ImageView) view.findViewById(R.id.iks);
        this.f138070p = (ProgressBar) view.findViewById(R.id.ij6);
        this.f138071q = (TextView) view.findViewById(R.id.ikx);
        this.f138072r = (TextView) view.findViewById(R.id.ika);
        this.f138075u = (Button) view.findViewById(R.id.ikf);
        this.f138076v = (ImageView) view.findViewById(R.id.ik7);
        this.f138077w = (ViewGroup) view.findViewById(R.id.ikg);
        this.f138078x = (TextView) view.findViewById(R.id.ik8);
        this.f138079y = (TextView) view.findViewById(R.id.ik6);
        com.tencent.mm.wallet_core.ui.r1.d(this.f138078x);
        com.tencent.mm.wallet_core.ui.r1.d(this.f138079y);
        String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (strN == null || strN.length() <= 0 || (!strN.equals("zh_CN") && !strN.equals("zh_TW") && !strN.equals("zh_HK"))) {
            this.f138075u.setBackgroundResource(R.drawable.ccz);
            this.f138075u.setText(R.string.gmm);
        }
        this.f138074t = (ProgressBar) view.findViewById(R.id.ikr);
        if (com.tencent.mm.ui.oj.C()) {
            this.f138073s.setBackgroundResource(R.drawable.amo);
        } else {
            this.f138073s.setBackgroundResource(R.drawable.amm);
        }
        this.f138073s.setEnabled(false);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void j(em emVar, int i16) {
        this.itemView.setSelected(emVar.f138237a);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.f138065h, nt0.w1.s(), 0.06f);
        TextView textView = this.f138067m;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138080z;
        textView.setText(luckyMoneyPickEnvelopeUI.getString(R.string.god, ((w90.e) xVar).Ia(luckyMoneyPickEnvelopeUI.getContext(), nt0.w1.m(), is4.a.h(luckyMoneyPickEnvelopeUI.getContext(), R.dimen.f36741j9))));
        this.f138063f.setImageBitmap(null);
        View view = this.f138068n;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH", "setData", "(Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$EnvelopeModel;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH", "setData", "(Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$EnvelopeModel;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        em3 em3Var = emVar.f138238b;
        if (em3Var != null) {
            this.f138064g.setText(em3Var.f398296d);
            this.f138078x.setText(emVar.f138238b.f398296d);
            em3 em3Var2 = emVar.f138238b;
            if (em3Var2.f398299g != null) {
                l(em3Var2, false);
            }
            this.f138068n.setOnClickListener(new xl(this, emVar));
            if (com.tencent.mm.sdk.platformtools.x8.K0(emVar.f138238b.f398300h)) {
                this.f138072r.setText("");
            } else {
                this.f138072r.setText(emVar.f138238b.f398300h);
                this.f138072r.setVisibility(0);
            }
            TextView textView2 = this.f138079y;
            if (textView2 != null) {
                textView2.setText(emVar.f138238b.C);
            }
            View view2 = this.f138068n;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH", "setData", "(Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$EnvelopeModel;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$BizVH", "setData", "(Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$EnvelopeModel;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void k(boolean z16) {
    }

    public final void l(em3 em3Var, boolean z16) {
        if (z16) {
            this.f138069o.setVisibility(8);
            this.f138070p.setVisibility(0);
            this.f138071q.setVisibility(8);
        } else if ("0".equals(em3Var.f398298f)) {
            return;
        } else {
            this.f138074t.setVisibility(0);
        }
        ((com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class))).Fa(this.f138063f, em3Var, new zl(this, em3Var), 0, 0, 0);
    }
}
