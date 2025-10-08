package com.tencent.mm.matrix.battery;

import android.os.Parcel;
import android.os.Parcelable;
import fl0.x3;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import wi.e;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/matrix/battery/ProcessTracker$ProcessCallStats", "Landroid/os/Parcelable;", "CREATOR", "fl0/x3", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ProcessTracker$ProcessCallStats implements Parcelable {
    public static final x3 CREATOR = new x3(null);

    /* renamed from: d, reason: collision with root package name */
    public final int f64683d;

    /* renamed from: e, reason: collision with root package name */
    public final String f64684e;

    /* renamed from: f, reason: collision with root package name */
    public final String f64685f;

    /* renamed from: g, reason: collision with root package name */
    public final String f64686g;

    /* renamed from: h, reason: collision with root package name */
    public final String f64687h;

    /* renamed from: i, reason: collision with root package name */
    public final long f64688i;

    /* renamed from: m, reason: collision with root package name */
    public final String f64689m;

    public ProcessTracker$ProcessCallStats(int i16, String type, String from, String to5, String caller, long j16, String str) {
        o.g(type, "type");
        o.g(from, "from");
        o.g(to5, "to");
        o.g(caller, "caller");
        this.f64683d = i16;
        this.f64684e = type;
        this.f64685f = from;
        this.f64686g = to5;
        this.f64687h = caller;
        this.f64688i = j16;
        this.f64689m = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ProcessCallStats(id=" + this.f64683d + ", type='" + this.f64684e + "', '" + this.f64685f + "'>>'" + this.f64686g + "', time=" + e.c(this.f64688i, "HH:mm:ss") + ", desc=" + this.f64689m + "): " + n0.e0(wk5.n0.b0(this.f64687h, new String[]{";"}, false, 0, 6, null), "\n\t", null, null, 0, null, null, 62, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f64683d);
        dest.writeString(this.f64684e);
        dest.writeString(this.f64685f);
        dest.writeString(this.f64686g);
        dest.writeString(this.f64687h);
        dest.writeLong(this.f64688i);
        dest.writeString(this.f64689m);
    }
}
