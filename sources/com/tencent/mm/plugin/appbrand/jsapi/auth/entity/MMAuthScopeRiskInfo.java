package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import wq4.yi5;
import wq4.zi5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/MMAuthScopeRiskInfo;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/auth/entity/r", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class MMAuthScopeRiskInfo implements Parcelable {
    public static final r CREATOR = new r(null);

    /* renamed from: d, reason: collision with root package name */
    public final int f74987d;

    /* renamed from: e, reason: collision with root package name */
    public final int f74988e;

    /* renamed from: f, reason: collision with root package name */
    public final String f74989f;

    /* renamed from: g, reason: collision with root package name */
    public final String f74990g;

    /* renamed from: h, reason: collision with root package name */
    public final String f74991h;

    /* renamed from: i, reason: collision with root package name */
    public final String f74992i;

    /* renamed from: m, reason: collision with root package name */
    public final MMAuthScopeRiskWxaAppInfo f74993m;

    public MMAuthScopeRiskInfo(int i16, int i17, String str, String str2, String str3, String str4, MMAuthScopeRiskWxaAppInfo mMAuthScopeRiskWxaAppInfo) {
        this.f74987d = i16;
        this.f74988e = i17;
        this.f74989f = str;
        this.f74990g = str2;
        this.f74991h = str3;
        this.f74992i = str4;
        this.f74993m = mMAuthScopeRiskWxaAppInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(this.f74987d);
        parcel.writeInt(this.f74988e);
        parcel.writeString(this.f74989f);
        parcel.writeString(this.f74990g);
        parcel.writeString(this.f74991h);
        parcel.writeString(this.f74992i);
        parcel.writeParcelable(this.f74993m, i16);
    }

    public MMAuthScopeRiskInfo(yi5 scopeRiskPopUpInfo) {
        MMAuthScopeRiskWxaAppInfo mMAuthScopeRiskWxaAppInfo;
        kotlin.jvm.internal.o.g(scopeRiskPopUpInfo, "scopeRiskPopUpInfo");
        int i16 = scopeRiskPopUpInfo.f415253d;
        int i17 = scopeRiskPopUpInfo.f415259m;
        String strI = scopeRiskPopUpInfo.f415254e.i();
        String strI2 = scopeRiskPopUpInfo.f415255f.i();
        String strI3 = scopeRiskPopUpInfo.f415256g.i();
        String strI4 = scopeRiskPopUpInfo.f415257h.i();
        zi5 zi5Var = scopeRiskPopUpInfo.f415258i;
        if (zi5Var != null) {
            String username = zi5Var.f416040d;
            kotlin.jvm.internal.o.f(username, "username");
            String path = zi5Var.f416041e;
            kotlin.jvm.internal.o.f(path, "path");
            mMAuthScopeRiskWxaAppInfo = new MMAuthScopeRiskWxaAppInfo(username, path, zi5Var.f416042f, zi5Var.f416043g, zi5Var.f416044h);
        } else {
            mMAuthScopeRiskWxaAppInfo = null;
        }
        this(i16, i17, strI, strI2, strI3, strI4, mMAuthScopeRiskWxaAppInfo);
    }
}
