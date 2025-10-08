package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes8.dex */
public interface u extends IInterface {

    public static abstract class a extends Binder implements u {
        public static u a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof u)) ? new v1(iBinder) : (u) iInterfaceQueryLocalInterface;
        }
    }

    boolean h();

    String m();
}
