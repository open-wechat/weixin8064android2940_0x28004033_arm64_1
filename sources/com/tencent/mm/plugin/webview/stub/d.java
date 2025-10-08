package com.tencent.mm.plugin.webview.stub;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes9.dex */
public abstract class d extends Binder implements e {

    /* renamed from: d */
    public static final /* synthetic */ int f173472d = 0;

    public d() {
        attachInterface(this, "com.tencent.mm.plugin.webview.stub.FavUrl_Result_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.webview.stub.FavUrl_Result_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.webview.stub.FavUrl_Result_AIDL");
            return true;
        }
        if (i16 == 1) {
            boolean z16 = ((m0) this).f173491e;
            parcel2.writeNoException();
            parcel2.writeInt(z16 ? 1 : 0);
        } else if (i16 == 2) {
            parcel2.writeNoException();
            parcel2.writeInt(0);
        } else if (i16 == 3) {
            int i18 = ((m0) this).f173492f;
            parcel2.writeNoException();
            parcel2.writeInt(i18);
        } else {
            if (i16 != 4) {
                return super.onTransact(i16, parcel, parcel2, i17);
            }
            parcel2.writeNoException();
            parcel2.writeInt(0);
        }
        return true;
    }
}
