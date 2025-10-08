package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;

/* loaded from: classes9.dex */
public class m1 extends i1 {

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f139668g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139669h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(MallIndexUI mallIndexUI, Context context, View view) {
        super(mallIndexUI, context, view);
        this.f139669h = mallIndexUI;
    }

    @Override // com.tencent.mm.plugin.mall.ui.i1
    public void a(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jkk);
        this.f139668g = linearLayout;
        TextView textView = (TextView) linearLayout.findViewById(R.id.f43771pb0);
        MallIndexUI mallIndexUI = this.f139669h;
        mallIndexUI.f139471g = textView;
        mallIndexUI.G = (WcPayMoneyLoadingView) this.f139668g.findViewById(R.id.f43772pb1);
        mallIndexUI.H = (ProgressBar) this.f139668g.findViewById(R.id.pcr);
        mallIndexUI.getLifecycle().a(mallIndexUI.G);
        mallIndexUI.G.setLoadingPb(mallIndexUI.H);
        mallIndexUI.G.setPrefixSymbol("\u00a5");
        mallIndexUI.G.setTextColor(-1);
        mallIndexUI.G.setTextSize(is4.a.b(mallIndexUI.getContext(), 15));
        this.f139630e = (ImageView) this.f139668g.findViewById(R.id.jkl);
        this.f139631f = (TextView) this.f139668g.findViewById(R.id.jkn);
        this.f139668g.setOnClickListener(new l1(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "wallet";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f139668g;
    }
}
