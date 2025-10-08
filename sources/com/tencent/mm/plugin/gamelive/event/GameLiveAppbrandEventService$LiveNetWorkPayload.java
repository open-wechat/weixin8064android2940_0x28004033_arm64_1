package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.j;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveNetWorkPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveNetWorkPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveNetWorkPayload> CREATOR = new j();

    /* renamed from: d */
    public final int f133573d;

    /* renamed from: e */
    public final int f133574e;

    public GameLiveAppbrandEventService$LiveNetWorkPayload(int i16, int i17) {
        this.f133573d = i16;
        this.f133574e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LiveNetWorkPayload)) {
            return false;
        }
        GameLiveAppbrandEventService$LiveNetWorkPayload gameLiveAppbrandEventService$LiveNetWorkPayload = (GameLiveAppbrandEventService$LiveNetWorkPayload) obj;
        return this.f133573d == gameLiveAppbrandEventService$LiveNetWorkPayload.f133573d && this.f133574e == gameLiveAppbrandEventService$LiveNetWorkPayload.f133574e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f133573d) * 31) + Integer.hashCode(this.f133574e);
    }

    public String toString() {
        return "LiveNetWorkPayload(netQuality=" + this.f133573d + ", threshold=" + this.f133574e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f133573d);
        out.writeInt(this.f133574e);
    }
}
