package com.tencent.mm.plugin.magicbrush.texture;

import a43.m;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/texture/IPCMBExternalCallbackData;", "Landroid/os/Parcelable;", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class IPCMBExternalCallbackData implements Parcelable {
    public static final Parcelable.Creator<IPCMBExternalCallbackData> CREATOR = new m();

    /* renamed from: d, reason: collision with root package name */
    public final int f139401d;

    /* renamed from: e, reason: collision with root package name */
    public final String f139402e;

    public IPCMBExternalCallbackData(int i16, String str) {
        this.f139401d = i16;
        this.f139402e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPCMBExternalCallbackData)) {
            return false;
        }
        IPCMBExternalCallbackData iPCMBExternalCallbackData = (IPCMBExternalCallbackData) obj;
        return this.f139401d == iPCMBExternalCallbackData.f139401d && o.b(this.f139402e, iPCMBExternalCallbackData.f139402e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f139401d) * 31;
        String str = this.f139402e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "IPCMBExternalCallbackData(errCode=" + this.f139401d + ", errMsg=" + this.f139402e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f139401d);
        out.writeString(this.f139402e);
    }
}
