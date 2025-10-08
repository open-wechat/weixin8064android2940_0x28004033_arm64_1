package com.tencent.matrix.battery;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg.w1;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/matrix/battery/TaskProfiler$Timer", "Landroid/os/Parcelable;", "CREATOR", "rg/w1", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final /* data */ class TaskProfiler$Timer implements Parcelable {
    public static final w1 CREATOR = new w1(null);

    /* renamed from: d */
    public int f33961d;

    /* renamed from: e */
    public long f33962e;

    public TaskProfiler$Timer(int i16, long j16) {
        this.f33961d = i16;
        this.f33962e = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskProfiler$Timer)) {
            return false;
        }
        TaskProfiler$Timer taskProfiler$Timer = (TaskProfiler$Timer) obj;
        return this.f33961d == taskProfiler$Timer.f33961d && this.f33962e == taskProfiler$Timer.f33962e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f33961d) * 31) + Long.hashCode(this.f33962e);
    }

    public String toString() {
        return "Timer(count=" + this.f33961d + ", cpuTime=" + this.f33962e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f33961d);
        dest.writeLong(this.f33962e);
    }

    public /* synthetic */ TaskProfiler$Timer(int i16, long j16, int i17, i iVar) {
        this((i17 & 1) != 0 ? 0 : i16, (i17 & 2) != 0 ? 0L : j16);
    }
}
