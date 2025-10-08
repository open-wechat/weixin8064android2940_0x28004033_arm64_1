package com.tencent.mm.maas_api;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import zj0.t0;
import zj0.u0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/maas_api/MJMediaItem;", "Landroid/os/Parcelable;", "zj0/u0", "maas-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class MJMediaItem implements Parcelable {
    public static final Parcelable.Creator<MJMediaItem> CREATOR = new t0();

    /* renamed from: d */
    public final u0 f64640d;

    /* renamed from: e */
    public final String f64641e;

    /* renamed from: f */
    public final String f64642f;

    /* renamed from: g */
    public int f64643g;

    /* renamed from: h */
    public int f64644h;

    /* renamed from: i */
    public int f64645i;

    public MJMediaItem(u0 mediaType, String mediaPath, String thumbPath, int i16, int i17, int i18) {
        o.g(mediaType, "mediaType");
        o.g(mediaPath, "mediaPath");
        o.g(thumbPath, "thumbPath");
        this.f64640d = mediaType;
        this.f64641e = mediaPath;
        this.f64642f = thumbPath;
        this.f64643g = i16;
        this.f64644h = i17;
        this.f64645i = i18;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MJMediaItem)) {
            return false;
        }
        MJMediaItem mJMediaItem = (MJMediaItem) obj;
        return this.f64640d == mJMediaItem.f64640d && o.b(this.f64641e, mJMediaItem.f64641e) && o.b(this.f64642f, mJMediaItem.f64642f) && this.f64643g == mJMediaItem.f64643g && this.f64644h == mJMediaItem.f64644h && this.f64645i == mJMediaItem.f64645i;
    }

    public int hashCode() {
        return (((((((((this.f64640d.hashCode() * 31) + this.f64641e.hashCode()) * 31) + this.f64642f.hashCode()) * 31) + Integer.hashCode(this.f64643g)) * 31) + Integer.hashCode(this.f64644h)) * 31) + Integer.hashCode(this.f64645i);
    }

    public String toString() {
        return "MJMediaItem(mediaType=" + this.f64640d + ", mediaPath=" + this.f64641e + ", thumbPath=" + this.f64642f + ", width=" + this.f64643g + ", height=" + this.f64644h + ", rotate=" + this.f64645i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f64640d.name());
        out.writeString(this.f64641e);
        out.writeString(this.f64642f);
        out.writeInt(this.f64643g);
        out.writeInt(this.f64644h);
        out.writeInt(this.f64645i);
    }

    public /* synthetic */ MJMediaItem(u0 u0Var, String str, String str2, int i16, int i17, int i18, int i19, i iVar) {
        this(u0Var, str, (i19 & 4) != 0 ? str : str2, (i19 & 8) != 0 ? -1 : i16, (i19 & 16) != 0 ? -1 : i17, (i19 & 32) != 0 ? 0 : i18);
    }
}
