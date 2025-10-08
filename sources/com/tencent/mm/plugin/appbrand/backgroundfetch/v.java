package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes4.dex */
public class v extends bv4.w implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public k f72481d;

    /* renamed from: e, reason: collision with root package name */
    public s0 f72482e;

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public boolean S5(String str, int i16) {
        s0 s0VarAa = aa();
        s0VarAa.getClass();
        boolean z16 = false;
        if (!TextUtils.isEmpty(str)) {
            int iHash = Objects.hash(str, Integer.valueOf(i16));
            synchronized (s0VarAa.f72475a) {
                int iIndexOfKey = s0VarAa.f72475a.indexOfKey(iHash);
                if (iIndexOfKey >= 0) {
                    s0VarAa.f72475a.removeAt(iIndexOfKey);
                    m2.j("MicroMsg.AppBrand.BackgroundFetchDataMemoryStorage", "delete ok, username:%s, fetchType:%d", str, Integer.valueOf(i16));
                    z16 = true;
                }
            }
        }
        return da() != null ? z16 | da().S5(str, i16) : z16;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public long T3(String str, int i16) {
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcelU3;
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcelA = aa().a(str, i16);
        if (appBrandBackgroundFetchDataParcelA != null) {
            return appBrandBackgroundFetchDataParcelA.f72366m;
        }
        if (da() == null || (appBrandBackgroundFetchDataParcelU3 = da().U3(str, i16)) == null) {
            return 0L;
        }
        return appBrandBackgroundFetchDataParcelU3.f72366m;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public AppBrandBackgroundFetchDataParcel U3(String str, int i16) {
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcelU3;
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcelA = aa() != null ? aa().a(str, i16) : null;
        if (appBrandBackgroundFetchDataParcelA != null) {
            return appBrandBackgroundFetchDataParcelA;
        }
        if (da() == null || (appBrandBackgroundFetchDataParcelU3 = da().U3(str, i16)) == null) {
            return null;
        }
        return appBrandBackgroundFetchDataParcelU3;
    }

    public final s0 aa() {
        if (rg0.j1.a()) {
            requireAccountInitialized();
        }
        return this.f72482e;
    }

    public final k da() {
        if (rg0.j1.a()) {
            requireAccountInitialized();
        }
        return this.f72481d;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundfetch.s1
    public boolean g3(String str, int i16, String str2, String str3, String str4, int i17, long j16, int i18) {
        boolean z16 = false;
        if (1 != i18) {
            if (da() == null) {
                return false;
            }
            return da().x0(str, i16, str2, str3, str4, i17, j16);
        }
        s0 s0VarAa = aa();
        s0VarAa.getClass();
        if (!TextUtils.isEmpty(str)) {
            int iHash = Objects.hash(str, Integer.valueOf(i16));
            synchronized (s0VarAa.f72475a) {
                AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel = (AppBrandBackgroundFetchDataParcel) s0VarAa.f72475a.get(iHash);
                if (appBrandBackgroundFetchDataParcel == null || j16 > appBrandBackgroundFetchDataParcel.f72366m) {
                    AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel2 = new AppBrandBackgroundFetchDataParcel();
                    appBrandBackgroundFetchDataParcel2.f72360d = str;
                    appBrandBackgroundFetchDataParcel2.f72361e = i16;
                    appBrandBackgroundFetchDataParcel2.f72364h = str2;
                    appBrandBackgroundFetchDataParcel2.f72362f = str3;
                    appBrandBackgroundFetchDataParcel2.f72363g = str4;
                    appBrandBackgroundFetchDataParcel2.f72365i = i17;
                    appBrandBackgroundFetchDataParcel2.f72366m = j16;
                    appBrandBackgroundFetchDataParcel2.f72367n = i18;
                    s0VarAa.f72475a.put(iHash, appBrandBackgroundFetchDataParcel2);
                    m2.j("MicroMsg.AppBrand.BackgroundFetchDataMemoryStorage", "set ok, username:%s, fetchType:%d, time:%d", str, Integer.valueOf(i16), Long.valueOf(j16));
                    z16 = true;
                }
            }
        }
        if (z16 && da() != null) {
            da().S5(str, i16);
        }
        return z16;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        this.f72481d = (k) h9.Ma(k.class);
        this.f72482e = new s0();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        this.f72481d = null;
        this.f72482e = null;
    }
}
