package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.e;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload> CREATOR = new e();

    /* renamed from: d */
    public long f133561d;

    /* renamed from: e */
    public long f133562e;

    /* renamed from: f */
    public long f133563f;

    /* renamed from: g */
    public long f133564g;

    /* renamed from: h */
    public long f133565h;

    /* renamed from: i */
    public List f133566i;

    public GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload(long j16, long j17, long j18, long j19, long j26, List list) {
        this.f133561d = j16;
        this.f133562e = j17;
        this.f133563f = j18;
        this.f133564g = j19;
        this.f133565h = j26;
        this.f133566i = list;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload)) {
            return false;
        }
        GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload = (GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload) obj;
        return this.f133561d == gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133561d && this.f133562e == gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133562e && this.f133563f == gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133563f && this.f133564g == gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133564g && this.f133565h == gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133565h && o.b(this.f133566i, gameLiveAppbrandEventService$LiveCommentWrapperInfoPayload.f133566i);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.f133561d) * 31) + Long.hashCode(this.f133562e)) * 31) + Long.hashCode(this.f133563f)) * 31) + Long.hashCode(this.f133564g)) * 31) + Long.hashCode(this.f133565h)) * 31;
        List list = this.f133566i;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "LiveCommentWrapperInfoPayload(liveId=" + this.f133561d + ", currOnlineCount=" + this.f133562e + ", totalViewCount=" + this.f133563f + ", currLikeCount=" + this.f133564g + ", totalRewardCount=" + this.f133565h + ", msgList=" + this.f133566i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeLong(this.f133561d);
        out.writeLong(this.f133562e);
        out.writeLong(this.f133563f);
        out.writeLong(this.f133564g);
        out.writeLong(this.f133565h);
        List list = this.f133566i;
        if (list == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((GameLiveAppbrandEventService$LiveSingleCommentPayload) it.next()).writeToParcel(out, i16);
        }
    }
}
