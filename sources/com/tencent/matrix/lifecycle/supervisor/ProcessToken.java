package com.tencent.matrix.lifecycle.supervisor;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/matrix/lifecycle/supervisor/ProcessToken;", "Landroid/os/Parcelable;", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class ProcessToken implements Parcelable {
    public static final Parcelable.Creator<ProcessToken> CREATOR = new e0();

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f34204d;

    /* renamed from: e, reason: collision with root package name */
    public final int f34205e;

    /* renamed from: f, reason: collision with root package name */
    public final String f34206f;

    /* renamed from: g, reason: collision with root package name */
    public final String f34207g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f34208h;

    public ProcessToken(int i16, String processName, String statefulName, boolean z16) {
        kotlin.jvm.internal.o.g(processName, "processName");
        kotlin.jvm.internal.o.g(statefulName, "statefulName");
        this.f34204d = new Binder();
        this.f34205e = i16;
        this.f34206f = processName;
        this.f34207g = statefulName;
        this.f34208h = z16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ProcessToken)) {
            return false;
        }
        ProcessToken processToken = (ProcessToken) obj;
        return kotlin.jvm.internal.o.b(this.f34206f, processToken.f34206f) && this.f34205e == processToken.f34205e;
    }

    public int hashCode() {
        return (this.f34205e * 31) + this.f34206f.hashCode();
    }

    public String toString() {
        return "ProcessToken(pid=" + this.f34205e + ", name='" + this.f34206f + "', statefulName = " + this.f34207g + ", state = " + this.f34208h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeStrongBinder(this.f34204d);
        dest.writeInt(this.f34205e);
        dest.writeString(this.f34206f);
        dest.writeString(this.f34207g);
        dest.writeInt(this.f34208h ? 1 : 0);
    }

    public ProcessToken(Parcel src) {
        kotlin.jvm.internal.o.g(src, "src");
        IBinder strongBinder = src.readStrongBinder();
        kotlin.jvm.internal.o.f(strongBinder, "src.readStrongBinder()");
        this.f34204d = strongBinder;
        this.f34205e = src.readInt();
        String string = src.readString();
        this.f34206f = string == null ? "" : string;
        String string2 = src.readString();
        this.f34207g = string2 != null ? string2 : "";
        this.f34208h = src.readInt() != 0;
    }
}
