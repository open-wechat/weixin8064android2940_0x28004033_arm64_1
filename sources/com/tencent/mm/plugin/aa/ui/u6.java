package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes10.dex */
public class u6 implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68619a;

    public u6(PaylistAAUI paylistAAUI) {
        this.f68619a = paylistAAUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "click AlertMsgTips", null);
        PaylistAAUI paylistAAUI = this.f68619a;
        int i16 = !com.tencent.mm.storage.d3.E4(paylistAAUI.I) ? R.string.k4b : R.string.k4_;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(paylistAAUI);
        r1Var.t(paylistAAUI.getString(R.string.k4c));
        View viewInflate = ad.b(paylistAAUI).inflate(R.layout.f45576d33, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.h88);
        TextView textView = (TextView) viewInflate.findViewById(R.id.o3b);
        imageView.setImageResource(R.drawable.ccp);
        textView.setText(i16);
        r1Var.d(viewInflate);
        r1Var.m(R.string.f46523ya);
        r1Var.j(paylistAAUI.getString(R.string.f46319sg));
        r1Var.c(new h6(this), new i6(this));
        r1Var.o();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 4, 7, Integer.valueOf(paylistAAUI.R));
    }
}
