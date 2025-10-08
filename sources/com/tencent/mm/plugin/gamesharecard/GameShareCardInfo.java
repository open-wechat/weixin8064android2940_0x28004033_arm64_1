package com.tencent.mm.plugin.gamesharecard;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import uw2.e;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/gamesharecard/GameShareCardInfo;", "Landroid/os/Parcelable;", "plugin-gamesharecard.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final /* data */ class GameShareCardInfo implements Parcelable {
    public static final Parcelable.Creator<GameShareCardInfo> CREATOR = new e();

    /* renamed from: d */
    public final LiteAppBizDataInfo f133642d;

    /* renamed from: e */
    public final String f133643e;

    /* renamed from: f */
    public final String f133644f;

    /* renamed from: g */
    public final String f133645g;

    /* renamed from: h */
    public final int f133646h;

    /* renamed from: i */
    public final int f133647i;

    /* renamed from: m */
    public final String f133648m;

    /* renamed from: n */
    public final String f133649n;

    public GameShareCardInfo(LiteAppBizDataInfo liteAppInfo, String gameShareId, String gameShareData, String title, int i16, int i17, String str, String desc) {
        o.g(liteAppInfo, "liteAppInfo");
        o.g(gameShareId, "gameShareId");
        o.g(gameShareData, "gameShareData");
        o.g(title, "title");
        o.g(desc, "desc");
        this.f133642d = liteAppInfo;
        this.f133643e = gameShareId;
        this.f133644f = gameShareData;
        this.f133645g = title;
        this.f133646h = i16;
        this.f133647i = i17;
        this.f133648m = str;
        this.f133649n = desc;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameShareCardInfo)) {
            return false;
        }
        GameShareCardInfo gameShareCardInfo = (GameShareCardInfo) obj;
        return o.b(this.f133642d, gameShareCardInfo.f133642d) && o.b(this.f133643e, gameShareCardInfo.f133643e) && o.b(this.f133644f, gameShareCardInfo.f133644f) && o.b(this.f133645g, gameShareCardInfo.f133645g) && this.f133646h == gameShareCardInfo.f133646h && this.f133647i == gameShareCardInfo.f133647i && o.b(this.f133648m, gameShareCardInfo.f133648m) && o.b(this.f133649n, gameShareCardInfo.f133649n);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f133642d.hashCode() * 31) + this.f133643e.hashCode()) * 31) + this.f133644f.hashCode()) * 31) + this.f133645g.hashCode()) * 31) + Integer.hashCode(this.f133646h)) * 31) + Integer.hashCode(this.f133647i)) * 31;
        String str = this.f133648m;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f133649n.hashCode();
    }

    public String toString() {
        return "GameShareCardInfo(liteAppInfo=" + this.f133642d + ", gameShareId=" + this.f133643e + ", gameShareData=" + this.f133644f + ", title=" + this.f133645g + ", isVideo=" + this.f133646h + ", duration=" + this.f133647i + ", srcId=" + this.f133648m + ", desc=" + this.f133649n + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        this.f133642d.writeToParcel(out, i16);
        out.writeString(this.f133643e);
        out.writeString(this.f133644f);
        out.writeString(this.f133645g);
        out.writeInt(this.f133646h);
        out.writeInt(this.f133647i);
        out.writeString(this.f133648m);
        out.writeString(this.f133649n);
    }
}
