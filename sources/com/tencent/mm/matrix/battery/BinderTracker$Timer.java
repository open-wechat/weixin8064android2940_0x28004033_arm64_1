package com.tencent.mm.matrix.battery;

import android.os.Parcel;
import android.os.Parcelable;
import fl0.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/matrix/battery/BinderTracker$Timer", "Landroid/os/Parcelable;", "CREATOR", "fl0/e1", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final /* data */ class BinderTracker$Timer implements Parcelable {
    public static final e1 CREATOR = new e1(null);

    /* renamed from: d */
    public int f64681d;

    /* renamed from: e */
    public long f64682e;

    public BinderTracker$Timer(int i16, long j16) {
        this.f64681d = i16;
        this.f64682e = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BinderTracker$Timer)) {
            return false;
        }
        BinderTracker$Timer binderTracker$Timer = (BinderTracker$Timer) obj;
        return this.f64681d == binderTracker$Timer.f64681d && this.f64682e == binderTracker$Timer.f64682e;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f64681d) * 31) + Long.hashCode(this.f64682e);
    }

    public String toString() {
        return "Timer(count=" + this.f64681d + ", timeMs=" + this.f64682e + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f64681d);
        dest.writeLong(this.f64682e);
    }

    public /* synthetic */ BinderTracker$Timer(int i16, long j16, int i17, i iVar) {
        this((i17 & 1) != 0 ? 0 : i16, (i17 & 2) != 0 ? 0L : j16);
    }
}
