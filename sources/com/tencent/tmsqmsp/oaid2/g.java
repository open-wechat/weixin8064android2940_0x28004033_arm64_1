package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes15.dex */
public interface g extends IInterface {

    /* loaded from: classes8.dex */
    public static abstract class a extends Binder implements g {
        public static g a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof g)) ? new l1(iBinder) : (g) iInterfaceQueryLocalInterface;
        }
    }

    String a(String str);

    String b(String str);
}
