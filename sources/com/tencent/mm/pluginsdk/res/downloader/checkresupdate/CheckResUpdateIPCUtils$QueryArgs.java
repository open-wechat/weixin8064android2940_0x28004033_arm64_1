package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/pluginsdk/res/downloader/checkresupdate/CheckResUpdateIPCUtils$QueryArgs", "Landroid/os/Parcelable;", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class CheckResUpdateIPCUtils$QueryArgs implements Parcelable {
    public static final Parcelable.Creator<CheckResUpdateIPCUtils$QueryArgs> CREATOR = new q();

    /* renamed from: d */
    public final int f179231d;

    /* renamed from: e */
    public final int f179232e;

    public CheckResUpdateIPCUtils$QueryArgs(int i16, int i17) {
        this.f179231d = i16;
        this.f179232e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckResUpdateIPCUtils$QueryArgs)) {
            return false;
        }
        CheckResUpdateIPCUtils$QueryArgs checkResUpdateIPCUtils$QueryArgs = (CheckResUpdateIPCUtils$QueryArgs) obj;
        return this.f179231d == checkResUpdateIPCUtils$QueryArgs.f179231d && this.f179232e == checkResUpdateIPCUtils$QueryArgs.f179232e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f179231d) * 31) + Integer.hashCode(this.f179232e);
    }

    public String toString() {
        return "QueryArgs(resType=" + this.f179231d + ", subType=" + this.f179232e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f179231d);
        out.writeInt(this.f179232e);
    }
}
