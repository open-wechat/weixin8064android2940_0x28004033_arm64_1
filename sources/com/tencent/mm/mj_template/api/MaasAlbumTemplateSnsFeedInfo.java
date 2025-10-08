package com.tencent.mm.mj_template.api;

import android.os.Parcel;
import android.os.Parcelable;
import fs0.l;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/mj_template/api/MaasAlbumTemplateSnsFeedInfo;", "Landroid/os/Parcelable;", "plugin-mj-template.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MaasAlbumTemplateSnsFeedInfo implements Parcelable {
    public static final Parcelable.Creator<MaasAlbumTemplateSnsFeedInfo> CREATOR = new l();

    /* renamed from: d */
    public final String f65669d;

    /* renamed from: e */
    public final int f65670e;

    /* renamed from: f */
    public final byte[] f65671f;

    /* renamed from: g */
    public final long f65672g;

    /* renamed from: h */
    public final long f65673h;

    /* renamed from: i */
    public final boolean f65674i;

    public MaasAlbumTemplateSnsFeedInfo(String desc, int i16, byte[] bArr, long j16, long j17, boolean z16) {
        o.g(desc, "desc");
        this.f65669d = desc;
        this.f65670e = i16;
        this.f65671f = bArr;
        this.f65672g = j16;
        this.f65673h = j17;
        this.f65674i = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaasAlbumTemplateSnsFeedInfo)) {
            return false;
        }
        MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo = (MaasAlbumTemplateSnsFeedInfo) obj;
        return o.b(this.f65669d, maasAlbumTemplateSnsFeedInfo.f65669d) && this.f65670e == maasAlbumTemplateSnsFeedInfo.f65670e && o.b(this.f65671f, maasAlbumTemplateSnsFeedInfo.f65671f) && this.f65672g == maasAlbumTemplateSnsFeedInfo.f65672g && this.f65673h == maasAlbumTemplateSnsFeedInfo.f65673h && this.f65674i == maasAlbumTemplateSnsFeedInfo.f65674i;
    }

    public int hashCode() {
        int iHashCode = ((this.f65669d.hashCode() * 31) + Integer.hashCode(this.f65670e)) * 31;
        byte[] bArr = this.f65671f;
        return ((((((iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31) + Long.hashCode(this.f65672g)) * 31) + Long.hashCode(this.f65673h)) * 31) + Boolean.hashCode(this.f65674i);
    }

    public String toString() {
        return "MaasAlbumTemplateSnsFeedInfo(desc=" + this.f65669d + ", videoSource=" + this.f65670e + ", location=" + Arrays.toString(this.f65671f) + ", snsFeedId=" + this.f65672g + ", snsLocalId=" + this.f65673h + ", selectNoTemplate=" + this.f65674i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f65669d);
        out.writeInt(this.f65670e);
        out.writeByteArray(this.f65671f);
        out.writeLong(this.f65672g);
        out.writeLong(this.f65673h);
        out.writeInt(this.f65674i ? 1 : 0);
    }
}
