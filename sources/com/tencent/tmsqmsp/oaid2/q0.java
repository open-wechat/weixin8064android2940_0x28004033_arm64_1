package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes15.dex */
public interface q0 extends IInterface {

    /* loaded from: classes8.dex */
    public static abstract class a extends Binder implements q0 {
        public static q0 a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof q0)) ? new s1(iBinder) : (q0) iInterfaceQueryLocalInterface;
        }
    }

    String a();

    String a(String str);
}
