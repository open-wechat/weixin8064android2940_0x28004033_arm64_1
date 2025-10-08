package com.tencent.mm.plugin.profile.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uf3.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/profile/model/WxaRegisterInfo;", "Landroid/os/Parcelable;", "CREATOR", "uf3/a", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class WxaRegisterInfo implements Parcelable {
    public static final a CREATOR = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f144849d;

    /* renamed from: e, reason: collision with root package name */
    public final List f144850e;

    public WxaRegisterInfo(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, WxaAttributes$WxaEntryInfo.CREATOR);
        this.f144849d = string;
        this.f144850e = arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f144849d);
        parcel.writeTypedList(this.f144850e);
    }
}
