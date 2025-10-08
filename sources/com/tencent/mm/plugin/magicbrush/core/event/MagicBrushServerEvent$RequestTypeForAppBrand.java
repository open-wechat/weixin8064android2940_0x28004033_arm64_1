package com.tencent.mm.plugin.magicbrush.core.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/magicbrush/core/event/MagicBrushServerEvent$RequestTypeForAppBrand", "Landroid/os/Parcelable;", "mb-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class MagicBrushServerEvent$RequestTypeForAppBrand implements Parcelable {
    public static final Parcelable.Creator<MagicBrushServerEvent$RequestTypeForAppBrand> CREATOR = new b();

    /* renamed from: d */
    public final String f139175d;

    /* renamed from: e */
    public final String f139176e;

    public MagicBrushServerEvent$RequestTypeForAppBrand(String eventName, String data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        this.f139175d = eventName;
        this.f139176e = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagicBrushServerEvent$RequestTypeForAppBrand)) {
            return false;
        }
        MagicBrushServerEvent$RequestTypeForAppBrand magicBrushServerEvent$RequestTypeForAppBrand = (MagicBrushServerEvent$RequestTypeForAppBrand) obj;
        return o.b(this.f139175d, magicBrushServerEvent$RequestTypeForAppBrand.f139175d) && o.b(this.f139176e, magicBrushServerEvent$RequestTypeForAppBrand.f139176e);
    }

    public int hashCode() {
        return (this.f139175d.hashCode() * 31) + this.f139176e.hashCode();
    }

    public String toString() {
        return "RequestTypeForAppBrand(eventName=" + this.f139175d + ", data=" + this.f139176e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f139175d);
        out.writeString(this.f139176e);
    }
}
