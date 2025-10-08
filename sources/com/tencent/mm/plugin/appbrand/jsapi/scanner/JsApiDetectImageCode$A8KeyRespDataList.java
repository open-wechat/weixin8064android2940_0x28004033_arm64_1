package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode$A8KeyRespDataList", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class JsApiDetectImageCode$A8KeyRespDataList implements Parcelable {
    public static final Parcelable.Creator<JsApiDetectImageCode$A8KeyRespDataList> CREATOR = new b();

    /* renamed from: d, reason: collision with root package name */
    public final List f78029d;

    public JsApiDetectImageCode$A8KeyRespDataList(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        this.f78029d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JsApiDetectImageCode$A8KeyRespDataList) && kotlin.jvm.internal.o.b(this.f78029d, ((JsApiDetectImageCode$A8KeyRespDataList) obj).f78029d);
    }

    public int hashCode() {
        return this.f78029d.hashCode();
    }

    public String toString() {
        return "A8KeyRespDataList(list=" + this.f78029d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        List list = this.f78029d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((JsApiDetectImageCode$A8KeyRespData) it.next()).writeToParcel(out, i16);
        }
    }
}
