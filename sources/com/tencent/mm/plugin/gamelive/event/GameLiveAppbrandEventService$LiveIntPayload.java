package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.g;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveIntPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveIntPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveIntPayload> CREATOR = new g();

    /* renamed from: d */
    public final int f133569d;

    public GameLiveAppbrandEventService$LiveIntPayload(int i16) {
        this.f133569d = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GameLiveAppbrandEventService$LiveIntPayload) && this.f133569d == ((GameLiveAppbrandEventService$LiveIntPayload) obj).f133569d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f133569d);
    }

    public String toString() {
        return "LiveIntPayload(param=" + this.f133569d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f133569d);
    }
}
