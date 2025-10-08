package com.tencent.mm.plugin.remittance.ui;

import android.text.SpannableString;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.g1 f148356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148357e;

    public d4(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.g1 g1Var) {
        this.f148357e = remittanceDetailUI;
        this.f148356d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148356d;
        String str = g1Var.f147532v.f147703c;
        RemittanceDetailUI remittanceDetailUI = this.f148357e;
        int iN6 = RemittanceResultNewUI.N6(remittanceDetailUI, str, remittanceDetailUI.S.getWidth());
        int length = g1Var.f147532v.f147703c.length();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (iN6 == length) {
            remittanceDetailUI.V.setText(g1Var.f147532v.f147703c);
            remittanceDetailUI.W.setText(g1Var.f147532v.f147703c);
        } else {
            String string = remittanceDetailUI.getString(R.string.hz_);
            String str2 = g1Var.f147532v.f147703c.substring(0, iN6) + "... ";
            SpannableString spannableString = new SpannableString(str2 + string);
            yd3.b bVar = new yd3.b(remittanceDetailUI);
            bVar.f434978e = new b4(this);
            spannableString.setSpan(bVar, str2.length(), str2.length() + string.length(), 33);
            remittanceDetailUI.V.setOnTouchListener(new b());
            remittanceDetailUI.V.setText(spannableString);
            String string2 = remittanceDetailUI.getString(R.string.hz9);
            String str3 = g1Var.f147532v.f147703c + "  ";
            SpannableString spannableString2 = new SpannableString(str3 + string2);
            yd3.b bVar2 = new yd3.b(remittanceDetailUI);
            bVar2.f434978e = new c4(this);
            spannableString2.setSpan(bVar2, str3.length(), str3.length() + string2.length(), 33);
            remittanceDetailUI.W.setOnTouchListener(new b());
            remittanceDetailUI.W.setText(spannableString2);
        }
        remittanceDetailUI.V.setVisibility(0);
        remittanceDetailUI.W.setVisibility(8);
        remittanceDetailUI.R.setOnLongClickListener(remittanceDetailUI.f148043i2);
        remittanceDetailUI.R.setOnTouchListener(remittanceDetailUI.f148041h2);
    }
}
