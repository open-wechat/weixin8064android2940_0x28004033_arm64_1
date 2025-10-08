package com.tencent.mm.plugin.magicbrush.texture;

import a43.l;
import a43.n;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/texture/IPCMBExternalInputData;", "Landroid/os/Parcelable;", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class IPCMBExternalInputData implements Parcelable {
    public static final Parcelable.Creator<IPCMBExternalInputData> CREATOR = new n();

    /* renamed from: d, reason: collision with root package name */
    public final l f139403d;

    /* renamed from: e, reason: collision with root package name */
    public final int f139404e;

    /* renamed from: f, reason: collision with root package name */
    public final String f139405f;

    /* renamed from: g, reason: collision with root package name */
    public final Parcelable f139406g;

    public IPCMBExternalInputData(l action, int i16, String str, Parcelable parcelable) {
        o.g(action, "action");
        this.f139403d = action;
        this.f139404e = i16;
        this.f139405f = str;
        this.f139406g = parcelable;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPCMBExternalInputData)) {
            return false;
        }
        IPCMBExternalInputData iPCMBExternalInputData = (IPCMBExternalInputData) obj;
        return this.f139403d == iPCMBExternalInputData.f139403d && this.f139404e == iPCMBExternalInputData.f139404e && o.b(this.f139405f, iPCMBExternalInputData.f139405f) && o.b(this.f139406g, iPCMBExternalInputData.f139406g);
    }

    public int hashCode() {
        int iHashCode = ((this.f139403d.hashCode() * 31) + Integer.hashCode(this.f139404e)) * 31;
        String str = this.f139405f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Parcelable parcelable = this.f139406g;
        return iHashCode2 + (parcelable != null ? parcelable.hashCode() : 0);
    }

    public String toString() {
        return "IPCMBExternalInputData(action=" + this.f139403d + ", id=" + this.f139404e + ", extraData=" + this.f139405f + ", payload=" + this.f139406g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f139403d.name());
        out.writeInt(this.f139404e);
        out.writeString(this.f139405f);
        out.writeParcelable(this.f139406g, i16);
    }

    public /* synthetic */ IPCMBExternalInputData(l lVar, int i16, String str, Parcelable parcelable, int i17, i iVar) {
        this(lVar, i16, (i17 & 4) != 0 ? null : str, (i17 & 8) != 0 ? null : parcelable);
    }
}
