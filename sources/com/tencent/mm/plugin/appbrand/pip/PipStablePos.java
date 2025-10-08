package com.tencent.mm.plugin.appbrand.pip;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/pip/PipStablePos;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/pip/a1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final /* data */ class PipStablePos implements Parcelable {
    public static final a1 CREATOR = new a1(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f82326d;

    /* renamed from: e, reason: collision with root package name */
    public final Point f82327e;

    public PipStablePos(String appId, Point point) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(point, "point");
        this.f82326d = appId;
        this.f82327e = point;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PipStablePos)) {
            return false;
        }
        PipStablePos pipStablePos = (PipStablePos) obj;
        return kotlin.jvm.internal.o.b(this.f82326d, pipStablePos.f82326d) && kotlin.jvm.internal.o.b(this.f82327e, pipStablePos.f82327e);
    }

    public int hashCode() {
        return (this.f82326d.hashCode() * 31) + this.f82327e.hashCode();
    }

    public String toString() {
        return "PipStablePos(appId=" + this.f82326d + ", point=" + this.f82327e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        try {
            parcel.writeString(this.f82326d);
            parcel.writeParcelable(this.f82327e, i16);
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandPipStablePosLogicWC", "writeToParcel fail since " + e16, null);
        }
    }
}
