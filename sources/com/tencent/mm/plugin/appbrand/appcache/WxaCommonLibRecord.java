package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/WxaCommonLibRecord;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class WxaCommonLibRecord implements Parcelable {
    public static final Parcelable.Creator<WxaCommonLibRecord> CREATOR = new u7();

    /* renamed from: d */
    public final int f71017d;

    /* renamed from: e */
    public final int f71018e;

    /* renamed from: f */
    public final String f71019f;

    /* renamed from: g */
    public final String f71020g;

    /* renamed from: h */
    public final String f71021h;

    /* renamed from: i */
    public final long f71022i;

    /* renamed from: m */
    public final long f71023m;

    /* renamed from: n */
    public final long f71024n;

    /* renamed from: o */
    public final long f71025o;

    /* renamed from: p */
    public final List f71026p;

    public WxaCommonLibRecord(int i16, int i17, String str, String downloadUrl, String str2, long j16, long j17, long j18, long j19, List list) {
        kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
        this.f71017d = i16;
        this.f71018e = i17;
        this.f71019f = str;
        this.f71020g = downloadUrl;
        this.f71021h = str2;
        this.f71022i = j16;
        this.f71023m = j17;
        this.f71024n = j18;
        this.f71025o = j19;
        this.f71026p = list;
    }

    public static WxaCommonLibRecord a(WxaCommonLibRecord wxaCommonLibRecord, int i16, int i17, String str, String str2, String str3, long j16, long j17, long j18, long j19, List list, int i18, Object obj) {
        int i19 = (i18 & 1) != 0 ? wxaCommonLibRecord.f71017d : i16;
        int i26 = (i18 & 2) != 0 ? wxaCommonLibRecord.f71018e : i17;
        String str4 = (i18 & 4) != 0 ? wxaCommonLibRecord.f71019f : str;
        String downloadUrl = (i18 & 8) != 0 ? wxaCommonLibRecord.f71020g : str2;
        String str5 = (i18 & 16) != 0 ? wxaCommonLibRecord.f71021h : str3;
        long j26 = (i18 & 32) != 0 ? wxaCommonLibRecord.f71022i : j16;
        long j27 = (i18 & 64) != 0 ? wxaCommonLibRecord.f71023m : j17;
        long j28 = (i18 & 128) != 0 ? wxaCommonLibRecord.f71024n : j18;
        long j29 = (i18 & 256) != 0 ? wxaCommonLibRecord.f71025o : j19;
        List list2 = (i18 & 512) != 0 ? wxaCommonLibRecord.f71026p : list;
        wxaCommonLibRecord.getClass();
        kotlin.jvm.internal.o.g(downloadUrl, "downloadUrl");
        return new WxaCommonLibRecord(i19, i26, str4, downloadUrl, str5, j26, j27, j28, j29, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaCommonLibRecord)) {
            return false;
        }
        WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) obj;
        return this.f71017d == wxaCommonLibRecord.f71017d && this.f71018e == wxaCommonLibRecord.f71018e && kotlin.jvm.internal.o.b(this.f71019f, wxaCommonLibRecord.f71019f) && kotlin.jvm.internal.o.b(this.f71020g, wxaCommonLibRecord.f71020g) && kotlin.jvm.internal.o.b(this.f71021h, wxaCommonLibRecord.f71021h) && this.f71022i == wxaCommonLibRecord.f71022i && this.f71023m == wxaCommonLibRecord.f71023m && this.f71024n == wxaCommonLibRecord.f71024n && this.f71025o == wxaCommonLibRecord.f71025o && kotlin.jvm.internal.o.b(this.f71026p, wxaCommonLibRecord.f71026p);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f71017d) * 31) + Integer.hashCode(this.f71018e)) * 31;
        String str = this.f71019f;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f71020g.hashCode()) * 31;
        String str2 = this.f71021h;
        int iHashCode3 = (((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.f71022i)) * 31) + Long.hashCode(this.f71023m)) * 31) + Long.hashCode(this.f71024n)) * 31) + Long.hashCode(this.f71025o)) * 31;
        List list = this.f71026p;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "WxaCommonLibRecord(version=" + this.f71017d + ", versionType=" + this.f71018e + ", filePath=" + this.f71019f + ", downloadUrl=" + this.f71020g + ", md5=" + this.f71021h + ", checksum=" + this.f71022i + ", createTime=" + this.f71023m + ", startTime=" + this.f71024n + ", endTime=" + this.f71025o + ", uinList=" + this.f71026p + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f71017d);
        out.writeInt(this.f71018e);
        out.writeString(this.f71019f);
        out.writeString(this.f71020g);
        out.writeString(this.f71021h);
        out.writeLong(this.f71022i);
        out.writeLong(this.f71023m);
        out.writeLong(this.f71024n);
        out.writeLong(this.f71025o);
        List list = this.f71026p;
        if (list == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            out.writeInt(((Number) it.next()).intValue());
        }
    }
}
