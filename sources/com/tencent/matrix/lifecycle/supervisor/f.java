package com.tencent.matrix.lifecycle.supervisor;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public abstract class f extends Binder implements g {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f34250d = 0;

    public f() {
        attachInterface(this, "com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            ((r) this).y4(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }
        if (i16 == 2) {
            parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            ((r) this).o2(parcel.readString(), parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
        if (i16 == 3) {
            parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            ((r) this).Y7(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }
        if (i16 != 4) {
            if (i16 != 1598968902) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeString("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
            return true;
        }
        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISubordinateProxy");
        MemInfo memInfoN4 = ((r) this).N4();
        parcel2.writeNoException();
        parcel2.writeInt(1);
        memInfoN4.writeToParcel(parcel2, 1);
        return true;
    }
}
