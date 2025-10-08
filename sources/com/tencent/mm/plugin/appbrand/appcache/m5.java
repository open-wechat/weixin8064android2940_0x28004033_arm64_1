package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class m5 {

    /* renamed from: d */
    public static final String[] f71274d = {ModulePkgInfo.MAIN_MODULE_NAME, ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE, ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE, ModulePkgInfo.PLUGIN_CODE};

    /* renamed from: a */
    public final String f71275a;

    /* renamed from: b */
    public final String f71276b;

    /* renamed from: c */
    public volatile String f71277c;

    public m5(String str, String str2) {
        this.f71275a = str;
        this.f71276b = a(str2);
    }

    public static String a(String str) {
        return (com.tencent.mm.sdk.platformtools.x8.K0(str) || xn.a.b(f71274d, str)) ? str : com.tencent.mm.plugin.appbrand.appstorage.k1.b(str, true);
    }

    public String toString() {
        String str;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f71277c)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.f71275a);
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f71276b)) {
                str = "";
            } else {
                str = "$" + this.f71276b;
            }
            sb6.append(str);
            this.f71277c = sb6.toString();
        }
        return this.f71277c;
    }

    public m5(String str, String str2, int i16) {
        if (i16 == 0) {
            this.f71276b = "";
        } else if (i16 == 6) {
            this.f71276b = ModulePkgInfo.PLUGIN_CODE;
        } else if (i16 == 12) {
            this.f71276b = ModulePkgInfo.MODULE_WITHOUT_PLUGIN_CODE;
        } else if (i16 == 13) {
            this.f71276b = a(str2) + "$__WITHOUT_PLUGINCODE__";
        } else if (i16 == 22) {
            this.f71276b = ModulePkgInfo.MODULE_WITHOUT_MULTI_PLUGIN_CODE;
        } else if (i16 != 23) {
            this.f71276b = a(str2);
        } else {
            this.f71276b = a(str2) + "$__WITHOUT_MULTI_PLUGINCODE__";
        }
        this.f71275a = str;
    }

    public m5(String str) {
        this.f71275a = str;
        this.f71276b = null;
    }
}
