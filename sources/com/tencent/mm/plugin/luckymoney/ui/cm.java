package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import wq4.em3;

/* loaded from: classes10.dex */
public class cm extends wl {

    /* renamed from: e */
    public final int f138152e;

    /* renamed from: f */
    public View f138153f;

    /* renamed from: g */
    public View f138154g;

    /* renamed from: h */
    public ImageView f138155h;

    /* renamed from: i */
    public TextView f138156i;

    /* renamed from: m */
    public TextView f138157m;

    /* renamed from: n */
    public WeImageView f138158n;

    /* renamed from: o */
    public ViewGroup f138159o;

    /* renamed from: p */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138160p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, View view, int i16) {
        super(view);
        this.f138160p = luckyMoneyPickEnvelopeUI;
        this.f138152e = i16;
        this.f138153f = view.findViewById(R.id.ij_);
        this.f138154g = view.findViewById(R.id.ija);
        this.f138155h = (ImageView) view.findViewById(R.id.ijc);
        this.f138156i = (TextView) view.findViewById(R.id.ije);
        this.f138157m = (TextView) view.findViewById(R.id.ijd);
        this.f138158n = (WeImageView) view.findViewById(R.id.ijf);
        this.f138159o = (ViewGroup) view.findViewById(R.id.ijg);
        if (i16 == 1) {
            ViewGroup.LayoutParams layoutParams = this.f138153f.getLayoutParams();
            layoutParams.width = luckyMoneyPickEnvelopeUI.R;
            layoutParams.height = luckyMoneyPickEnvelopeUI.S;
            this.f138153f.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f138154g.getLayoutParams();
            layoutParams2.width = luckyMoneyPickEnvelopeUI.T;
            layoutParams2.height = luckyMoneyPickEnvelopeUI.U;
            this.f138154g.setLayoutParams(layoutParams2);
            this.f138154g.setMinimumHeight(luckyMoneyPickEnvelopeUI.S);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f138155h.getLayoutParams();
            double d16 = luckyMoneyPickEnvelopeUI.T * 0.7d;
            layoutParams3.width = (int) d16;
            layoutParams3.height = (int) (d16 * 0.871d);
            layoutParams3.topMargin = (int) (luckyMoneyPickEnvelopeUI.U * 0.13d);
            this.f138155h.setLayoutParams(layoutParams3);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, 31, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137877x + 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w + 1), luckyMoneyPickEnvelopeUI.L, luckyMoneyPickEnvelopeUI.S6(), luckyMoneyPickEnvelopeUI.K, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137865o.getItemCount() - 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.R6()), Integer.valueOf(luckyMoneyPickEnvelopeUI.b7()), luckyMoneyPickEnvelopeUI.a7());
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void j(em emVar, int i16) {
        this.itemView.setSelected(emVar.f138237a);
        em3 em3Var = emVar.f138238b;
        if (em3Var != null) {
            this.f138156i.setText(em3Var.f398311v);
            this.f138157m.setText(emVar.f138238b.f398312w);
            com.tencent.mm.ui.oj.o0(this.f138156i.getPaint(), 0.8f);
            com.tencent.mm.ui.oj.o0(this.f138157m.getPaint(), 0.8f);
            if (this.f138152e == 1) {
                this.f138156i.setTextSize(1, 12.0f);
                this.f138157m.setTextSize(1, 10.0f);
            }
            this.f138159o.setClickable(true);
            this.f138159o.setOnTouchListener(new bm(this, emVar));
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void k(boolean z16) {
    }
}
