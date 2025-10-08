package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Function;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public class l extends bv4.w implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f72432d = new ConcurrentHashMap(10);

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public boolean S5(String str, int i16) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = this.f72432d;
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16));
        }
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), m.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public long T3(String str, int i16) {
        IPCLong iPCLong = (IPCLong) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), o.class);
        if (iPCLong != null) {
            return iPCLong.f64405d;
        }
        return 0L;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public AppBrandBackgroundFetchDataParcel U3(final String str, final int i16) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f72432d;
        return concurrentHashMap == null ? (AppBrandBackgroundFetchDataParcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), n.class) : (AppBrandBackgroundFetchDataParcel) concurrentHashMap.computeIfAbsent(new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), new Function() { // from class: com.tencent.mm.plugin.appbrand.backgroundfetch.l$$a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                this.f72433a.getClass();
                return (AppBrandBackgroundFetchDataParcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), n.class);
            }
        });
    }

    public void aa(final String str, final int i16) {
        ConcurrentHashMap concurrentHashMap = this.f72432d;
        if (concurrentHashMap != null) {
            concurrentHashMap.compute(new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), new BiFunction() { // from class: com.tencent.mm.plugin.appbrand.backgroundfetch.l$$c
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = (AppBrandBackgroundFetchDataParcel) obj2;
                    this.f72437a.getClass();
                    String str2 = z9.f182649a;
                    String str3 = str;
                    int i17 = i16;
                    AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel2 = (AppBrandBackgroundFetchDataParcel) com.tencent.mm.ipcinvoker.extension.l.b(str2, new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str3, i17), n.class);
                    if (appBrandBackgroundFetchDataParcel2 == null) {
                        return appBrandBackgroundFetchDataParcel;
                    }
                    if (appBrandBackgroundFetchDataParcel != null && appBrandBackgroundFetchDataParcel.f72366m >= appBrandBackgroundFetchDataParcel2.f72366m) {
                        return appBrandBackgroundFetchDataParcel;
                    }
                    m2.j("MicroMsg.AppBrand.AppBrandBackgroundFetchDataStorageIPC", "warmUpCache, updated username:%s, type:%d, time:%d", str3, Integer.valueOf(i17), Long.valueOf(appBrandBackgroundFetchDataParcel2.f72366m));
                    return appBrandBackgroundFetchDataParcel2;
                }
            });
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public boolean g3(String str, int i16, String str2, String str3, String str4, int i17, long j16, int i18) {
        boolean z16 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, new AppBrandBackgroundFetchDataStorageIPC$WxappParams(str, i16, str2, str3, str4, i17, j16, i18), p.class);
        if (iPCBoolean != null && iPCBoolean.f64400d) {
            z16 = true;
        }
        ConcurrentHashMap concurrentHashMap = this.f72432d;
        if (concurrentHashMap != null) {
            if (z16) {
                AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = new AppBrandBackgroundFetchDataParcel();
                appBrandBackgroundFetchDataParcel.f72360d = str;
                appBrandBackgroundFetchDataParcel.f72361e = i16;
                appBrandBackgroundFetchDataParcel.f72364h = str2;
                appBrandBackgroundFetchDataParcel.f72362f = str3;
                appBrandBackgroundFetchDataParcel.f72363g = str4;
                appBrandBackgroundFetchDataParcel.f72365i = i17;
                appBrandBackgroundFetchDataParcel.f72366m = j16;
                appBrandBackgroundFetchDataParcel.f72367n = i18;
                concurrentHashMap.put(new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16), appBrandBackgroundFetchDataParcel);
            } else {
                concurrentHashMap.remove(new AppBrandBackgroundFetchDataStorageIPC$WxappIdentity(str, i16));
            }
        }
        return z16;
    }
}
