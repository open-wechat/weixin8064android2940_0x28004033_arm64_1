package com.tencent.mm.magicbrush.plugin.scl.jsapi.cover;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/magicbrush/plugin/scl/jsapi/cover/MBJsApiOperateCanvasFirstSnapshot$IPCData", "Landroid/os/Parcelable;", "mb-plugin-scl-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class MBJsApiOperateCanvasFirstSnapshot$IPCData implements Parcelable {
    public static final Parcelable.Creator<MBJsApiOperateCanvasFirstSnapshot$IPCData> CREATOR = new a();

    /* renamed from: d */
    public final String f64655d;

    /* renamed from: e */
    public final String f64656e;

    /* renamed from: f */
    public final String f64657f;

    /* renamed from: g */
    public final String f64658g;

    public MBJsApiOperateCanvasFirstSnapshot$IPCData(String action, String extInfo, String instanceName, String snapshotLocalPath) {
        o.g(action, "action");
        o.g(extInfo, "extInfo");
        o.g(instanceName, "instanceName");
        o.g(snapshotLocalPath, "snapshotLocalPath");
        this.f64655d = action;
        this.f64656e = extInfo;
        this.f64657f = instanceName;
        this.f64658g = snapshotLocalPath;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MBJsApiOperateCanvasFirstSnapshot$IPCData)) {
            return false;
        }
        MBJsApiOperateCanvasFirstSnapshot$IPCData mBJsApiOperateCanvasFirstSnapshot$IPCData = (MBJsApiOperateCanvasFirstSnapshot$IPCData) obj;
        return o.b(this.f64655d, mBJsApiOperateCanvasFirstSnapshot$IPCData.f64655d) && o.b(this.f64656e, mBJsApiOperateCanvasFirstSnapshot$IPCData.f64656e) && o.b(this.f64657f, mBJsApiOperateCanvasFirstSnapshot$IPCData.f64657f) && o.b(this.f64658g, mBJsApiOperateCanvasFirstSnapshot$IPCData.f64658g);
    }

    public int hashCode() {
        return (((((this.f64655d.hashCode() * 31) + this.f64656e.hashCode()) * 31) + this.f64657f.hashCode()) * 31) + this.f64658g.hashCode();
    }

    public String toString() {
        return "IPCData(action=" + this.f64655d + ", extInfo=" + this.f64656e + ", instanceName=" + this.f64657f + ", snapshotLocalPath=" + this.f64658g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f64655d);
        out.writeString(this.f64656e);
        out.writeString(this.f64657f);
        out.writeString(this.f64658g);
    }
}
