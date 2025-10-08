package com.tencent.mm.mj_template.api;

import android.os.Parcel;
import android.os.Parcelable;
import fs0.h;
import fs0.i;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/mj_template/api/MJTemplateSession;", "Landroid/os/Parcelable;", "plugin-mj-template.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final /* data */ class MJTemplateSession implements Parcelable {
    public static final Parcelable.Creator<MJTemplateSession> CREATOR = new h();

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f65659d;

    /* renamed from: e, reason: collision with root package name */
    public final String f65660e;

    /* renamed from: f, reason: collision with root package name */
    public final g f65661f;

    public MJTemplateSession(byte[] templatePb, String musicId) {
        o.g(templatePb, "templatePb");
        o.g(musicId, "musicId");
        this.f65659d = templatePb;
        this.f65660e = musicId;
        this.f65661f = oh5.h.a(new i(this));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MJTemplateSession)) {
            return false;
        }
        MJTemplateSession mJTemplateSession = (MJTemplateSession) obj;
        return o.b(this.f65659d, mJTemplateSession.f65659d) && o.b(this.f65660e, mJTemplateSession.f65660e);
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f65659d) * 31) + this.f65660e.hashCode();
    }

    public String toString() {
        return "MJTemplateSession(templatePb=" + Arrays.toString(this.f65659d) + ", musicId=" + this.f65660e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeByteArray(this.f65659d);
        out.writeString(this.f65660e);
    }
}
