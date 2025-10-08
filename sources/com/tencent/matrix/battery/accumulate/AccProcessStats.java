package com.tencent.matrix.battery.accumulate;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import sg.h;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/matrix/battery/accumulate/AccProcessStats;", "Landroid/os/Parcelable;", "CREATOR", "sg/h", "plugin-report_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AccProcessStats implements Parcelable {
    public static final h CREATOR = new h(null);

    /* renamed from: d */
    public long f33963d;

    /* renamed from: e */
    public long f33964e;

    /* renamed from: f */
    public long f33965f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o.b(AccProcessStats.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        o.e(obj, "null cannot be cast to non-null type com.tencent.matrix.battery.accumulate.AccProcessStats");
        AccProcessStats accProcessStats = (AccProcessStats) obj;
        return this.f33963d == accProcessStats.f33963d && this.f33964e == accProcessStats.f33964e && this.f33965f == accProcessStats.f33965f;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f33963d) * 31) + Long.hashCode(this.f33964e)) * 31) + Long.hashCode(this.f33965f);
    }

    public String toString() {
        return "AccProcessStats(usrTimeMs=" + this.f33963d + ", sysTimeMs=" + this.f33964e + ", startsCount=" + this.f33965f + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeLong(this.f33963d);
        dest.writeLong(this.f33964e);
        dest.writeLong(this.f33965f);
    }
}
