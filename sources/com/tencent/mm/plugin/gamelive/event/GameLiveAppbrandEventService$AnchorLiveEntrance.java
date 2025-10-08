package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.a;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$AnchorLiveEntrance", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandEventService$AnchorLiveEntrance implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$AnchorLiveEntrance> CREATOR = new a();

    /* renamed from: d */
    public final int f133558d;

    /* renamed from: e */
    public final int f133559e;

    /* renamed from: f */
    public final long f133560f;

    public GameLiveAppbrandEventService$AnchorLiveEntrance(int i16, int i17, long j16) {
        this.f133558d = i16;
        this.f133559e = i17;
        this.f133560f = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$AnchorLiveEntrance)) {
            return false;
        }
        GameLiveAppbrandEventService$AnchorLiveEntrance gameLiveAppbrandEventService$AnchorLiveEntrance = (GameLiveAppbrandEventService$AnchorLiveEntrance) obj;
        return this.f133558d == gameLiveAppbrandEventService$AnchorLiveEntrance.f133558d && this.f133559e == gameLiveAppbrandEventService$AnchorLiveEntrance.f133559e && this.f133560f == gameLiveAppbrandEventService$AnchorLiveEntrance.f133560f;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f133558d) * 31) + Integer.hashCode(this.f133559e)) * 31) + Long.hashCode(this.f133560f);
    }

    public String toString() {
        return "AnchorLiveEntrance(id=" + this.f133558d + ", entranceType=" + this.f133559e + ", entranceId=" + this.f133560f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f133558d);
        out.writeInt(this.f133559e);
        out.writeLong(this.f133560f);
    }
}
