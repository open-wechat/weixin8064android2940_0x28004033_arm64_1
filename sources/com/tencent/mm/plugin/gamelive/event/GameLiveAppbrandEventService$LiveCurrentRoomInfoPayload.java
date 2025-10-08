package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.f;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload> CREATOR = new f();

    /* renamed from: d */
    public final int f133567d;

    /* renamed from: e */
    public final String f133568e;

    public GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload(int i16, String str) {
        this.f133567d = i16;
        this.f133568e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload)) {
            return false;
        }
        GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload gameLiveAppbrandEventService$LiveCurrentRoomInfoPayload = (GameLiveAppbrandEventService$LiveCurrentRoomInfoPayload) obj;
        return this.f133567d == gameLiveAppbrandEventService$LiveCurrentRoomInfoPayload.f133567d && o.b(this.f133568e, gameLiveAppbrandEventService$LiveCurrentRoomInfoPayload.f133568e);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f133567d) * 31;
        String str = this.f133568e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LiveCurrentRoomInfoPayload(startTime=" + this.f133567d + ", topic=" + this.f133568e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f133567d);
        out.writeString(this.f133568e);
    }
}
