package com.tencent.mm.mj_template.api;

import android.os.Parcel;
import android.os.Parcelable;
import fs0.k;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/mj_template/api/MaasAlbumTemplateRequestParams;", "Landroid/os/Parcelable;", "plugin-mj-template.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MaasAlbumTemplateRequestParams implements Parcelable {
    public static final Parcelable.Creator<MaasAlbumTemplateRequestParams> CREATOR = new k();

    /* renamed from: d */
    public final List f65667d;

    /* renamed from: e */
    public final MJTemplateSession f65668e;

    public MaasAlbumTemplateRequestParams(List mediaList, MJTemplateSession mjTemplateSession) {
        o.g(mediaList, "mediaList");
        o.g(mjTemplateSession, "mjTemplateSession");
        this.f65667d = mediaList;
        this.f65668e = mjTemplateSession;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaasAlbumTemplateRequestParams)) {
            return false;
        }
        MaasAlbumTemplateRequestParams maasAlbumTemplateRequestParams = (MaasAlbumTemplateRequestParams) obj;
        return o.b(this.f65667d, maasAlbumTemplateRequestParams.f65667d) && o.b(this.f65668e, maasAlbumTemplateRequestParams.f65668e);
    }

    public int hashCode() {
        return (this.f65667d.hashCode() * 31) + this.f65668e.hashCode();
    }

    public String toString() {
        return "MaasAlbumTemplateRequestParams(mediaList=" + this.f65667d + ", mjTemplateSession=" + this.f65668e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        List list = this.f65667d;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable((Parcelable) it.next(), i16);
        }
        this.f65668e.writeToParcel(out, i16);
    }
}
