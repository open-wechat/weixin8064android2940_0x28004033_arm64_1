package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class gm extends wl {

    /* renamed from: e */
    public final View f138331e;

    /* renamed from: f */
    public final View f138332f;

    /* renamed from: g */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138333g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, View view, int i16) {
        super(view);
        this.f138333g = luckyMoneyPickEnvelopeUI;
        view.setOnClickListener(new fm(this, luckyMoneyPickEnvelopeUI, i16));
        if (i16 == 1) {
            View viewFindViewById = view.findViewById(R.id.ikk);
            this.f138331e = viewFindViewById;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = luckyMoneyPickEnvelopeUI.R;
            layoutParams.height = luckyMoneyPickEnvelopeUI.S;
            viewFindViewById.setLayoutParams(layoutParams);
            View viewFindViewById2 = view.findViewById(R.id.ij9);
            this.f138332f = viewFindViewById2;
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
            layoutParams2.width = luckyMoneyPickEnvelopeUI.T;
            layoutParams2.height = luckyMoneyPickEnvelopeUI.U;
            viewFindViewById2.setLayoutParams(layoutParams2);
            ((TextView) view.findViewById(R.id.ikn)).setTextSize(1, 12.0f);
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void j(em emVar, int i16) {
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.wl
    public void k(boolean z16) {
    }
}
