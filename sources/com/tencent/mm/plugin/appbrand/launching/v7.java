package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.ModulePkgInfo;

/* loaded from: classes8.dex */
public final class v7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ m6 f80393a;

    /* renamed from: b */
    public final /* synthetic */ n6 f80394b;

    public v7(m6 m6Var, n6 n6Var) {
        this.f80393a = m6Var;
        this.f80394b = n6Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        String str;
        String str2 = this.f80393a.f79900d;
        String strA = com.tencent.mm.plugin.appbrand.appcache.m5.a(ModulePkgInfo.PLUGIN_CODE);
        if (com.tencent.mm.sdk.platformtools.x8.K0(null)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strA)) {
                str = "";
            } else {
                str = "$" + strA;
            }
            sb6.append(str);
            string = sb6.toString();
        } else {
            string = null;
        }
        com.tencent.mm.plugin.appbrand.appcache.w5.b(string, this.f80394b.f79930a.pkgVersion());
        return null;
    }
}
