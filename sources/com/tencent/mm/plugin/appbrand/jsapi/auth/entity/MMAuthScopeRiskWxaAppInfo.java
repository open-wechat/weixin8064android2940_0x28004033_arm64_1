package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/MMAuthScopeRiskWxaAppInfo;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/auth/entity/s", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public class MMAuthScopeRiskWxaAppInfo implements Parcelable {
    public static final s CREATOR = new s(null);

    /* renamed from: d */
    public final String f74994d;

    /* renamed from: e */
    public final String f74995e;

    /* renamed from: f */
    public final int f74996f;

    /* renamed from: g */
    public final int f74997g;

    /* renamed from: h */
    public final int f74998h;

    public MMAuthScopeRiskWxaAppInfo(String username, String path, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(path, "path");
        this.f74994d = username;
        this.f74995e = path;
        this.f74996f = i16;
        this.f74997g = i17;
        this.f74998h = i18;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.f74994d);
        parcel.writeString(this.f74995e);
        parcel.writeInt(this.f74996f);
        parcel.writeInt(this.f74997g);
        parcel.writeInt(this.f74998h);
    }
}
