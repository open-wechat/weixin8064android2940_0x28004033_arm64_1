package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.WcPayMoneyLoadingView;

/* loaded from: classes9.dex */
public class l2 extends h2 {

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f139663g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f139664h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139665i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(MallIndexUIv2 mallIndexUIv2, Context context, View view) {
        super(mallIndexUIv2, context, view);
        this.f139665i = mallIndexUIv2;
        this.f139664h = false;
    }

    @Override // com.tencent.mm.plugin.mall.ui.h2
    public void a(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jkk);
        this.f139663g = linearLayout;
        TextView textView = (TextView) linearLayout.findViewById(R.id.f43771pb0);
        MallIndexUIv2 mallIndexUIv2 = this.f139665i;
        mallIndexUIv2.f139486g = textView;
        mallIndexUIv2.K = (WcPayMoneyLoadingView) this.f139663g.findViewById(R.id.f43772pb1);
        mallIndexUIv2.L = (ProgressBar) this.f139663g.findViewById(R.id.pcr);
        mallIndexUIv2.A = (RelativeLayout) this.f139663g.findViewById(R.id.paz);
        if (js4.d.b()) {
            mallIndexUIv2.f139486g.setAlpha(1.0f);
            mallIndexUIv2.K.setAlpha(1.0f);
        }
        mallIndexUIv2.getLifecycle().a(mallIndexUIv2.K);
        mallIndexUIv2.K.setLoadingPb(mallIndexUIv2.L);
        mallIndexUIv2.K.setPrefixSymbol("\u00a5");
        mallIndexUIv2.K.setTextColor(-1);
        mallIndexUIv2.K.setTextSize(is4.a.b(mallIndexUIv2.getContext(), 15));
        this.f139614e = (ImageView) this.f139663g.findViewById(R.id.jkl);
        this.f139615f = (TextView) this.f139663g.findViewById(R.id.jkn);
        this.f139663g.setOnClickListener(new k2(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "wallet";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f139663g;
    }
}
