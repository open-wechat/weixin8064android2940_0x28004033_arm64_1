package com.tencent.mm.feature_api.recordvideo;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qc0.t;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature_api/recordvideo/INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo", "Landroid/os/Parcelable;", "recordvideo-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo implements Parcelable {
    public static final Parcelable.Creator<INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo> CREATOR = new t();

    /* renamed from: d */
    public final String f63892d;

    /* renamed from: e */
    public final String f63893e;

    /* renamed from: f */
    public final String f63894f;

    /* renamed from: g */
    public final List f63895g;

    /* renamed from: h */
    public final String f63896h;

    /* renamed from: i */
    public final int f63897i;

    /* renamed from: m */
    public final int f63898m;

    public INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo(String musicId, String streamUrl, String songName, List singers, String coverUrl, int i16, int i17) {
        o.g(musicId, "musicId");
        o.g(streamUrl, "streamUrl");
        o.g(songName, "songName");
        o.g(singers, "singers");
        o.g(coverUrl, "coverUrl");
        this.f63892d = musicId;
        this.f63893e = streamUrl;
        this.f63894f = songName;
        this.f63895g = singers;
        this.f63896h = coverUrl;
        this.f63897i = i16;
        this.f63898m = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo)) {
            return false;
        }
        INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo = (INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo) obj;
        return o.b(this.f63892d, iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63892d) && o.b(this.f63893e, iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63893e) && o.b(this.f63894f, iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63894f) && o.b(this.f63895g, iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63895g) && o.b(this.f63896h, iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63896h) && this.f63897i == iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63897i && this.f63898m == iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63898m;
    }

    public int hashCode() {
        return (((((((((((this.f63892d.hashCode() * 31) + this.f63893e.hashCode()) * 31) + this.f63894f.hashCode()) * 31) + this.f63895g.hashCode()) * 31) + this.f63896h.hashCode()) * 31) + Integer.hashCode(this.f63897i)) * 31) + Integer.hashCode(this.f63898m);
    }

    public String toString() {
        return "NewLifeSelectedMusicInfo(musicId=" + this.f63892d + ", streamUrl=" + this.f63893e + ", songName=" + this.f63894f + ", singers=" + this.f63895g + ", coverUrl=" + this.f63896h + ", duration=" + this.f63897i + ", musicType=" + this.f63898m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f63892d);
        out.writeString(this.f63893e);
        out.writeString(this.f63894f);
        out.writeStringList(this.f63895g);
        out.writeString(this.f63896h);
        out.writeInt(this.f63897i);
        out.writeInt(this.f63898m);
    }
}
