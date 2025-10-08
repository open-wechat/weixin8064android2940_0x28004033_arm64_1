package com.tencent.mm.mj_template.api;

import android.os.Parcel;
import android.os.Parcelable;
import fs0.j;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/mj_template/api/MaasAlbumMultiTemplateRequestParams;", "Landroid/os/Parcelable;", "plugin-mj-template.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MaasAlbumMultiTemplateRequestParams implements Parcelable {
    public static final Parcelable.Creator<MaasAlbumMultiTemplateRequestParams> CREATOR = new j();

    /* renamed from: d */
    public final List f65662d;

    /* renamed from: e */
    public final boolean f65663e;

    /* renamed from: f */
    public final boolean f65664f;

    /* renamed from: g */
    public final boolean f65665g;

    /* renamed from: h */
    public final MaasAlbumTemplateSnsFeedInfo f65666h;

    public MaasAlbumMultiTemplateRequestParams(List mediaList, boolean z16, boolean z17, boolean z18, MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo) {
        o.g(mediaList, "mediaList");
        this.f65662d = mediaList;
        this.f65663e = z16;
        this.f65664f = z17;
        this.f65665g = z18;
        this.f65666h = maasAlbumTemplateSnsFeedInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaasAlbumMultiTemplateRequestParams)) {
            return false;
        }
        MaasAlbumMultiTemplateRequestParams maasAlbumMultiTemplateRequestParams = (MaasAlbumMultiTemplateRequestParams) obj;
        return o.b(this.f65662d, maasAlbumMultiTemplateRequestParams.f65662d) && this.f65663e == maasAlbumMultiTemplateRequestParams.f65663e && this.f65664f == maasAlbumMultiTemplateRequestParams.f65664f && this.f65665g == maasAlbumMultiTemplateRequestParams.f65665g && o.b(this.f65666h, maasAlbumMultiTemplateRequestParams.f65666h);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f65662d.hashCode() * 31) + Boolean.hashCode(this.f65663e)) * 31) + Boolean.hashCode(this.f65664f)) * 31) + Boolean.hashCode(this.f65665g)) * 31;
        MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo = this.f65666h;
        return iHashCode + (maasAlbumTemplateSnsFeedInfo == null ? 0 : maasAlbumTemplateSnsFeedInfo.hashCode());
    }

    public String toString() {
        return "MaasAlbumMultiTemplateRequestParams(mediaList=" + this.f65662d + ", manageSdk=" + this.f65663e + ", snsPhotoTheme=" + this.f65664f + ", directPost=" + this.f65665g + ", snsFeedInfo=" + this.f65666h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        List list = this.f65662d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable((Parcelable) it.next(), i16);
        }
        out.writeInt(this.f65663e ? 1 : 0);
        out.writeInt(this.f65664f ? 1 : 0);
        out.writeInt(this.f65665g ? 1 : 0);
        MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo = this.f65666h;
        if (maasAlbumTemplateSnsFeedInfo == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            maasAlbumTemplateSnsFeedInfo.writeToParcel(out, i16);
        }
    }

    public /* synthetic */ MaasAlbumMultiTemplateRequestParams(List list, boolean z16, boolean z17, boolean z18, MaasAlbumTemplateSnsFeedInfo maasAlbumTemplateSnsFeedInfo, int i16, i iVar) {
        this(list, (i16 & 2) != 0 ? false : z16, (i16 & 4) != 0 ? false : z17, (i16 & 8) != 0 ? false : z18, (i16 & 16) != 0 ? null : maasAlbumTemplateSnsFeedInfo);
    }
}
