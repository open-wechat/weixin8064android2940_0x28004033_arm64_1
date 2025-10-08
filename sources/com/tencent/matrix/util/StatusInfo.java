package com.tencent.matrix.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vi.e0;
import vi.h0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/matrix/util/StatusInfo;", "Landroid/os/Parcelable;", "vi/h0", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class StatusInfo implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f34540d;

    /* renamed from: e, reason: collision with root package name */
    public final long f34541e;

    /* renamed from: f, reason: collision with root package name */
    public final long f34542f;

    /* renamed from: g, reason: collision with root package name */
    public final long f34543g;

    /* renamed from: h, reason: collision with root package name */
    public final long f34544h;

    /* renamed from: i, reason: collision with root package name */
    public final long f34545i;

    /* renamed from: m, reason: collision with root package name */
    public final int f34546m;

    /* renamed from: n, reason: collision with root package name */
    public final int f34547n;

    /* renamed from: o, reason: collision with root package name */
    public static final h0 f34539o = new h0(null);
    public static final Parcelable.Creator<StatusInfo> CREATOR = new e0();

    public StatusInfo(String state, long j16, long j17, long j18, long j19, long j26, int i16, int i17) {
        o.g(state, "state");
        this.f34540d = state;
        this.f34541e = j16;
        this.f34542f = j17;
        this.f34543g = j18;
        this.f34544h = j19;
        this.f34545i = j26;
        this.f34546m = i16;
        this.f34547n = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusInfo)) {
            return false;
        }
        StatusInfo statusInfo = (StatusInfo) obj;
        return o.b(this.f34540d, statusInfo.f34540d) && this.f34541e == statusInfo.f34541e && this.f34542f == statusInfo.f34542f && this.f34543g == statusInfo.f34543g && this.f34544h == statusInfo.f34544h && this.f34545i == statusInfo.f34545i && this.f34546m == statusInfo.f34546m && this.f34547n == statusInfo.f34547n;
    }

    public int hashCode() {
        String str = this.f34540d;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j16 = this.f34541e;
        int i16 = ((iHashCode * 31) + ((int) (j16 ^ (j16 >>> 32)))) * 31;
        long j17 = this.f34542f;
        int i17 = (i16 + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f34543g;
        int i18 = (i17 + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f34544h;
        int i19 = (i18 + ((int) (j19 ^ (j19 >>> 32)))) * 31;
        long j26 = this.f34545i;
        return ((((i19 + ((int) (j26 ^ (j26 >>> 32)))) * 31) + this.f34546m) * 31) + this.f34547n;
    }

    public String toString() {
        String str = String.format("%-21s %-21s %-21s %-21s %-21s %-21s %-21s %-21s", Arrays.copyOf(new Object[]{"State=" + this.f34540d, "FDSize=" + this.f34541e, "VmSize=" + this.f34542f + " K", "VmRss=" + this.f34543g + " K", "VmSwap=" + this.f34544h + " K", "Threads=" + this.f34545i, "oom_adj=" + this.f34546m, "oom_score_adj=" + this.f34547n}, 8));
        o.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f34540d);
        parcel.writeLong(this.f34541e);
        parcel.writeLong(this.f34542f);
        parcel.writeLong(this.f34543g);
        parcel.writeLong(this.f34544h);
        parcel.writeLong(this.f34545i);
        parcel.writeInt(this.f34546m);
        parcel.writeInt(this.f34547n);
    }
}
