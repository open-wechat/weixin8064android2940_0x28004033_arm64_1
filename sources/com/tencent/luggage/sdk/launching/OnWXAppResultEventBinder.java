package com.tencent.luggage.sdk.launching;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/sdk/launching/OnWXAppResultEventBinder;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class OnWXAppResultEventBinder implements Parcelable {
    public static final Parcelable.Creator<OnWXAppResultEventBinder> CREATOR = new b();

    /* renamed from: d */
    public final int f29110d;

    /* renamed from: e */
    public final String f29111e;

    public OnWXAppResultEventBinder(int i16, String str) {
        this.f29110d = i16;
        this.f29111e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnWXAppResultEventBinder)) {
            return false;
        }
        OnWXAppResultEventBinder onWXAppResultEventBinder = (OnWXAppResultEventBinder) obj;
        return this.f29110d == onWXAppResultEventBinder.f29110d && kotlin.jvm.internal.o.b(this.f29111e, onWXAppResultEventBinder.f29111e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f29110d) * 31;
        String str = this.f29111e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OnWXAppResultEventBinder(instance=" + this.f29110d + ", processName=" + this.f29111e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f29110d);
        out.writeString(this.f29111e);
    }
}
