package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import wq4.oj6;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/MMUserPrivacyProtectInfo;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/auth/entity/v", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MMUserPrivacyProtectInfo implements Parcelable {
    public static final v CREATOR = new v(null);

    /* renamed from: f, reason: collision with root package name */
    public static final MMUserPrivacyProtectInfo f75014f = new MMUserPrivacyProtectInfo(false, "");

    /* renamed from: d, reason: collision with root package name */
    public final boolean f75015d;

    /* renamed from: e, reason: collision with root package name */
    public final String f75016e;

    public MMUserPrivacyProtectInfo(boolean z16, String str) {
        this.f75015d = z16;
        this.f75016e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeByte(this.f75015d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f75016e);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MMUserPrivacyProtectInfo(oj6 info) {
        kotlin.jvm.internal.o.g(info, "info");
        boolean z16 = info.f406603d;
        String wording = info.f406604e;
        kotlin.jvm.internal.o.f(wording, "wording");
        this(z16, wording);
    }
}
