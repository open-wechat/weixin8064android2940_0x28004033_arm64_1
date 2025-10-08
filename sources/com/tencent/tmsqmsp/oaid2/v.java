package com.tencent.tmsqmsp.oaid2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes15.dex */
public interface v extends IInterface {

    /* loaded from: classes8.dex */
    public static abstract class a extends Binder implements v {
        public static v a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.zui.deviceidservice.IDeviceidInterface");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof v)) ? new w1(iBinder) : (v) iInterfaceQueryLocalInterface;
        }
    }

    String b();

    String c(String str);

    boolean c();
}
