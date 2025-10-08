package com.tencent.matrix.openglleak.detector;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class b extends Binder implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f34332d = 0;

    public b() {
        attachInterface(this, "com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 == 1) {
            parcel.enforceInterface("com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
            Map mapOg = ((d) this).og();
            parcel2.writeNoException();
            parcel2.writeMap(mapOg);
            return true;
        }
        if (i16 != 2) {
            if (i16 != 1598968902) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeString("com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
            return true;
        }
        parcel.enforceInterface("com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
        ((d) this).kh();
        parcel2.writeNoException();
        return true;
    }
}
