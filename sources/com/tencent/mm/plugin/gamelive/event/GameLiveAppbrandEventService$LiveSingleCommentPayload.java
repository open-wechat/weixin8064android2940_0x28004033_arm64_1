package com.tencent.mm.plugin.gamelive.event;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sw2.l;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/gamelive/event/GameLiveAppbrandEventService$LiveSingleCommentPayload", "Landroid/os/Parcelable;", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class GameLiveAppbrandEventService$LiveSingleCommentPayload implements Parcelable {
    public static final Parcelable.Creator<GameLiveAppbrandEventService$LiveSingleCommentPayload> CREATOR = new l();

    /* renamed from: d */
    public Integer f133585d;

    /* renamed from: e */
    public String f133586e;

    /* renamed from: f */
    public String f133587f;

    /* renamed from: g */
    public String f133588g;

    /* renamed from: h */
    public Integer f133589h;

    /* renamed from: i */
    public Long f133590i;

    /* renamed from: m */
    public Integer f133591m;

    /* renamed from: n */
    public Integer f133592n;

    /* renamed from: o */
    public String f133593o;

    /* renamed from: p */
    public String f133594p;

    /* renamed from: q */
    public String f133595q;

    /* renamed from: r */
    public int f133596r;

    public GameLiveAppbrandEventService$LiveSingleCommentPayload(Integer num, String str, String str2, String str3, Integer num2, Long l16, Integer num3, Integer num4, String str4, String str5, String str6, int i16) {
        this.f133585d = num;
        this.f133586e = str;
        this.f133587f = str2;
        this.f133588g = str3;
        this.f133589h = num2;
        this.f133590i = l16;
        this.f133591m = num3;
        this.f133592n = num4;
        this.f133593o = str4;
        this.f133594p = str5;
        this.f133595q = str6;
        this.f133596r = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameLiveAppbrandEventService$LiveSingleCommentPayload)) {
            return false;
        }
        GameLiveAppbrandEventService$LiveSingleCommentPayload gameLiveAppbrandEventService$LiveSingleCommentPayload = (GameLiveAppbrandEventService$LiveSingleCommentPayload) obj;
        return o.b(this.f133585d, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133585d) && o.b(this.f133586e, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133586e) && o.b(this.f133587f, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133587f) && o.b(this.f133588g, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133588g) && o.b(this.f133589h, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133589h) && o.b(this.f133590i, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133590i) && o.b(this.f133591m, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133591m) && o.b(this.f133592n, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133592n) && o.b(this.f133593o, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133593o) && o.b(this.f133594p, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133594p) && o.b(this.f133595q, gameLiveAppbrandEventService$LiveSingleCommentPayload.f133595q) && this.f133596r == gameLiveAppbrandEventService$LiveSingleCommentPayload.f133596r;
    }

    public int hashCode() {
        Integer num = this.f133585d;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f133586e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f133587f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f133588g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.f133589h;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l16 = this.f133590i;
        int iHashCode6 = (iHashCode5 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Integer num3 = this.f133591m;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f133592n;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.f133593o;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f133594p;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f133595q;
        return ((iHashCode10 + (str6 != null ? str6.hashCode() : 0)) * 31) + Integer.hashCode(this.f133596r);
    }

    public String toString() {
        return "LiveSingleCommentPayload(msgType=" + this.f133585d + ", senderNickName=" + this.f133586e + ", senderHeadImgUrl=" + this.f133587f + ", content=" + this.f133588g + ", msgCreateTime=" + this.f133589h + ", msgSeq=" + this.f133590i + ", comboRewardCount=" + this.f133591m + ", rankingPosition=" + this.f133592n + ", rewardProductId=" + this.f133593o + ", thumbnailFileUrl=" + this.f133594p + ", giftName=" + this.f133595q + ", comboProductCount=" + this.f133596r + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        Integer num = this.f133585d;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        out.writeString(this.f133586e);
        out.writeString(this.f133587f);
        out.writeString(this.f133588g);
        Integer num2 = this.f133589h;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
        Long l16 = this.f133590i;
        if (l16 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeLong(l16.longValue());
        }
        Integer num3 = this.f133591m;
        if (num3 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num3.intValue());
        }
        Integer num4 = this.f133592n;
        if (num4 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num4.intValue());
        }
        out.writeString(this.f133593o);
        out.writeString(this.f133594p);
        out.writeString(this.f133595q);
        out.writeInt(this.f133596r);
    }
}
