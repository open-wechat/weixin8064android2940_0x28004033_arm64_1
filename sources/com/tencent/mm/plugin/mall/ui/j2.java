package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class j2 extends h2 {

    /* renamed from: g */
    public LinearLayout f139640g;

    /* renamed from: h */
    public final /* synthetic */ MallIndexUIv2 f139641h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(MallIndexUIv2 mallIndexUIv2, Context context, View view) {
        super(mallIndexUIv2, context, view);
        this.f139641h = mallIndexUIv2;
    }

    @Override // com.tencent.mm.plugin.mall.ui.h2
    public void a(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jkg);
        this.f139640g = linearLayout;
        this.f139614e = (ImageView) linearLayout.findViewById(R.id.jkh);
        this.f139615f = (TextView) this.f139640g.findViewById(R.id.jki);
        this.f139640g.setOnClickListener(new i2(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "pay_receiveorpay";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f139640g;
    }
}
