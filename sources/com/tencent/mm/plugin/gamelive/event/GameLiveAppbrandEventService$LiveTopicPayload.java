package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.n;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveTopicPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveTopicPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveTopicPayload> CREATOR = new n();

    /* renamed from: d */
    public final String f133602d;

    /* renamed from: e */
    public final boolean f133603e;

    /* renamed from: f */
    public final String f133604f;

    public GameLiveAppbrandEventService$LiveTopicPayload(String topic, boolean z16, String str) {
        o.g(topic, "topic");
        this.f133602d = topic;
        this.f133603e = z16;
        this.f133604f = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LiveTopicPayload)) {
            return false;
        }
        GameLiveAppbrandEventService$LiveTopicPayload gameLiveAppbrandEventService$LiveTopicPayload = (GameLiveAppbrandEventService$LiveTopicPayload) obj;
        return o.b(this.f133602d, gameLiveAppbrandEventService$LiveTopicPayload.f133602d) && this.f133603e == gameLiveAppbrandEventService$LiveTopicPayload.f133603e && o.b(this.f133604f, gameLiveAppbrandEventService$LiveTopicPayload.f133604f);
    }

    public int hashCode() {
        int iHashCode = ((this.f133602d.hashCode() * 31) + Boolean.hashCode(this.f133603e)) * 31;
        String str = this.f133604f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LiveTopicPayload(topic=" + this.f133602d + ", ret=" + this.f133603e + ", errMsg=" + this.f133604f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f133602d);
        out.writeInt(this.f133603e ? 1 : 0);
        out.writeString(this.f133604f);
    }
}
