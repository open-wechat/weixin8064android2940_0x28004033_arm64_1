package com.tencent.mm.plugin.appbrand.backgroundfetch;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes4.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f72475a = new SparseArray();

    public AppBrandBackgroundFetchDataParcel a(String str, int i16) {
        AppBrandBackgroundFetchDataParcel appBrandBackgroundFetchDataParcel;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iHash = Objects.hash(str, Integer.valueOf(i16));
        synchronized (this.f72475a) {
            appBrandBackgroundFetchDataParcel = (AppBrandBackgroundFetchDataParcel) this.f72475a.get(iHash);
            if (appBrandBackgroundFetchDataParcel != null) {
                m2.j("MicroMsg.AppBrand.BackgroundFetchDataMemoryStorage", "get ok, username:%s, fetchType:%d, time:%d", str, Integer.valueOf(i16), Long.valueOf(appBrandBackgroundFetchDataParcel.f72366m));
            }
        }
        return appBrandBackgroundFetchDataParcel;
    }
}
