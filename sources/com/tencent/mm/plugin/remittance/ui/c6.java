package com.tencent.mm.plugin.remittance.ui;

import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f148345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148346e;

    public c6(RemittanceDetailUI remittanceDetailUI, String str) {
        this.f148346e = remittanceDetailUI;
        this.f148345d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strNa;
        int length;
        String str;
        String str2;
        int i16 = RemittanceDetailUI.f148028j2;
        RemittanceDetailUI remittanceDetailUI = this.f148346e;
        remittanceDetailUI.getClass();
        String strReplace = this.f148345d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "updateOpenImInfo:{}", strReplace);
        String str3 = "";
        remittanceDetailUI.f148060u1 = com.tencent.mm.sdk.platformtools.x8.K0(remittanceDetailUI.f148060u1) ? "" : remittanceDetailUI.f148060u1;
        remittanceDetailUI.f148058t1 = com.tencent.mm.sdk.platformtools.x8.K0(remittanceDetailUI.f148058t1) ? "" : remittanceDetailUI.f148058t1;
        int length2 = 0;
        if (!strReplace.contains("{sender}")) {
            strNa = "";
            str = strNa;
            length = 0;
        } else if (com.tencent.mm.storage.d3.d4(remittanceDetailUI.f148058t1)) {
            int iIndexOf = strReplace.indexOf("{sender}");
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(remittanceDetailUI.f148058t1, true);
            String strZ = com.tencent.mm.wallet_core.ui.r1.z(remittanceDetailUI.f148058t1);
            strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0());
            String str4 = strReplace.substring(0, iIndexOf) + strZ;
            if (com.tencent.mm.sdk.platformtools.x8.K0(strNa)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "senderBusinessName is null", null);
                strReplace = strReplace.replace("{sender}", remittanceDetailUI.X6(remittanceDetailUI.f148058t1, false));
                str = strNa;
                length = 0;
            } else {
                if (remittanceDetailUI.a7(str4, strNa)) {
                    str = "\n@" + strNa;
                } else {
                    str = "@" + strNa;
                }
                length = str4.length();
                strReplace = str4 + str + strReplace.substring(iIndexOf + 8);
            }
        } else {
            strReplace = strReplace.replace("{sender}", remittanceDetailUI.X6(remittanceDetailUI.f148058t1, false));
            strNa = "";
            str = strNa;
            length = 0;
        }
        if (strReplace.contains("{recver}")) {
            if (com.tencent.mm.storage.d3.d4(remittanceDetailUI.f148060u1)) {
                int iIndexOf2 = strReplace.indexOf("{recver}");
                com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(remittanceDetailUI.f148060u1, true);
                String strZ2 = com.tencent.mm.wallet_core.ui.r1.z(remittanceDetailUI.f148060u1);
                String strNa2 = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN2.V0(), d3VarN2.O0());
                String str5 = strReplace.substring(0, iIndexOf2) + strZ2;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strNa2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceDetailUI", "recverBusinessName is null", null);
                    strReplace = strReplace.replace("{recver}", remittanceDetailUI.X6(remittanceDetailUI.f148060u1, false));
                    str3 = strNa2;
                } else {
                    if (remittanceDetailUI.a7(str5, strNa2)) {
                        str2 = "\n@" + strNa2;
                    } else {
                        str2 = "@" + strNa2;
                    }
                    length2 = str5.length();
                    strReplace = str5 + str2 + strReplace.substring(iIndexOf2 + 8);
                    str3 = str2;
                }
            } else {
                strReplace = strReplace.replace("{recver}", remittanceDetailUI.X6(remittanceDetailUI.f148060u1, false));
            }
        }
        int textSize = (int) remittanceDetailUI.f148038g.getTextSize();
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(remittanceDetailUI, strReplace);
        ColorStateList colorStateListE = is4.a.e(remittanceDetailUI, R.color.f35367a7);
        if (length > 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            spannableStringI.setSpan(new TextAppearanceSpan(null, 0, textSize, colorStateListE, colorStateListE), length, str.length() + length, 33);
        }
        if (length2 > 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            spannableStringI.setSpan(new TextAppearanceSpan(null, 0, textSize, colorStateListE, colorStateListE), length2, str3.length() + length2, 33);
        }
        remittanceDetailUI.f148038g.setText(spannableStringI, TextView.BufferType.SPANNABLE);
    }
}
