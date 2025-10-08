package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.autogen.mmdata.rpt.WeAppQualitySystemGetDownloadCGIStruct;
import com.tencent.mm.plugin.appbrand.report.model.kv_14609;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class AppStartupPerformanceReportBundle implements Parcelable, com.tencent.mm.plugin.appbrand.jsapi.f0 {
    public static final Parcelable.Creator<AppStartupPerformanceReportBundle> CREATOR = new j3();

    /* renamed from: d, reason: collision with root package name */
    public final String f79533d;

    /* renamed from: e, reason: collision with root package name */
    public final List f79534e;

    /* renamed from: f, reason: collision with root package name */
    public final List f79535f;

    /* renamed from: g, reason: collision with root package name */
    public long f79536g;

    /* renamed from: h, reason: collision with root package name */
    public long f79537h;

    /* renamed from: i, reason: collision with root package name */
    public long f79538i;

    /* renamed from: m, reason: collision with root package name */
    public long f79539m;

    /* renamed from: n, reason: collision with root package name */
    public long f79540n;

    /* renamed from: o, reason: collision with root package name */
    public long f79541o;

    /* renamed from: p, reason: collision with root package name */
    public long f79542p;

    /* renamed from: q, reason: collision with root package name */
    public long f79543q;

    /* renamed from: r, reason: collision with root package name */
    public long f79544r;

    /* renamed from: s, reason: collision with root package name */
    public long f79545s;

    /* renamed from: t, reason: collision with root package name */
    public int f79546t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f79547u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f79548v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f79549w;

    public AppStartupPerformanceReportBundle(String str) {
        this.f79533d = str;
        this.f79534e = new LinkedList();
        this.f79535f = new LinkedList();
    }

    public boolean a() {
        List<kv_14609> list = this.f79535f;
        if (list == null) {
            return false;
        }
        for (kv_14609 kv_14609Var : list) {
            if (kv_14609Var != null) {
                if (kv_14609Var.f82945t > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f79533d);
        List list = this.f79534e;
        if (com.tencent.mm.sdk.platformtools.x8.L0(list)) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(((WeAppQualitySystemGetDownloadCGIStruct) it.next()).m());
            }
        }
        parcel.writeTypedList(this.f79535f);
        parcel.writeByte(this.f79547u ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f79536g);
        parcel.writeLong(this.f79537h);
        parcel.writeLong(this.f79538i);
        parcel.writeLong(this.f79539m);
        parcel.writeLong(this.f79540n);
        parcel.writeLong(this.f79541o);
        parcel.writeByte(this.f79548v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f79549w ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f79542p);
        parcel.writeLong(this.f79543q);
        parcel.writeInt(this.f79546t);
    }

    public AppStartupPerformanceReportBundle(Parcel parcel, j3 j3Var) {
        this.f79533d = parcel.readString();
        this.f79534e = new LinkedList();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            for (int i17 = 0; i17 < i16; i17++) {
                ((LinkedList) this.f79534e).add(new WeAppQualitySystemGetDownloadCGIStruct(parcel.readString()));
            }
        }
        this.f79535f = parcel.createTypedArrayList(kv_14609.CREATOR);
        this.f79547u = parcel.readByte() > 0;
        this.f79536g = parcel.readLong();
        this.f79537h = parcel.readLong();
        this.f79538i = parcel.readLong();
        this.f79539m = parcel.readLong();
        this.f79540n = parcel.readLong();
        this.f79541o = parcel.readLong();
        this.f79548v = parcel.readByte() > 0;
        this.f79549w = parcel.readByte() > 0;
        this.f79542p = parcel.readLong();
        this.f79543q = parcel.readLong();
        this.f79546t = parcel.readInt();
    }
}
