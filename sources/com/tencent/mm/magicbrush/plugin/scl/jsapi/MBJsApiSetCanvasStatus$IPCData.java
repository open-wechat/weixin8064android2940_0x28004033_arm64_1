package com.tencent.mm.magicbrush.plugin.scl.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/magicbrush/plugin/scl/jsapi/MBJsApiSetCanvasStatus$IPCData", "Landroid/os/Parcelable;", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final /* data */ class MBJsApiSetCanvasStatus$IPCData implements Parcelable {
    public static final Parcelable.Creator<MBJsApiSetCanvasStatus$IPCData> CREATOR = new a();

    /* renamed from: d */
    public final String f64653d;

    /* renamed from: e */
    public final int f64654e;

    public MBJsApiSetCanvasStatus$IPCData(String frameSetId, int i16) {
        o.g(frameSetId, "frameSetId");
        this.f64653d = frameSetId;
        this.f64654e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiSetCanvasStatus$IPCData)) {
            return false;
        }
        MBJsApiSetCanvasStatus$IPCData mBJsApiSetCanvasStatus$IPCData = (MBJsApiSetCanvasStatus$IPCData) obj;
        return o.b(this.f64653d, mBJsApiSetCanvasStatus$IPCData.f64653d) && this.f64654e == mBJsApiSetCanvasStatus$IPCData.f64654e;
    }

    public int hashCode() {
        return (this.f64653d.hashCode() * 31) + Integer.hashCode(this.f64654e);
    }

    public String toString() {
        return "IPCData(frameSetId=" + this.f64653d + ", canvasId=" + this.f64654e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f64653d);
        out.writeInt(this.f64654e);
    }
}
