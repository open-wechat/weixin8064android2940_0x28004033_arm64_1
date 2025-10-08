package com.tencent.mm.plugin.gamesharecard;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uw2.j;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/gamesharecard/LiteAppBizDataInfo;", "Landroid/os/Parcelable;", "plugin-gamesharecard.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class LiteAppBizDataInfo implements Parcelable {
    public static final Parcelable.Creator<LiteAppBizDataInfo> CREATOR = new j();

    /* renamed from: d, reason: collision with root package name */
    public final String f133650d;

    /* renamed from: e, reason: collision with root package name */
    public final String f133651e;

    /* renamed from: f, reason: collision with root package name */
    public final String f133652f;

    /* renamed from: g, reason: collision with root package name */
    public final String f133653g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f133654h;

    /* renamed from: i, reason: collision with root package name */
    public final int f133655i;

    public LiteAppBizDataInfo(String str, String str2, String str3, String str4, Integer num, int i16) {
        this.f133650d = str;
        this.f133651e = str2;
        this.f133652f = str3;
        this.f133653g = str4;
        this.f133654h = num;
        this.f133655i = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiteAppBizDataInfo)) {
            return false;
        }
        LiteAppBizDataInfo liteAppBizDataInfo = (LiteAppBizDataInfo) obj;
        return o.b(this.f133650d, liteAppBizDataInfo.f133650d) && o.b(this.f133651e, liteAppBizDataInfo.f133651e) && o.b(this.f133652f, liteAppBizDataInfo.f133652f) && o.b(this.f133653g, liteAppBizDataInfo.f133653g) && o.b(this.f133654h, liteAppBizDataInfo.f133654h) && this.f133655i == liteAppBizDataInfo.f133655i;
    }

    public int hashCode() {
        String str = this.f133650d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f133651e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f133652f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f133653g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f133654h;
        return ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + Integer.hashCode(this.f133655i);
    }

    public String toString() {
        return "LiteAppBizDataInfo(id=" + this.f133650d + ", path=" + this.f133651e + ", query=" + this.f133652f + ", bizData=" + this.f133653g + ", source=" + this.f133654h + ", priority=" + this.f133655i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        int iIntValue;
        o.g(out, "out");
        out.writeString(this.f133650d);
        out.writeString(this.f133651e);
        out.writeString(this.f133652f);
        out.writeString(this.f133653g);
        Integer num = this.f133654h;
        if (num == null) {
            iIntValue = 0;
        } else {
            out.writeInt(1);
            iIntValue = num.intValue();
        }
        out.writeInt(iIntValue);
        out.writeInt(this.f133655i);
    }
}
