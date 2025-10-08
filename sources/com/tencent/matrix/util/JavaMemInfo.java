package com.tencent.matrix.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vi.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/matrix/util/JavaMemInfo;", "Landroid/os/Parcelable;", "CREATOR", "vi/f", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class JavaMemInfo implements Parcelable {
    public static final f CREATOR = new f(null);

    /* renamed from: d */
    public final long f34502d;

    /* renamed from: e */
    public final long f34503e;

    /* renamed from: f */
    public final long f34504f;

    /* renamed from: g */
    public final long f34505g;

    /* renamed from: h */
    public final int f34506h;

    /* renamed from: i */
    public final int f34507i;

    public JavaMemInfo(long j16, long j17, long j18, long j19, int i16, int i17) {
        this.f34502d = j16;
        this.f34503e = j17;
        this.f34504f = j18;
        this.f34505g = j19;
        this.f34506h = i16;
        this.f34507i = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JavaMemInfo)) {
            return false;
        }
        JavaMemInfo javaMemInfo = (JavaMemInfo) obj;
        return this.f34502d == javaMemInfo.f34502d && this.f34503e == javaMemInfo.f34503e && this.f34504f == javaMemInfo.f34504f && this.f34505g == javaMemInfo.f34505g && this.f34506h == javaMemInfo.f34506h && this.f34507i == javaMemInfo.f34507i;
    }

    public int hashCode() {
        long j16 = this.f34502d;
        long j17 = this.f34503e;
        int i16 = ((((int) (j16 ^ (j16 >>> 32))) * 31) + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f34504f;
        int i17 = (i16 + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f34505g;
        return ((((i17 + ((int) ((j19 >>> 32) ^ j19))) * 31) + this.f34506h) * 31) + this.f34507i;
    }

    public String toString() {
        String str = String.format("%-21s %-21s %-21s %-21s %-21s %-21s", Arrays.copyOf(new Object[]{"Used=" + this.f34504f + " B", "Recycled=" + this.f34503e + " B", "HeapSize=" + this.f34502d + " B", "Max=" + this.f34505g + " B", "MemClass:" + this.f34506h + " M", "LargeMemClass=" + this.f34507i + " M"}, 6));
        o.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeLong(this.f34502d);
        parcel.writeLong(this.f34503e);
        parcel.writeLong(this.f34504f);
        parcel.writeLong(this.f34505g);
        parcel.writeInt(this.f34506h);
        parcel.writeInt(this.f34507i);
    }
}
