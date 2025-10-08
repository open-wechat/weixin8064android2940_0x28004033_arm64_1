package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class w implements o4 {

    /* renamed from: d */
    public final /* synthetic */ List f168503d;

    /* renamed from: e */
    public final /* synthetic */ Context f168504e;

    /* renamed from: f */
    public final /* synthetic */ WalletBalanceFetchUI f168505f;

    public w(WalletBalanceFetchUI walletBalanceFetchUI, List list, Context context) {
        this.f168505f = walletBalanceFetchUI;
        this.f168503d = list;
        this.f168504e = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) throws Throwable {
        SpannableString spannableString;
        List<Bankcard> list = this.f168503d;
        if (list != null) {
            int i16 = 0;
            for (Bankcard bankcard : list) {
                String str = bankcard.field_bankcardType;
                boolean zL0 = bankcard.L0();
                Context context = this.f168504e;
                rf4.k kVarC = uf4.b.c(context, str, zL0);
                String str2 = kVarC != null ? kVarC.f345049a : "";
                s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
                xf4.c1 c1Var = new xf4.c1(str2);
                ((r20.e) fVar).getClass();
                Bitmap bitmapD = yy0.w0.d(c1Var);
                ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(new u(this, str2, g4Var));
                String str3 = x8.K0(bankcard.field_forbidWord) ? "" : bankcard.field_forbidWord;
                if (x8.K0(bankcard.field_forbid_title)) {
                    spannableString = new SpannableString(str3);
                } else {
                    str3 = str3 + " ";
                    spannableString = new SpannableString(str3 + bankcard.field_forbid_title);
                    v vVar = new v(this, context, bankcard);
                    int length = str3.length();
                    int length2 = str3.length() + bankcard.field_forbid_title.length();
                    spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.aa4)), length, length2, 33);
                    spannableString.setSpan(vVar, length, length2, 33);
                }
                SpannableString spannableString2 = x8.J0(spannableString) ? new SpannableString(bankcard.field_fetchArriveTimeWording) : spannableString;
                String str4 = bankcard.field_desc;
                Bitmap bitmapN = bitmapD != null ? com.tencent.mm.sdk.platformtools.x.N(bitmapD, context.getResources().getDimensionPixelOffset(R.dimen.ae9), context.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false) : null;
                m2.j("MicroMsg.WalletBalanceFetchUI", "i %d fee %s %s", Integer.valueOf(i16), str4, spannableString2);
                int i17 = i16 + 1;
                g4Var.r(i16, str4, spannableString2, bitmapN != null ? new BitmapDrawable(bitmapN) : null, 0, true ^ x8.K0(str3));
                if (bitmapN == null) {
                    this.f168505f.V.put(str2, Integer.valueOf(i17));
                }
                i16 = i17;
            }
        }
    }
}
