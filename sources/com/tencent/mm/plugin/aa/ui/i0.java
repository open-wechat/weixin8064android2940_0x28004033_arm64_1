package com.tencent.mm.plugin.aa.ui;

import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class i0 implements z95.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68484a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AARemittanceUI f68485b;

    public i0(AARemittanceUI aARemittanceUI, int i16) {
        this.f68485b = aARemittanceUI;
        this.f68484a = i16;
    }

    @Override // z95.k0
    public void a(CharSequence charSequence) {
        boolean z16 = x8.f182599a;
        int i16 = this.f68484a;
        boolean z17 = i16 == 0;
        AARemittanceUI aARemittanceUI = this.f68485b;
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "mAmountRemindBit == 0", null);
            aARemittanceUI.f68282s.setVisibility(8);
            return;
        }
        long jLongValue = new Double(x8.F(charSequence.toString(), 0.0d)).longValue();
        int i17 = 0;
        int i18 = 0;
        while (jLongValue != 0) {
            int i19 = (int) (jLongValue % 10);
            jLongValue /= 10;
            i17++;
            i18 = i19;
        }
        if (i17 < i16) {
            aARemittanceUI.f68282s.setVisibility(8);
            return;
        }
        int iK = aARemittanceUI.f68279p.k(charSequence, aARemittanceUI.f68274h, i18);
        if (iK == 0) {
            aARemittanceUI.f68282s.setVisibility(8);
            return;
        }
        aARemittanceUI.f68282s.setVisibility(0);
        aARemittanceUI.f68281r.setText(com.tencent.mm.wallet_core.model.b2.a(i17));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) aARemittanceUI.f68280q.getLayoutParams();
        layoutParams.leftMargin = iK;
        aARemittanceUI.f68280q.setLayoutParams(layoutParams);
    }
}
