package com.tencent.mm.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/msgsubscription/ShowInfo;", "Landroid/os/Parcelable;", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ShowInfo implements Parcelable {
    public static final Parcelable.Creator<ShowInfo> CREATOR = new lw0.a();

    /* renamed from: d */
    public final int f67650d;

    /* renamed from: e */
    public final String f67651e;

    /* renamed from: f */
    public final String f67652f;

    public ShowInfo(Parcel parcel) {
        o.g(parcel, "parcel");
        this.f67650d = parcel.readInt();
        String string = parcel.readString();
        this.f67651e = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f67652f = string2 != null ? string2 : "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f67650d);
        parcel.writeString(this.f67651e);
        parcel.writeString(this.f67652f);
    }

    public ShowInfo(int i16, String title, String content) {
        o.g(title, "title");
        o.g(content, "content");
        this.f67650d = i16;
        this.f67651e = title;
        this.f67652f = content;
    }
}
