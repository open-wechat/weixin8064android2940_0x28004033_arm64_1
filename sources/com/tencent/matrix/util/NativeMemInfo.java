package com.tencent.matrix.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vi.u;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/matrix/util/NativeMemInfo;", "Landroid/os/Parcelable;", "CREATOR", "vi/u", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class NativeMemInfo implements Parcelable {
    public static final u CREATOR = new u(null);

    /* renamed from: d */
    public final long f34518d;

    /* renamed from: e */
    public final long f34519e;

    /* renamed from: f */
    public final long f34520f;

    public NativeMemInfo(long j16, long j17, long j18) {
        this.f34518d = j16;
        this.f34519e = j17;
        this.f34520f = j18;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NativeMemInfo)) {
            return false;
        }
        NativeMemInfo nativeMemInfo = (NativeMemInfo) obj;
        return this.f34518d == nativeMemInfo.f34518d && this.f34519e == nativeMemInfo.f34519e && this.f34520f == nativeMemInfo.f34520f;
    }

    public int hashCode() {
        long j16 = this.f34518d;
        long j17 = this.f34519e;
        int i16 = ((((int) (j16 ^ (j16 >>> 32))) * 31) + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        long j18 = this.f34520f;
        return i16 + ((int) ((j18 >>> 32) ^ j18));
    }

    public String toString() {
        String str = String.format("%-21s %-21s %-21s", Arrays.copyOf(new Object[]{"Used=" + this.f34520f + " B", "Recycled=" + this.f34519e + " B", "HeapSize=" + this.f34518d + " B"}, 3));
        o.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeLong(this.f34518d);
        parcel.writeLong(this.f34519e);
        parcel.writeLong(this.f34520f);
    }
}
