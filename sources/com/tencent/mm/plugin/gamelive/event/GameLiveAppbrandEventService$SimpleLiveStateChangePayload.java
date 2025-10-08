package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import sw2.o;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$SimpleLiveStateChangePayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class GameLiveAppbrandEventService$SimpleLiveStateChangePayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$SimpleLiveStateChangePayload> CREATOR = new o();

    /* renamed from: d */
    public final Map f133605d;

    public GameLiveAppbrandEventService$SimpleLiveStateChangePayload(Map data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f133605d = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GameLiveAppbrandEventService$SimpleLiveStateChangePayload) && kotlin.jvm.internal.o.b(this.f133605d, ((GameLiveAppbrandEventService$SimpleLiveStateChangePayload) obj).f133605d);
    }

    public int hashCode() {
        return this.f133605d.hashCode();
    }

    public String toString() {
        return "SimpleLiveStateChangePayload(data=" + this.f133605d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        Map map = this.f133605d;
        out.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            out.writeString((String) entry.getKey());
            out.writeInt(((Number) entry.getValue()).intValue());
        }
    }
}
