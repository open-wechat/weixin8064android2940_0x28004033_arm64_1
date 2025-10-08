package com.tencent.mm.plugin.magicbrush.texture;

import a43.k;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/texture/IPCExternalTextureEventData;", "Landroid/os/Parcelable;", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class IPCExternalTextureEventData implements Parcelable {
    public static final Parcelable.Creator<IPCExternalTextureEventData> CREATOR = new k();

    /* renamed from: d, reason: collision with root package name */
    public final int f139399d;

    /* renamed from: e, reason: collision with root package name */
    public final String f139400e;

    public IPCExternalTextureEventData(int i16, String eventType) {
        o.g(eventType, "eventType");
        this.f139399d = i16;
        this.f139400e = eventType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPCExternalTextureEventData)) {
            return false;
        }
        IPCExternalTextureEventData iPCExternalTextureEventData = (IPCExternalTextureEventData) obj;
        return this.f139399d == iPCExternalTextureEventData.f139399d && o.b(this.f139400e, iPCExternalTextureEventData.f139400e);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f139399d) * 31) + this.f139400e.hashCode();
    }

    public String toString() {
        return "IPCExternalTextureEventData(id=" + this.f139399d + ", eventType=" + this.f139400e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f139399d);
        out.writeString(this.f139400e);
    }
}
