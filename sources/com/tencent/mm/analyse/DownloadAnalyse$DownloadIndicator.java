package com.tencent.mm.analyse;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import tj.b;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/analyse/DownloadAnalyse$DownloadIndicator", "Landroid/os/Parcelable;", "feature-cdn_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class DownloadAnalyse$DownloadIndicator implements Parcelable {
    public static final Parcelable.Creator<DownloadAnalyse$DownloadIndicator> CREATOR = new b();

    /* renamed from: d */
    public final long f50541d;

    /* renamed from: e */
    public final String f50542e;

    /* renamed from: f */
    public final String f50543f;

    /* renamed from: g */
    public final String f50544g;

    /* renamed from: h */
    public String f50545h;

    /* renamed from: i */
    public long f50546i;

    /* renamed from: m */
    public long f50547m;

    /* renamed from: n */
    public long f50548n;

    /* renamed from: o */
    public final String f50549o;

    /* renamed from: p */
    public final boolean f50550p;

    /* renamed from: q */
    public final int f50551q;

    /* renamed from: r */
    public final String f50552r;

    public DownloadAnalyse$DownloadIndicator(long j16, String str, String snsID, String mediaID, String downloadFlag, long j17, long j18, long j19, String str2, boolean z16, int i16, String url) {
        o.g(snsID, "snsID");
        o.g(mediaID, "mediaID");
        o.g(downloadFlag, "downloadFlag");
        o.g(url, "url");
        this.f50541d = j16;
        this.f50542e = str;
        this.f50543f = snsID;
        this.f50544g = mediaID;
        this.f50545h = downloadFlag;
        this.f50546i = j17;
        this.f50547m = j18;
        this.f50548n = j19;
        this.f50549o = str2;
        this.f50550p = z16;
        this.f50551q = i16;
        this.f50552r = url;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadAnalyse$DownloadIndicator)) {
            return false;
        }
        DownloadAnalyse$DownloadIndicator downloadAnalyse$DownloadIndicator = (DownloadAnalyse$DownloadIndicator) obj;
        return this.f50541d == downloadAnalyse$DownloadIndicator.f50541d && o.b(this.f50542e, downloadAnalyse$DownloadIndicator.f50542e) && o.b(this.f50543f, downloadAnalyse$DownloadIndicator.f50543f) && o.b(this.f50544g, downloadAnalyse$DownloadIndicator.f50544g) && o.b(this.f50545h, downloadAnalyse$DownloadIndicator.f50545h) && this.f50546i == downloadAnalyse$DownloadIndicator.f50546i && this.f50547m == downloadAnalyse$DownloadIndicator.f50547m && this.f50548n == downloadAnalyse$DownloadIndicator.f50548n && o.b(this.f50549o, downloadAnalyse$DownloadIndicator.f50549o) && this.f50550p == downloadAnalyse$DownloadIndicator.f50550p && this.f50551q == downloadAnalyse$DownloadIndicator.f50551q && o.b(this.f50552r, downloadAnalyse$DownloadIndicator.f50552r);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f50541d) * 31;
        String str = this.f50542e;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f50543f.hashCode()) * 31) + this.f50544g.hashCode()) * 31) + this.f50545h.hashCode()) * 31) + Long.hashCode(this.f50546i)) * 31) + Long.hashCode(this.f50547m)) * 31) + Long.hashCode(this.f50548n)) * 31;
        String str2 = this.f50549o;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f50550p)) * 31) + Integer.hashCode(this.f50551q)) * 31) + this.f50552r.hashCode();
    }

    public String toString() {
        return "DownloadIndicator(timeStamp=" + this.f50541d + ", taskID=" + this.f50542e + ", snsID=" + this.f50543f + ", mediaID=" + this.f50544g + ", downloadFlag=" + this.f50545h + ", totalSize=" + this.f50546i + ", downloadSize=" + this.f50547m + ", wasterSize=" + this.f50548n + ", savePath=" + this.f50549o + ", download=" + this.f50550p + ", fileType=" + this.f50551q + ", url=" + this.f50552r + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeLong(this.f50541d);
        out.writeString(this.f50542e);
        out.writeString(this.f50543f);
        out.writeString(this.f50544g);
        out.writeString(this.f50545h);
        out.writeLong(this.f50546i);
        out.writeLong(this.f50547m);
        out.writeLong(this.f50548n);
        out.writeString(this.f50549o);
        out.writeInt(this.f50550p ? 1 : 0);
        out.writeInt(this.f50551q);
        out.writeString(this.f50552r);
    }
}
