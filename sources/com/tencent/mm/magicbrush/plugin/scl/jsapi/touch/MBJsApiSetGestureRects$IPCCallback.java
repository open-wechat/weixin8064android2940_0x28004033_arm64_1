package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/magicbrush/plugin/scl/jsapi/touch/MBJsApiSetGestureRects$IPCCallback", "Landroid/os/Parcelable;", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final /* data */ class MBJsApiSetGestureRects$IPCCallback implements Parcelable {
    public static final Parcelable.Creator<MBJsApiSetGestureRects$IPCCallback> CREATOR = new a();

    /* renamed from: d */
    public final long f64659d;

    /* renamed from: e */
    public final String f64660e;

    public MBJsApiSetGestureRects$IPCCallback(long j16, String str) {
        this.f64659d = j16;
        this.f64660e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiSetGestureRects$IPCCallback)) {
            return false;
        }
        MBJsApiSetGestureRects$IPCCallback mBJsApiSetGestureRects$IPCCallback = (MBJsApiSetGestureRects$IPCCallback) obj;
        return this.f64659d == mBJsApiSetGestureRects$IPCCallback.f64659d && o.b(this.f64660e, mBJsApiSetGestureRects$IPCCallback.f64660e);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f64659d) * 31;
        String str = this.f64660e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "IPCCallback(errCode=" + this.f64659d + ", errMsg=" + this.f64660e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeLong(this.f64659d);
        out.writeString(this.f64660e);
    }
}
