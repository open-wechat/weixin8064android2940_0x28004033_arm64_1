package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.z9;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes.dex */
public class g0 extends bv4.w implements t1 {
    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.t1
    public boolean e(String str) {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(str), c0.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.t1
    public AppBrandBackgroundFetchDataTokenParcel get(String str) {
        return (AppBrandBackgroundFetchDataTokenParcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new IPCString(str), d0.class);
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.t1
    public boolean x2(String str, String str2) {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppBrandBackgroundFetchDataTokenStorageIPC$WxappParams(str, str2), e0.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }
}
