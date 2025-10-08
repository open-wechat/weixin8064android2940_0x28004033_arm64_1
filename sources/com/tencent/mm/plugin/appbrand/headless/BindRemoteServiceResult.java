package com.tencent.mm.plugin.appbrand.headless;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/headless/BindRemoteServiceResult;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class BindRemoteServiceResult implements Parcelable {
    public static final Parcelable.Creator<BindRemoteServiceResult> CREATOR = new l();

    /* renamed from: d */
    public final int f73850d;

    /* renamed from: e */
    public final String f73851e;

    public BindRemoteServiceResult(int i16, String str) {
        this.f73850d = i16;
        this.f73851e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BindRemoteServiceResult)) {
            return false;
        }
        BindRemoteServiceResult bindRemoteServiceResult = (BindRemoteServiceResult) obj;
        return this.f73850d == bindRemoteServiceResult.f73850d && kotlin.jvm.internal.o.b(this.f73851e, bindRemoteServiceResult.f73851e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f73850d) * 31;
        String str = this.f73851e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BindRemoteServiceResult(errCode=" + this.f73850d + ", errMsg=" + this.f73851e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f73850d);
        out.writeString(this.f73851e);
    }

    public /* synthetic */ BindRemoteServiceResult(int i16, String str, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, (i17 & 2) != 0 ? null : str);
    }
}
