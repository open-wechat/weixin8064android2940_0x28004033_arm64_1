package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.h;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveMemberInfoListPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveMemberInfoListPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveMemberInfoListPayload> CREATOR = new h();

    /* renamed from: d */
    public List f133570d;

    public GameLiveAppbrandEventService$LiveMemberInfoListPayload(List list) {
        this.f133570d = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GameLiveAppbrandEventService$LiveMemberInfoListPayload) && o.b(this.f133570d, ((GameLiveAppbrandEventService$LiveMemberInfoListPayload) obj).f133570d);
    }

    public int hashCode() {
        List list = this.f133570d;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return "LiveMemberInfoListPayload(msgList=" + this.f133570d + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        List list = this.f133570d;
        if (list == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((GameLiveAppbrandEventService$LiveMemberInfoPayload) it.next()).writeToParcel(out, i16);
        }
    }
}
