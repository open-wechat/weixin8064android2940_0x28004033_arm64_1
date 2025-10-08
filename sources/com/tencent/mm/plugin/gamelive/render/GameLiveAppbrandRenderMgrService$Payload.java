package com.tencent.mm.plugin.gamelive.render;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tw2.q;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/render/GameLiveAppbrandRenderMgrService$Payload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandRenderMgrService$Payload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandRenderMgrService$Payload> CREATOR = new q();

    /* renamed from: d */
    public final int f133640d;

    /* renamed from: e */
    public final int f133641e;

    public GameLiveAppbrandRenderMgrService$Payload(int i16, int i17) {
        this.f133640d = i16;
        this.f133641e = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandRenderMgrService$Payload)) {
            return false;
        }
        GameLiveAppbrandRenderMgrService$Payload gameLiveAppbrandRenderMgrService$Payload = (GameLiveAppbrandRenderMgrService$Payload) obj;
        return this.f133640d == gameLiveAppbrandRenderMgrService$Payload.f133640d && this.f133641e == gameLiveAppbrandRenderMgrService$Payload.f133641e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f133640d) * 31) + Integer.hashCode(this.f133641e);
    }

    public String toString() {
        return "Payload(width=" + this.f133640d + ", height=" + this.f133641e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f133640d);
        out.writeInt(this.f133641e);
    }
}
