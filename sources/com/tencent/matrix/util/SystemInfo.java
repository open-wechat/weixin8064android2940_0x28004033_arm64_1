package com.tencent.matrix.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import vi.i0;
import vi.j;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/matrix/util/SystemInfo;", "Landroid/os/Parcelable;", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class SystemInfo implements Parcelable {
    public static final Parcelable.Creator<SystemInfo> CREATOR = new i0();

    /* renamed from: d, reason: collision with root package name */
    public final long f34548d;

    /* renamed from: e, reason: collision with root package name */
    public final long f34549e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f34550f;

    /* renamed from: g, reason: collision with root package name */
    public final long f34551g;

    public SystemInfo(long j16, long j17, boolean z16, long j18) {
        this.f34548d = j16;
        this.f34549e = j17;
        this.f34550f = z16;
        this.f34551g = j18;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("totalMemByte", this.f34548d);
            jSONObject2.put("availMemByte", this.f34549e);
            jSONObject2.put("lowMem", this.f34550f);
            jSONObject2.put("threshold", this.f34551g);
            return jSONObject2;
        } catch (Throwable th6) {
            j.d("Matrix.MemoryInfoFactory", th6, "", new Object[0]);
            return jSONObject;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemInfo)) {
            return false;
        }
        SystemInfo systemInfo = (SystemInfo) obj;
        return this.f34548d == systemInfo.f34548d && this.f34549e == systemInfo.f34549e && this.f34550f == systemInfo.f34550f && this.f34551g == systemInfo.f34551g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        long j16 = this.f34548d;
        long j17 = this.f34549e;
        int i16 = ((((int) (j16 ^ (j16 >>> 32))) * 31) + ((int) (j17 ^ (j17 >>> 32)))) * 31;
        boolean z16 = this.f34550f;
        int i17 = z16;
        if (z16 != 0) {
            i17 = 1;
        }
        long j18 = this.f34551g;
        return ((i16 + i17) * 31) + ((int) ((j18 >>> 32) ^ j18));
    }

    public String toString() {
        String str = String.format("%-21s %-21s %-21s %-21s", Arrays.copyOf(new Object[]{"totalMem=" + this.f34548d + " B", "availMem=" + this.f34549e + " B", "lowMemory=" + this.f34550f, "threshold=" + this.f34551g + " B"}, 4));
        o.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeLong(this.f34548d);
        parcel.writeLong(this.f34549e);
        parcel.writeByte(this.f34550f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f34551g);
    }
}
