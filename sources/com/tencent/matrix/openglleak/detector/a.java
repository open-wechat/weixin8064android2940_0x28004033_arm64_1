package com.tencent.matrix.openglleak.detector;

import android.os.IBinder;
import android.os.Parcel;
import java.util.Map;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final IBinder f34331d;

    public a(IBinder iBinder) {
        this.f34331d = iBinder;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f34331d;
    }

    @Override // com.tencent.matrix.openglleak.detector.c
    public void kh() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
            if (!this.f34331d.transact(2, parcelObtain, parcelObtain2, 0)) {
                int i16 = b.f34332d;
            }
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.tencent.matrix.openglleak.detector.c
    public Map og() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.tencent.matrix.openglleak.detector.IOpenglIndexDetector");
            if (!this.f34331d.transact(1, parcelObtain, parcelObtain2, 0)) {
                int i16 = b.f34332d;
            }
            parcelObtain2.readException();
            return parcelObtain2.readHashMap(a.class.getClassLoader());
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
