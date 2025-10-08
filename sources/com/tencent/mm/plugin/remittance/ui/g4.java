package com.tencent.mm.plugin.remittance.ui;

import android.text.SpannableString;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class g4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.remittance.model.g1 f148420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148421e;

    public g4(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.remittance.model.g1 g1Var) {
        this.f148421e = remittanceDetailUI;
        this.f148420d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.remittance.model.g1 g1Var = this.f148420d;
        String str = g1Var.f147532v.f147703c;
        RemittanceDetailUI remittanceDetailUI = this.f148421e;
        int iN6 = RemittanceResultNewUI.N6(remittanceDetailUI, str, remittanceDetailUI.f148061v.getWidth());
        int length = g1Var.f147532v.f147703c.length();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (iN6 == length) {
            remittanceDetailUI.f148068y.setText(g1Var.f147532v.f147703c);
            remittanceDetailUI.f148071z.setText(g1Var.f147532v.f147703c);
        } else {
            String string = remittanceDetailUI.getString(R.string.hz_);
            String str2 = g1Var.f147532v.f147703c.substring(0, iN6) + "... ";
            SpannableString spannableString = new SpannableString(str2 + string);
            yd3.b bVar = new yd3.b(remittanceDetailUI);
            bVar.f434978e = new e4(this);
            spannableString.setSpan(bVar, str2.length(), str2.length() + string.length(), 33);
            remittanceDetailUI.f148068y.setOnTouchListener(new b());
            remittanceDetailUI.f148068y.setText(spannableString);
            String string2 = remittanceDetailUI.getString(R.string.hz9);
            String str3 = g1Var.f147532v.f147703c + "  ";
            SpannableString spannableString2 = new SpannableString(str3 + string2);
            yd3.b bVar2 = new yd3.b(remittanceDetailUI);
            bVar2.f434978e = new f4(this);
            spannableString2.setSpan(bVar2, str3.length(), str3.length() + string2.length(), 33);
            remittanceDetailUI.f148071z.setOnTouchListener(new b());
            remittanceDetailUI.f148071z.setText(spannableString2);
        }
        remittanceDetailUI.f148068y.setVisibility(0);
        remittanceDetailUI.f148071z.setVisibility(8);
        remittanceDetailUI.f148059u.setOnLongClickListener(remittanceDetailUI.f148043i2);
        remittanceDetailUI.f148059u.setOnTouchListener(remittanceDetailUI.f148041h2);
    }
}
