package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class va {
    public va(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String hostModule, WxaPluginPkgInfo plugin) {
        kotlin.jvm.internal.o.g(hostModule, "hostModule");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        if (kotlin.jvm.internal.o.b(hostModule, ModulePkgInfo.MAIN_MODULE_NAME)) {
            return b(plugin);
        }
        if (wk5.n0.B(hostModule, '/', false, 2, null)) {
            return hostModule + b(plugin);
        }
        return hostModule + '/' + b(plugin);
    }

    public final String b(WxaPluginPkgInfo wxaPluginPkgInfo) {
        String str = wxaPluginPkgInfo.prefixPath;
        if (str == null || str.length() == 0) {
            return WxaPluginPkgInfo.PREFIX_EXTENDED + wxaPluginPkgInfo.provider;
        }
        String str2 = wxaPluginPkgInfo.prefixPath;
        kotlin.jvm.internal.o.d(str2);
        return str2;
    }
}
