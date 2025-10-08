package com.tencent.mm.feature.gamelive;

import android.os.Parcel;
import android.os.Parcelable;
import j20.k;
import j20.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/feature/gamelive/GameLiveCommonService$IPCLiveControlData", "Landroid/os/Parcelable;", "j20/l", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class GameLiveCommonService$IPCLiveControlData implements Parcelable {
    public static final Parcelable.Creator<GameLiveCommonService$IPCLiveControlData> CREATOR = new k();

    /* renamed from: d, reason: collision with root package name */
    public final l f63185d;

    /* renamed from: e, reason: collision with root package name */
    public final String f63186e;

    /* renamed from: f, reason: collision with root package name */
    public final int f63187f;

    /* renamed from: g, reason: collision with root package name */
    public final Parcelable f63188g;

    public GameLiveCommonService$IPCLiveControlData(l action, String str, int i16, Parcelable parcelable) {
        o.g(action, "action");
        this.f63185d = action;
        this.f63186e = str;
        this.f63187f = i16;
        this.f63188g = parcelable;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveCommonService$IPCLiveControlData)) {
            return false;
        }
        GameLiveCommonService$IPCLiveControlData gameLiveCommonService$IPCLiveControlData = (GameLiveCommonService$IPCLiveControlData) obj;
        return this.f63185d == gameLiveCommonService$IPCLiveControlData.f63185d && o.b(this.f63186e, gameLiveCommonService$IPCLiveControlData.f63186e) && this.f63187f == gameLiveCommonService$IPCLiveControlData.f63187f && o.b(this.f63188g, gameLiveCommonService$IPCLiveControlData.f63188g);
    }

    public int hashCode() {
        int iHashCode = this.f63185d.hashCode() * 31;
        String str = this.f63186e;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f63187f)) * 31;
        Parcelable parcelable = this.f63188g;
        return iHashCode2 + (parcelable != null ? parcelable.hashCode() : 0);
    }

    public String toString() {
        return "IPCLiveControlData(action=" + this.f63185d + ", appId=" + this.f63186e + ", versionType=" + this.f63187f + ", payload=" + this.f63188g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f63185d.name());
        out.writeString(this.f63186e);
        out.writeInt(this.f63187f);
        out.writeParcelable(this.f63188g, i16);
    }

    public /* synthetic */ GameLiveCommonService$IPCLiveControlData(l lVar, String str, int i16, Parcelable parcelable, int i17, i iVar) {
        this(lVar, (i17 & 2) != 0 ? null : str, (i17 & 4) != 0 ? 0 : i16, (i17 & 8) != 0 ? null : parcelable);
    }
}
