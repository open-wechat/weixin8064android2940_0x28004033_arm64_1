package com.tencent.mm.magicbrush.plugin.scl.jsapi.touch;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/magicbrush/plugin/scl/jsapi/touch/MBJsApiSetGestureRects$IPCData", "Landroid/os/Parcelable;", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final /* data */ class MBJsApiSetGestureRects$IPCData implements Parcelable {
    public static final Parcelable.Creator<MBJsApiSetGestureRects$IPCData> CREATOR = new b();

    /* renamed from: d */
    public final String f64661d;

    /* renamed from: e */
    public final int f64662e;

    /* renamed from: f */
    public final String f64663f;

    public MBJsApiSetGestureRects$IPCData(String frameSetId, int i16, String rects) {
        o.g(frameSetId, "frameSetId");
        o.g(rects, "rects");
        this.f64661d = frameSetId;
        this.f64662e = i16;
        this.f64663f = rects;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiSetGestureRects$IPCData)) {
            return false;
        }
        MBJsApiSetGestureRects$IPCData mBJsApiSetGestureRects$IPCData = (MBJsApiSetGestureRects$IPCData) obj;
        return o.b(this.f64661d, mBJsApiSetGestureRects$IPCData.f64661d) && this.f64662e == mBJsApiSetGestureRects$IPCData.f64662e && o.b(this.f64663f, mBJsApiSetGestureRects$IPCData.f64663f);
    }

    public int hashCode() {
        return (((this.f64661d.hashCode() * 31) + Integer.hashCode(this.f64662e)) * 31) + this.f64663f.hashCode();
    }

    public String toString() {
        return "IPCData(frameSetId=" + this.f64661d + ", canvasId=" + this.f64662e + ", rects=" + this.f64663f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f64661d);
        out.writeInt(this.f64662e);
        out.writeString(this.f64663f);
    }
}
