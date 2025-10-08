package com.tencent.mm.plugin.profile;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import nt0.b2;
import nt0.jd;
import nt0.w1;
import r53.i3;

/* loaded from: classes7.dex */
public abstract class w0 {
    public static String a(Context context, String str) {
        if (d3.z4(str)) {
            return b2.X() ? context.getString(R.string.f46393uj) : context.getString(R.string.f46394uk);
        }
        String str2 = d9.f182035a;
        if (ga5.a.f236988a.a()) {
            return context.getString(R.string.f46391uh);
        }
        return TextUtils.isEmpty(str) ? false : str.equals(w1.s()) ? context.getString(R.string.f46391uh) : context.getString(R.string.f46392ui);
    }

    public static String b(String str, String str2) {
        if (d3.z4(str)) {
            return b2.X() ? "WeChat" : "Weixin";
        }
        String str3 = d9.f182035a;
        return (!ga5.a.f236988a.a() && d3.z4(str)) ? jd.r("OfficialAliasName") : str2;
    }

    public static SpannableString c(Context context, String str, SpannableString spannableString) {
        return d3.z4(str) ? b2.X() ? new SpannableString(context.getString(R.string.f45673a)) : new SpannableString(context.getString(R.string.f45674b)) : spannableString;
    }

    public static boolean d(String str) {
        i8 i8VarU6 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().u6(str, 9223372036854775806L);
        return (i8VarU6 == null || i8VarU6.getMsgId() == 0) ? false : true;
    }

    public static void e(String str, String str2) {
        rg0.j1.e().j(new u0(str, str2));
    }
}
