package com.tencent.mm.advertise.util;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pj.h;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/advertise/util/MagicAdPushMsg;", "Landroid/os/Parcelable;", "ad-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class MagicAdPushMsg implements Parcelable {
    public static final Parcelable.Creator<MagicAdPushMsg> CREATOR = new h();

    /* renamed from: d */
    public final int f50535d;

    /* renamed from: e */
    public final long f50536e;

    /* renamed from: f */
    public final long f50537f;

    /* renamed from: g */
    public final long f50538g;

    /* renamed from: h */
    public final String f50539h;

    public MagicAdPushMsg(int i16, long j16, long j17, long j18, String traceid) {
        o.g(traceid, "traceid");
        this.f50535d = i16;
        this.f50536e = j16;
        this.f50537f = j17;
        this.f50538g = j18;
        this.f50539h = traceid;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagicAdPushMsg)) {
            return false;
        }
        MagicAdPushMsg magicAdPushMsg = (MagicAdPushMsg) obj;
        return this.f50535d == magicAdPushMsg.f50535d && this.f50536e == magicAdPushMsg.f50536e && this.f50537f == magicAdPushMsg.f50537f && this.f50538g == magicAdPushMsg.f50538g && o.b(this.f50539h, magicAdPushMsg.f50539h);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f50535d) * 31) + Long.hashCode(this.f50536e)) * 31) + Long.hashCode(this.f50537f)) * 31) + Long.hashCode(this.f50538g)) * 31) + this.f50539h.hashCode();
    }

    public String toString() {
        return "MagicAdPushMsg(opcpde=" + this.f50535d + ", aid=" + this.f50536e + ", slotid=" + this.f50537f + ", op_time=" + this.f50538g + ", traceid=" + this.f50539h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f50535d);
        out.writeLong(this.f50536e);
        out.writeLong(this.f50537f);
        out.writeLong(this.f50538g);
        out.writeString(this.f50539h);
    }
}
