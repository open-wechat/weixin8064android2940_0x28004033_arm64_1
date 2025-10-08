package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class k1 extends i1 {

    /* renamed from: g */
    public LinearLayout f139650g;

    /* renamed from: h */
    public final /* synthetic */ MallIndexUI f139651h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(MallIndexUI mallIndexUI, Context context, View view) {
        super(mallIndexUI, context, view);
        this.f139651h = mallIndexUI;
    }

    @Override // com.tencent.mm.plugin.mall.ui.i1
    public void a(View view) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.jkg);
        this.f139650g = linearLayout;
        this.f139630e = (ImageView) linearLayout.findViewById(R.id.jkh);
        this.f139631f = (TextView) this.f139650g.findViewById(R.id.jki);
        this.f139650g.setOnClickListener(new j1(this));
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return "pay_receiveorpay";
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f139650g;
    }
}
