package com.tencent.matrix.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.matrix.lifecycle.owners.f0;
import com.tencent.matrix.lifecycle.supervisor.d0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import pg.d;
import vi.m;
import vi.v;
import wk5.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/matrix/util/ProcessInfo;", "Landroid/os/Parcelable;", "CREATOR", "vi/v", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes10.dex */
public final /* data */ class ProcessInfo implements Parcelable {
    public static final v CREATOR = new v(null);

    /* renamed from: d, reason: collision with root package name */
    public final int f34521d;

    /* renamed from: e, reason: collision with root package name */
    public final String f34522e;

    /* renamed from: f, reason: collision with root package name */
    public final String f34523f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f34524g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f34525h;

    public ProcessInfo(int i16, String name, String activity, boolean z16, boolean z17) {
        o.g(name, "name");
        o.g(activity, "activity");
        this.f34521d = i16;
        this.f34522e = name;
        this.f34523f = activity;
        this.f34524g = z16;
        this.f34525h = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessInfo)) {
            return false;
        }
        ProcessInfo processInfo = (ProcessInfo) obj;
        return this.f34521d == processInfo.f34521d && o.b(this.f34522e, processInfo.f34522e) && o.b(this.f34523f, processInfo.f34523f) && this.f34524g == processInfo.f34524g && this.f34525h == processInfo.f34525h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i16 = this.f34521d * 31;
        String str = this.f34522e;
        int iHashCode = (i16 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f34523f;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z16 = this.f34524g;
        int i17 = z16;
        if (z16 != 0) {
            i17 = 1;
        }
        int i18 = (iHashCode2 + i17) * 31;
        boolean z17 = this.f34525h;
        return i18 + (z17 ? 1 : z17 ? 1 : 0);
    }

    public String toString() {
        String str = String.format("%-21s\t%-21s %-21s %-21s %-21s", Arrays.copyOf(new Object[]{this.f34522e, "Activity=" + this.f34523f, "AppForeground=" + this.f34525h, "ProcessForeground=" + this.f34524g, "Pid=" + this.f34521d}, 5));
        o.f(str, "java.lang.String.format(format, *args)");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f34521d);
        parcel.writeString(this.f34522e);
        parcel.writeString(this.f34523f);
        parcel.writeByte(this.f34524g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f34525h ? (byte) 1 : (byte) 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ProcessInfo(int i16, String str, String str2, boolean z16, boolean z17, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? Process.myPid() : i16;
        if ((i17 & 2) != 0) {
            d dVarD = d.d();
            o.f(dVarD, "Matrix.with()");
            str = m.b(dVarD.f326958b);
            o.f(str, "MatrixUtil.getProcessNam\u2026atrix.with().application)");
        }
        String str3 = str;
        if ((i17 & 4) != 0) {
            String str4 = f0.f34148q;
            str2 = n0.k0(str4, '.', str4);
        }
        String str5 = str2;
        boolean zActive = (i17 & 8) != 0 ? ProcessUIStartedStateOwner.INSTANCE.active() : z16;
        if ((i17 & 16) != 0) {
            d0.f34247k.getClass();
            z17 = d0.f34243g.active();
        }
        this(i16, str3, str5, zActive, z17);
    }
}
