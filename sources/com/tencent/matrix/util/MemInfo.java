package com.tencent.matrix.util;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import vi.e;
import vi.n;
import vi.o;
import vi.p;
import wk5.b0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/matrix/util/MemInfo;", "Landroid/os/Parcelable;", "vi/o", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class MemInfo implements Parcelable {

    /* renamed from: d */
    public long f34509d;

    /* renamed from: e */
    public final ProcessInfo f34510e;

    /* renamed from: f */
    public final StatusInfo f34511f;

    /* renamed from: g */
    public final JavaMemInfo f34512g;

    /* renamed from: h */
    public final NativeMemInfo f34513h;

    /* renamed from: i */
    public final SystemInfo f34514i;

    /* renamed from: m */
    public PssInfo f34515m;

    /* renamed from: n */
    public final PssInfo f34516n;

    /* renamed from: o */
    public final e f34517o;

    /* renamed from: p */
    public static final o f34508p = new o(null);
    public static final Parcelable.Creator<MemInfo> CREATOR = new n();

    public MemInfo(ProcessInfo processInfo, StatusInfo statusInfo, JavaMemInfo javaMemInfo, NativeMemInfo nativeMemInfo, SystemInfo systemInfo, PssInfo pssInfo, PssInfo pssInfo2, e eVar) {
        this.f34510e = processInfo;
        this.f34511f = statusInfo;
        this.f34512g = javaMemInfo;
        this.f34513h = nativeMemInfo;
        this.f34514i = systemInfo;
        this.f34515m = pssInfo;
        this.f34516n = pssInfo2;
        this.f34517o = eVar;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemInfo)) {
            return false;
        }
        MemInfo memInfo = (MemInfo) obj;
        return kotlin.jvm.internal.o.b(this.f34510e, memInfo.f34510e) && kotlin.jvm.internal.o.b(this.f34511f, memInfo.f34511f) && kotlin.jvm.internal.o.b(this.f34512g, memInfo.f34512g) && kotlin.jvm.internal.o.b(this.f34513h, memInfo.f34513h) && kotlin.jvm.internal.o.b(this.f34514i, memInfo.f34514i) && kotlin.jvm.internal.o.b(this.f34515m, memInfo.f34515m) && kotlin.jvm.internal.o.b(this.f34516n, memInfo.f34516n) && kotlin.jvm.internal.o.b(this.f34517o, memInfo.f34517o);
    }

    public int hashCode() {
        ProcessInfo processInfo = this.f34510e;
        int iHashCode = (processInfo != null ? processInfo.hashCode() : 0) * 31;
        StatusInfo statusInfo = this.f34511f;
        int iHashCode2 = (iHashCode + (statusInfo != null ? statusInfo.hashCode() : 0)) * 31;
        JavaMemInfo javaMemInfo = this.f34512g;
        int iHashCode3 = (iHashCode2 + (javaMemInfo != null ? javaMemInfo.hashCode() : 0)) * 31;
        NativeMemInfo nativeMemInfo = this.f34513h;
        int iHashCode4 = (iHashCode3 + (nativeMemInfo != null ? nativeMemInfo.hashCode() : 0)) * 31;
        SystemInfo systemInfo = this.f34514i;
        int iHashCode5 = (iHashCode4 + (systemInfo != null ? systemInfo.hashCode() : 0)) * 31;
        PssInfo pssInfo = this.f34515m;
        int iHashCode6 = (iHashCode5 + (pssInfo != null ? pssInfo.hashCode() : 0)) * 31;
        PssInfo pssInfo2 = this.f34516n;
        int iHashCode7 = (iHashCode6 + (pssInfo2 != null ? pssInfo2.hashCode() : 0)) * 31;
        e eVar = this.f34517o;
        return iHashCode7 + (eVar != null ? eVar.hashCode() : 0);
    }

    public String toString() {
        String str = "\n";
        StringBuilder sb6 = new StringBuilder("\n");
        sb6.append(b0.b("\n                |>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> MemInfo <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n                |> Process   : " + this.f34510e + "\n                |> Status    : " + this.f34511f + "\n                |> SystemInfo: " + this.f34514i + "\n                |> Java      : " + this.f34512g + "\n                |> Native    : " + this.f34513h + "\n                |> Dbg-Pss   : " + this.f34516n + "\n                |> AMS-Pss   : " + this.f34515m + "\n                |> FgService : " + this.f34517o + "\n                |>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>><<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n            "));
        if (this.f34509d > 0) {
            str = "\n| cost : " + this.f34509d;
        }
        sb6.append(str);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeParcelable(this.f34510e, i16);
        parcel.writeParcelable(this.f34511f, i16);
        parcel.writeParcelable(this.f34512g, i16);
        parcel.writeParcelable(this.f34513h, i16);
        parcel.writeParcelable(this.f34514i, i16);
        parcel.writeParcelable(this.f34515m, i16);
        parcel.writeParcelable(this.f34516n, i16);
        parcel.writeLong(this.f34509d);
    }

    public MemInfo(ProcessInfo processInfo, StatusInfo statusInfo, JavaMemInfo javaMemInfo, NativeMemInfo nativeMemInfo, SystemInfo systemInfo, PssInfo pssInfo, PssInfo pssInfo2, e eVar, int i16, i iVar) {
        JavaMemInfo javaMemInfo2;
        SystemInfo systemInfo2;
        ProcessInfo processInfo2 = (i16 & 1) != 0 ? new ProcessInfo(0, null, null, false, false, 31, null) : processInfo;
        StatusInfo statusInfoA = (i16 & 2) != 0 ? StatusInfo.f34539o.a(Process.myPid()) : statusInfo;
        if ((i16 & 4) != 0) {
            long j16 = Runtime.getRuntime().totalMemory();
            long jFreeMemory = Runtime.getRuntime().freeMemory();
            javaMemInfo2 = new JavaMemInfo(j16, jFreeMemory, j16 - jFreeMemory, Runtime.getRuntime().maxMemory(), p.f381938b, p.f381939c);
        } else {
            javaMemInfo2 = javaMemInfo;
        }
        NativeMemInfo nativeMemInfo2 = (i16 & 8) != 0 ? new NativeMemInfo(Debug.getNativeHeapSize(), Debug.getNativeHeapFreeSize(), Debug.getNativeHeapAllocatedSize()) : nativeMemInfo;
        if ((i16 & 16) != 0) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            p.f381937a.getMemoryInfo(memoryInfo);
            systemInfo2 = new SystemInfo(memoryInfo.totalMem, memoryInfo.availMem, memoryInfo.lowMemory, memoryInfo.threshold);
        } else {
            systemInfo2 = systemInfo;
        }
        this(processInfo2, statusInfoA, javaMemInfo2, nativeMemInfo2, systemInfo2, (i16 & 32) != 0 ? null : pssInfo, (i16 & 64) != 0 ? null : pssInfo2, (i16 & 128) != 0 ? new e(null, 1, null) : eVar);
    }
}
