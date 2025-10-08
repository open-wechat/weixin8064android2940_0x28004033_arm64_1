package com.tencent.mm.wallet_core.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public abstract class b2 {
    public static String a(int i16) {
        Context context = a3.f181960a;
        switch (i16) {
            case 1:
                return is4.a.r(context, R.string.kr7);
            case 2:
                return is4.a.r(context, R.string.krb);
            case 3:
                return is4.a.r(context, R.string.krc);
            case 4:
                return is4.a.r(context, R.string.krd);
            case 5:
                return is4.a.r(context, R.string.kre);
            case 6:
                return is4.a.r(context, R.string.krf);
            case 7:
                return is4.a.r(context, R.string.krg);
            case 8:
                return is4.a.r(context, R.string.krh);
            case 9:
                return is4.a.r(context, R.string.kri);
            case 10:
                return is4.a.r(context, R.string.kr8);
            case 11:
                return is4.a.r(context, R.string.kr9);
            case 12:
                return is4.a.r(context, R.string.kr_);
            case 13:
                return is4.a.r(context, R.string.kra);
            default:
                return "";
        }
    }

    public static boolean b(Intent intent) {
        int intExtra;
        if (intent == null || (intExtra = intent.getIntExtra("key_pay_reslut_type", 0)) != 1000) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(intExtra);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletPayUtil", "onActivityResult isCanFinish %s %s", numValueOf, c4.b(true));
        return true;
    }

    public static boolean c(Intent intent) {
        int intExtra;
        if (intent == null || (intExtra = intent.getIntExtra("key_pay_reslut_type", 0)) != 1001) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(intExtra);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletPayUtil", "onActivityResult isCanIgnore %s %s", numValueOf, c4.b(true));
        return true;
    }
}
