package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/BindRemoteServiceResult;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class BindRemoteServiceResult implements Parcelable {
    public static final Parcelable.Creator<BindRemoteServiceResult> CREATOR = new v9();

    /* renamed from: d */
    public final int f70543d;

    /* renamed from: e */
    public final String f70544e;

    public BindRemoteServiceResult(int i16, String str) {
        this.f70543d = i16;
        this.f70544e = str;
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
        return this.f70543d == bindRemoteServiceResult.f70543d && kotlin.jvm.internal.o.b(this.f70544e, bindRemoteServiceResult.f70544e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f70543d) * 31;
        String str = this.f70544e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "BindRemoteServiceResult(errCode=" + this.f70543d + ", errMsg=" + this.f70544e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f70543d);
        out.writeString(this.f70544e);
    }

    public /* synthetic */ BindRemoteServiceResult(int i16, String str, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, (i17 & 2) != 0 ? null : str);
    }
}
