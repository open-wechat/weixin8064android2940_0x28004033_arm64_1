package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c9;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import tq4.lf;
import vn.w0;
import zc1.n0;

/* loaded from: classes6.dex */
public class y implements n0 {

    /* renamed from: d */
    public String f80652d = "";

    /* renamed from: e */
    public final Context f80653e;

    public y(Context context) {
        this.f80653e = context;
    }

    @Override // zc1.n0
    public String identity() {
        return " MicroMessenger/";
    }

    @Override // zc1.n0
    public String version() {
        PackageInfo packageInfoA;
        if (!TextUtils.isEmpty(this.f80652d)) {
            return this.f80652d;
        }
        try {
            packageInfoA = zc1.b.a(this.f80653e, a3.f181961b);
        } catch (Exception unused) {
            packageInfoA = null;
        }
        if (packageInfoA != null) {
            this.f80652d += com.tencent.mm.sdk.platformtools.a0.a(null, lf.f366626g);
            this.f80652d += "." + packageInfoA.versionCode;
            this.f80652d += "(" + String.format("0x%08X", Integer.valueOf(lf.f366626g)) + ")";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f80652d);
            sb6.append(" WeChat/");
            sb6.append(w0.q() ? "arm64" : "arm32");
            this.f80652d = sb6.toString();
            String str = d9.f182035a;
            c9 c9Var = ga5.a.f236988a;
            this.f80652d += " Weixin";
            if (com.tencent.mm.sdk.platformtools.a0.c()) {
                this.f80652d += " GPVersion/1";
            }
        }
        String strConcat = this.f80652d;
        if (oj.A()) {
            boolean z16 = x8.f182599a;
            if (strConcat == null) {
                strConcat = "";
            }
            if (!strConcat.contains("Android Tablet")) {
                strConcat = strConcat.concat(" Android Tablet");
            }
        }
        this.f80652d = strConcat;
        return strConcat;
    }
}
