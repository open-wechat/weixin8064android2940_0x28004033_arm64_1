package com.tencent.mm.plugin.mediabasic.data;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import l53.c;
import l53.h;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/mediabasic/data/MediaErrorInfo;", "Landroid/os/Parcelable;", "plugin-basic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final /* data */ class MediaErrorInfo implements Parcelable {
    public static final Parcelable.Creator<MediaErrorInfo> CREATOR = new c();

    /* renamed from: d */
    public final h f139828d;

    /* renamed from: e */
    public final int f139829e;

    /* renamed from: f */
    public final String f139830f;

    /* renamed from: g */
    public final Bundle f139831g;

    public MediaErrorInfo(h status, int i16, String str, Bundle bundle) {
        o.g(status, "status");
        this.f139828d = status;
        this.f139829e = i16;
        this.f139830f = str;
        this.f139831g = bundle;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaErrorInfo)) {
            return false;
        }
        MediaErrorInfo mediaErrorInfo = (MediaErrorInfo) obj;
        return this.f139828d == mediaErrorInfo.f139828d && this.f139829e == mediaErrorInfo.f139829e && o.b(this.f139830f, mediaErrorInfo.f139830f) && o.b(this.f139831g, mediaErrorInfo.f139831g);
    }

    public int hashCode() {
        int iHashCode = ((this.f139828d.hashCode() * 31) + Integer.hashCode(this.f139829e)) * 31;
        String str = this.f139830f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Bundle bundle = this.f139831g;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public String toString() {
        return "MediaErrorInfo(status=" + this.f139828d + ", errorCode=" + this.f139829e + ", errorMsg=" + this.f139830f + ", extra=" + this.f139831g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f139828d.name());
        out.writeInt(this.f139829e);
        out.writeString(this.f139830f);
        out.writeBundle(this.f139831g);
    }

    public /* synthetic */ MediaErrorInfo(h hVar, int i16, String str, Bundle bundle, int i17, i iVar) {
        this(hVar, i16, (i17 & 4) != 0 ? null : str, (i17 & 8) != 0 ? null : bundle);
    }
}
