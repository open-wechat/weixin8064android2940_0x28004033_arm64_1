package com.tencent.mm.plugin.voip.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.g9;

/* loaded from: classes13.dex */
public class VoipScoreState implements Parcelable {
    public static final Parcelable.Creator<VoipScoreState> CREATOR = new h2();

    /* renamed from: d, reason: collision with root package name */
    public String f166257d;

    /* renamed from: e, reason: collision with root package name */
    public int f166258e;

    /* renamed from: f, reason: collision with root package name */
    public int f166259f;

    /* renamed from: g, reason: collision with root package name */
    public long f166260g;

    /* renamed from: h, reason: collision with root package name */
    public long f166261h;

    /* renamed from: i, reason: collision with root package name */
    public long f166262i;

    public VoipScoreState() {
        this.f166257d = "";
        this.f166258e = -1;
        this.f166259f = -1;
        this.f166260g = -1L;
        this.f166261h = -1L;
        this.f166262i = 0L;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.VoipScoreState", "create VoipScoreState", new Object[0]);
    }

    public void a() {
        long jP = g9.p();
        this.f166261h = jP;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipScoreState", "markStartTalk, startTalkTime:%s", Long.valueOf(jP));
    }

    public void b(String str, int i16, int i17, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipScoreState", "setScoreState, roomId:%s, roomKey:%s, title:%s, interval:%s", Integer.valueOf(i17), Long.valueOf(j16), str, Integer.valueOf(i16));
        this.f166259f = i17;
        this.f166260g = j16;
        if (x8.K0(str)) {
            return;
        }
        try {
            String str2 = new String(Base64.decode(str.getBytes(), 0));
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.VoipScoreState", "setScoreState, title:%s, interval:%s", str2, Integer.valueOf(i16));
            this.f166258e = i16;
            this.f166257d = str2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VoipScoreState", e16, "setScoreState error: %s", e16.getMessage());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "VoipScoreState{scoreTitle='" + this.f166257d + "', scoreIntervalDay=" + this.f166258e + ", roomId=" + this.f166259f + ", roomKey=" + this.f166260g + ", startTalkTime=" + this.f166261h + ", lastShowScoreTime=" + this.f166262i + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f166257d);
        parcel.writeInt(this.f166258e);
        parcel.writeInt(this.f166259f);
        parcel.writeLong(this.f166260g);
        parcel.writeLong(this.f166261h);
        parcel.writeLong(this.f166262i);
    }

    public VoipScoreState(Parcel parcel) {
        this.f166257d = "";
        this.f166258e = -1;
        this.f166259f = -1;
        this.f166260g = -1L;
        this.f166261h = -1L;
        this.f166262i = 0L;
        this.f166257d = parcel.readString();
        this.f166258e = parcel.readInt();
        this.f166259f = parcel.readInt();
        this.f166260g = parcel.readLong();
        this.f166261h = parcel.readLong();
        this.f166262i = parcel.readLong();
    }
}
