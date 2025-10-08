package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.i;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveMemberInfoPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveMemberInfoPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveMemberInfoPayload> CREATOR = new i();

    /* renamed from: d */
    public String f133571d;

    /* renamed from: e */
    public int f133572e;

    public GameLiveAppbrandEventService$LiveMemberInfoPayload(String str, int i16) {
        this.f133571d = str;
        this.f133572e = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LiveMemberInfoPayload)) {
            return false;
        }
        GameLiveAppbrandEventService$LiveMemberInfoPayload gameLiveAppbrandEventService$LiveMemberInfoPayload = (GameLiveAppbrandEventService$LiveMemberInfoPayload) obj;
        return o.b(this.f133571d, gameLiveAppbrandEventService$LiveMemberInfoPayload.f133571d) && this.f133572e == gameLiveAppbrandEventService$LiveMemberInfoPayload.f133572e;
    }

    public int hashCode() {
        String str = this.f133571d;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f133572e);
    }

    public String toString() {
        return "LiveMemberInfoPayload(nickname=" + this.f133571d + ", rewardAmountInHeat=" + this.f133572e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f133571d);
        out.writeInt(this.f133572e);
    }
}
