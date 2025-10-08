package com.tencent.mm.protocal;

import android.os.Parcel;
import android.os.Parcelable;
import tq4.qf;
import wq4.yy2;

/* loaded from: classes6.dex */
public class GeneralControlWrapper implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final int f181712d;

    /* renamed from: e, reason: collision with root package name */
    public static final GeneralControlWrapper f181710e = new GeneralControlWrapper(10);

    /* renamed from: f, reason: collision with root package name */
    public static final GeneralControlWrapper f181711f = new GeneralControlWrapper(1);
    public static final Parcelable.Creator<GeneralControlWrapper> CREATOR = new qf();

    public GeneralControlWrapper(yy2 yy2Var) {
        if (yy2Var == null) {
            this.f181712d = 0;
        } else {
            this.f181712d = yy2Var.f415633d;
        }
        toString();
    }

    public boolean a() {
        return (this.f181712d & 64) > 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "[bitset=0x" + Integer.toHexString(this.f181712d) + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f181712d);
    }

    public GeneralControlWrapper(int i16) {
        this.f181712d = i16;
        toString();
    }

    public GeneralControlWrapper(Parcel parcel, qf qfVar) {
        this.f181712d = parcel.readInt();
    }
}
