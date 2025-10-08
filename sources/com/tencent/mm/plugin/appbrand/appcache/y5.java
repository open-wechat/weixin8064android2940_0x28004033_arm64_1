package com.tencent.mm.plugin.appbrand.appcache;

import com.google.android.gms.dynamite.ProviderConstants;
import java.util.Locale;

/* loaded from: classes4.dex */
public class y5 extends gl.g9 implements gc1.d {

    /* renamed from: v, reason: collision with root package name */
    public static final String[] f71671v;

    /* renamed from: w, reason: collision with root package name */
    public static final ht4.e0 f71672w;

    static {
        String[] strArr = {"appId", "type", ProviderConstants.API_COLNAME_FEATURE_VERSION};
        f71671v = strArr;
        f71672w = gl.g9.initAutoDBInfo(gl.g9.class);
        String str = " PRIMARY KEY ( ";
        for (String str2 : strArr) {
            str = str + ", " + str2;
        }
        String str3 = str.replaceFirst(",", "") + " )";
        StringBuilder sb6 = new StringBuilder();
        ht4.e0 e0Var = f71672w;
        sb6.append(e0Var.f264829e);
        sb6.append(",");
        sb6.append(str3);
        e0Var.f264829e = sb6.toString();
    }

    @Override // gl.g9, ht4.f0
    public ht4.e0 getDBInfo() {
        return f71672w;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f71671v;
    }

    public String y0() {
        return String.format(Locale.US, "EncryptPkgInfo[%s %d %d]", this.field_appId, Integer.valueOf(this.field_type), Integer.valueOf(this.field_version));
    }
}
