package com.tencent.mm.plugin.appbrand.canvas.action.arg;

import android.graphics.Canvas;
import android.os.Parcel;
import w11.i;

/* loaded from: classes8.dex */
public abstract class BaseDrawActionArg implements DrawActionArg {

    /* renamed from: d */
    public String f72619d;

    public BaseDrawActionArg(Parcel parcel, Object obj) {
        this.f72619d = parcel.readString();
    }

    public boolean a(i iVar, Canvas canvas) {
        return false;
    }

    public void b(Parcel parcel) {
        this.f72619d = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BaseDrawActionArg) {
            String str = this.f72619d;
            String str2 = ((BaseDrawActionArg) obj).f72619d;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return String.format("method %s", this.f72619d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72619d);
    }

    public BaseDrawActionArg(Parcel parcel) {
        b(parcel);
    }
}
