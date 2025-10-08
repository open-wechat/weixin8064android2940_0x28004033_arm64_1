package com.tencent.mm.plugin.appbrand.task;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public class AppBrandPreloadProfiler implements Parcelable {
    public static final Parcelable.Creator<AppBrandPreloadProfiler> CREATOR = new p();

    /* renamed from: d, reason: collision with root package name */
    public long f83781d;

    /* renamed from: e, reason: collision with root package name */
    public int f83782e;

    /* renamed from: f, reason: collision with root package name */
    public String f83783f;

    /* renamed from: g, reason: collision with root package name */
    public String f83784g;

    /* renamed from: h, reason: collision with root package name */
    public long f83785h;

    /* renamed from: i, reason: collision with root package name */
    public long f83786i;

    /* renamed from: m, reason: collision with root package name */
    public long f83787m;

    /* renamed from: n, reason: collision with root package name */
    public long f83788n;

    public AppBrandPreloadProfiler() {
        this.f83781d = Database.DictDefaultMatchValue;
        this.f83785h = Database.DictDefaultMatchValue;
        this.f83786i = Database.DictDefaultMatchValue;
        this.f83787m = Database.DictDefaultMatchValue;
        this.f83788n = Database.DictDefaultMatchValue;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        long j16 = this.f83781d;
        if (j16 != Database.DictDefaultMatchValue) {
            long j17 = this.f83785h;
            if (j17 != Database.DictDefaultMatchValue && this.f83786i != Database.DictDefaultMatchValue && this.f83787m != Database.DictDefaultMatchValue) {
                return x8.z1("[AppBrandPreloadProfiler] process-start costs [%d]ms, trans-thread costs [%d]ms, preload component costs [%d]ms", Long.valueOf(j17 - j16), Long.valueOf(this.f83786i - this.f83785h), Long.valueOf(this.f83787m - this.f83786i));
            }
        }
        return x8.z1("[AppBrandPreloadProfiler] in panic req = [%d]ms, process = [%d]ms, start = [%d]ms, end = [%d]ms", Long.valueOf(j16), Long.valueOf(this.f83785h), Long.valueOf(this.f83786i), Long.valueOf(this.f83787m));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f83781d);
        parcel.writeLong(this.f83785h);
        parcel.writeLong(this.f83786i);
        parcel.writeLong(this.f83787m);
        parcel.writeLong(this.f83788n);
        parcel.writeString(this.f83783f);
        parcel.writeString(this.f83784g);
    }

    public AppBrandPreloadProfiler(Parcel parcel) {
        this.f83781d = Database.DictDefaultMatchValue;
        this.f83785h = Database.DictDefaultMatchValue;
        this.f83786i = Database.DictDefaultMatchValue;
        this.f83787m = Database.DictDefaultMatchValue;
        this.f83788n = Database.DictDefaultMatchValue;
        this.f83781d = parcel.readLong();
        this.f83785h = parcel.readLong();
        this.f83786i = parcel.readLong();
        this.f83787m = parcel.readLong();
        this.f83788n = parcel.readLong();
        this.f83783f = parcel.readString();
        this.f83784g = parcel.readString();
    }
}
