package com.tencent.mm.modelmulti;

import android.os.Parcel;
import android.os.Parcelable;
import dv0.d;
import dv0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/modelmulti/BizScreenshotMsgInfo;", "Landroid/os/Parcelable;", "dv0/d", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class BizScreenshotMsgInfo implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f67109d;

    /* renamed from: e, reason: collision with root package name */
    public final String f67110e;

    /* renamed from: f, reason: collision with root package name */
    public final int f67111f;

    /* renamed from: g, reason: collision with root package name */
    public final long f67112g;

    /* renamed from: h, reason: collision with root package name */
    public final long f67113h;

    /* renamed from: i, reason: collision with root package name */
    public final long f67114i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f67108m = new d(null);
    public static final Parcelable.Creator<BizScreenshotMsgInfo> CREATOR = new e();

    public BizScreenshotMsgInfo(String screenshotId, String url, int i16, long j16, long j17, long j18) {
        o.g(screenshotId, "screenshotId");
        o.g(url, "url");
        this.f67109d = screenshotId;
        this.f67110e = url;
        this.f67111f = i16;
        this.f67112g = j16;
        this.f67113h = j17;
        this.f67114i = j18;
    }

    public final boolean a() {
        if (this.f67109d.length() > 0) {
            if (this.f67110e.length() > 0) {
                return true;
            }
        }
        return false;
    }

    public final un4.e b() {
        un4.e eVar = new un4.e();
        eVar.x(this.f67109d);
        eVar.t(this.f67110e);
        eVar.y(Long.valueOf(this.f67111f));
        eVar.u(Long.valueOf(this.f67112g));
        eVar.z(Long.valueOf(this.f67113h));
        eVar.w(Long.valueOf(this.f67114i));
        return eVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BizScreenshotMsgInfo)) {
            return false;
        }
        BizScreenshotMsgInfo bizScreenshotMsgInfo = (BizScreenshotMsgInfo) obj;
        return o.b(this.f67109d, bizScreenshotMsgInfo.f67109d) && o.b(this.f67110e, bizScreenshotMsgInfo.f67110e) && this.f67111f == bizScreenshotMsgInfo.f67111f && this.f67112g == bizScreenshotMsgInfo.f67112g && this.f67113h == bizScreenshotMsgInfo.f67113h && this.f67114i == bizScreenshotMsgInfo.f67114i;
    }

    public int hashCode() {
        return (((((((((this.f67109d.hashCode() * 31) + this.f67110e.hashCode()) * 31) + Integer.hashCode(this.f67111f)) * 31) + Long.hashCode(this.f67112g)) * 31) + Long.hashCode(this.f67113h)) * 31) + Long.hashCode(this.f67114i);
    }

    public String toString() {
        return "BizScreenshotMsgInfo(screenshotId=" + this.f67109d + ", url=" + this.f67110e + ", itemShowType=" + this.f67111f + ", biz=" + this.f67112g + ", mid=" + this.f67113h + ", idx=" + this.f67114i + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f67109d);
        out.writeString(this.f67110e);
        out.writeInt(this.f67111f);
        out.writeLong(this.f67112g);
        out.writeLong(this.f67113h);
        out.writeLong(this.f67114i);
    }
}
