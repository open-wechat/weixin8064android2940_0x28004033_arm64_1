package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Locale;

/* loaded from: classes8.dex */
public class j0 extends k11.b {

    /* renamed from: q, reason: collision with root package name */
    public final int f71209q;

    public j0(String str, int i16, int i17, String str2) {
        Locale locale = Locale.US;
        String str3 = String.format(locale, "EncWxaPkg_%s_%d_%d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        StringBuilder sb6 = new StringBuilder();
        String str4 = m8.e(str) + "/enc/";
        com.tencent.mm.vfs.w6.v(str4);
        sb6.append(str4);
        sb6.append(String.format(locale, "%d_%d_%d.encwxapkg", Integer.valueOf(str.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17)));
        super(str3, sb6.toString(), str2, str, i17, 0);
        this.f71209q = i16;
    }

    public String f() {
        return String.format(Locale.US, "EncryptPkgDownloadRequest[%s %d %d]", this.f285563l, Integer.valueOf(this.f71209q), Integer.valueOf(this.f285564m));
    }
}
