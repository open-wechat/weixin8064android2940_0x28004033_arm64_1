package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes10.dex */
public class b3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f168085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168086e;

    public b3(WalletLqtPlanAddUI walletLqtPlanAddUI, List list) {
        this.f168086e = walletLqtPlanAddUI;
        this.f168085d = list;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws Throwable {
        SpannableString spannableString;
        Bitmap bitmap;
        b3 b3Var = this;
        List list = b3Var.f168085d;
        int size = list.size();
        int i16 = 0;
        while (i16 < size) {
            Bankcard bankcard = (Bankcard) list.get(i16);
            String str = bankcard.field_bankcardType;
            boolean zL0 = bankcard.L0();
            WalletLqtPlanAddUI walletLqtPlanAddUI = b3Var.f168086e;
            rf4.k kVarC = uf4.b.c(walletLqtPlanAddUI, str, zL0);
            String str2 = kVarC != null ? kVarC.f345049a : "";
            s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
            xf4.c1 c1Var = new xf4.c1(str2);
            ((r20.e) fVar).getClass();
            Bitmap bitmapD = yy0.w0.d(c1Var);
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new z2(b3Var, str2, g4Var));
            String str3 = x8.K0(bankcard.field_forbidWord) ? "" : bankcard.field_forbidWord;
            if (x8.K0(bankcard.field_forbid_title)) {
                spannableString = new SpannableString(str3);
            } else {
                str3 = str3 + " ";
                spannableString = new SpannableString(str3 + bankcard.field_forbid_title);
                a3 a3Var = new a3(b3Var, walletLqtPlanAddUI);
                int length = str3.length();
                int length2 = str3.length() + bankcard.field_forbid_title.length();
                spannableString.setSpan(new ForegroundColorSpan(walletLqtPlanAddUI.getResources().getColor(R.color.f36364aa4)), length, length2, 33);
                spannableString.setSpan(a3Var, length, length2, 33);
            }
            SpannableString spannableString2 = spannableString;
            String str4 = bankcard.field_desc;
            if (bankcard.E0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "i %d fee %s %s", Integer.valueOf(i16), str4, spannableString2);
                g4Var.s(i16, str4, spannableString2, walletLqtPlanAddUI.getResources().getDrawable(R.drawable.ch9), true ^ x8.K0(str3));
                bitmap = null;
            } else {
                Bitmap bitmapN = bitmapD != null ? com.tencent.mm.sdk.platformtools.x.N(bitmapD, walletLqtPlanAddUI.getResources().getDimensionPixelOffset(R.dimen.ae9), walletLqtPlanAddUI.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false) : null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "i %d fee %s %s", Integer.valueOf(i16), str4, spannableString2);
                g4Var.r(i16, str4, spannableString2, bitmapN == null ? null : new BitmapDrawable(bitmapN), 0, !x8.K0(str3));
                bitmap = bitmapN;
            }
            if (bitmap == null) {
                walletLqtPlanAddUI.f167976x0.put(str2, Integer.valueOf(i16));
            }
            i16++;
            b3Var = this;
        }
    }
}
