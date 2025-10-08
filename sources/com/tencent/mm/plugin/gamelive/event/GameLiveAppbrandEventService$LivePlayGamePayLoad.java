package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.k;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LivePlayGamePayLoad", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class GameLiveAppbrandEventService$LivePlayGamePayLoad implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LivePlayGamePayLoad> CREATOR = new k();

    /* renamed from: d */
    public int f133575d;

    /* renamed from: e */
    public String f133576e;

    /* renamed from: f */
    public String f133577f;

    /* renamed from: g */
    public String f133578g;

    /* renamed from: h */
    public String f133579h;

    /* renamed from: i */
    public String f133580i;

    /* renamed from: m */
    public int f133581m;

    /* renamed from: n */
    public String f133582n;

    /* renamed from: o */
    public int f133583o;

    /* renamed from: p */
    public int f133584p;

    public GameLiveAppbrandEventService$LivePlayGamePayLoad(int i16, String str, String str2, String str3, String str4, String str5, int i17, String str6, int i18, int i19) {
        this.f133575d = i16;
        this.f133576e = str;
        this.f133577f = str2;
        this.f133578g = str3;
        this.f133579h = str4;
        this.f133580i = str5;
        this.f133581m = i17;
        this.f133582n = str6;
        this.f133583o = i18;
        this.f133584p = i19;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LivePlayGamePayLoad)) {
            return false;
        }
        GameLiveAppbrandEventService$LivePlayGamePayLoad gameLiveAppbrandEventService$LivePlayGamePayLoad = (GameLiveAppbrandEventService$LivePlayGamePayLoad) obj;
        return this.f133575d == gameLiveAppbrandEventService$LivePlayGamePayLoad.f133575d && o.b(this.f133576e, gameLiveAppbrandEventService$LivePlayGamePayLoad.f133576e) && o.b(this.f133577f, gameLiveAppbrandEventService$LivePlayGamePayLoad.f133577f) && o.b(this.f133578g, gameLiveAppbrandEventService$LivePlayGamePayLoad.f133578g) && o.b(this.f133579h, gameLiveAppbrandEventService$LivePlayGamePayLoad.f133579h) && o.b(this.f133580i, gameLiveAppbrandEventService$LivePlayGamePayLoad.f133580i) && this.f133581m == gameLiveAppbrandEventService$LivePlayGamePayLoad.f133581m && o.b(this.f133582n, gameLiveAppbrandEventService$LivePlayGamePayLoad.f133582n) && this.f133583o == gameLiveAppbrandEventService$LivePlayGamePayLoad.f133583o && this.f133584p == gameLiveAppbrandEventService$LivePlayGamePayLoad.f133584p;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f133575d) * 31;
        String str = this.f133576e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f133577f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f133578g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f133579h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f133580i;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + Integer.hashCode(this.f133581m)) * 31;
        String str6 = this.f133582n;
        return ((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Integer.hashCode(this.f133583o)) * 31) + Integer.hashCode(this.f133584p);
    }

    public String toString() {
        return "LivePlayGamePayLoad(join_team_mode=" + this.f133575d + ", title=" + this.f133576e + ", teamup_desc=" + this.f133577f + ", member_desc=" + this.f133578g + ", teamup_extra_data=" + this.f133579h + ", appid=" + this.f133580i + ", versionType=" + this.f133581m + ", path=" + this.f133582n + ", sourceId=" + this.f133583o + ", type=" + this.f133584p + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f133575d);
        out.writeString(this.f133576e);
        out.writeString(this.f133577f);
        out.writeString(this.f133578g);
        out.writeString(this.f133579h);
        out.writeString(this.f133580i);
        out.writeInt(this.f133581m);
        out.writeString(this.f133582n);
        out.writeInt(this.f133583o);
        out.writeInt(this.f133584p);
    }
}
