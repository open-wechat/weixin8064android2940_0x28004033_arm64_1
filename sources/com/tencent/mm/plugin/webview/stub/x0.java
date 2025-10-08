package com.tencent.mm.plugin.webview.stub;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class x0 extends Binder implements z0 {

    /* renamed from: d */
    public static final /* synthetic */ int f173527d = 0;

    public x0() {
        attachInterface(this, "com.tencent.mm.plugin.webview.stub.WebViewStub_Callback_AIDL");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        h fVar;
        if (i16 >= 1 && i16 <= 16777215) {
            parcel.enforceInterface("com.tencent.mm.plugin.webview.stub.WebViewStub_Callback_AIDL");
        }
        if (i16 == 1598968902) {
            parcel2.writeString("com.tencent.mm.plugin.webview.stub.WebViewStub_Callback_AIDL");
            return true;
        }
        switch (i16) {
            case 1:
                boolean zU2 = U2(parcel.readInt());
                parcel2.writeNoException();
                parcel2.writeInt(zU2 ? 1 : 0);
                return true;
            case 2:
                int i18 = parcel.readInt();
                Bundle bundle = (Bundle) y0.a(parcel, Bundle.CREATOR);
                boolean zCallback = callback(i18, bundle);
                parcel2.writeNoException();
                parcel2.writeInt(zCallback ? 1 : 0);
                y0.b(parcel2, bundle, 1);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    fVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.tencent.mm.plugin.webview.stub.OnSceneEnd_AIDL");
                    fVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof h)) ? new f(strongBinder) : (h) iInterfaceQueryLocalInterface;
                }
                boolean zZe = Ze(fVar);
                parcel2.writeNoException();
                parcel2.writeInt(zZe ? 1 : 0);
                return true;
            case 4:
                boolean zRh = rh(parcel.readString(), parcel.readString(), (Bundle) y0.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                parcel2.writeNoException();
                parcel2.writeInt(zRh ? 1 : 0);
                return true;
            case 5:
                String strY5 = Y5();
                parcel2.writeNoException();
                parcel2.writeString(strY5);
                return true;
            case 6:
                String currentUrl = getCurrentUrl();
                parcel2.writeNoException();
                parcel2.writeString(currentUrl);
                return true;
            case 7:
                String strEh = eh();
                parcel2.writeNoException();
                parcel2.writeString(strEh);
                return true;
            case 8:
                String strV9 = v9();
                parcel2.writeNoException();
                parcel2.writeString(strV9);
                return true;
            case 9:
                int iM1 = M1();
                parcel2.writeNoException();
                parcel2.writeInt(iM1);
                return true;
            case 10:
                d9(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 11:
                H7(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 12:
                Wc(parcel.readInt(), (Bundle) y0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                Ta();
                parcel2.writeNoException();
                return true;
            case 14:
                b((Bundle) y0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                L1(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 16:
                Y2(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 17:
                J1();
                parcel2.writeNoException();
                return true;
            case 18:
                R2(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundleF1 = f1(parcel.readInt(), (Bundle) y0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                y0.b(parcel2, bundleF1, 1);
                return true;
            case 20:
                dd((Bundle) y0.a(parcel, Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            case 21:
                z4(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 22:
                ob(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 23:
                Bundle bundleB6 = b6(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                y0.b(parcel2, bundleB6, 1);
                return true;
            default:
                return super.onTransact(i16, parcel, parcel2, i17);
        }
    }
}
