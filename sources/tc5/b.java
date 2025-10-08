package tc5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import wk5.i0;

/* loaded from: classes8.dex */
public class b extends sc5.j {
    @Override // sc5.j
    public String b(Context context, IBinder iBinder) {
        k7.c aVar;
        IInterface aVar2 = null;
        if (c.b() && i0.n(Build.MANUFACTURER, "Coolpad", true)) {
            int i16 = k7.b.f286703d;
            if (iBinder == null) {
                aVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coolpad.deviceidsupport.IDeviceIdManager");
                aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof k7.c)) ? new k7.a(iBinder) : (k7.c) iInterfaceQueryLocalInterface;
            }
            if (aVar == null) {
                return null;
            }
            k7.a aVar3 = (k7.a) aVar;
            String strD = aVar3.d(context.getPackageName());
            String strD2 = aVar3.d("0");
            return !TextUtils.isEmpty(strD) ? strD : !TextUtils.isEmpty(strD2) ? strD2 : aVar3.d("oaid");
        }
        int i17 = a7.b.f1461d;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.android.creator.IdsSupplier");
            aVar2 = (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof a7.c)) ? new a7.a(iBinder) : (a7.c) iInterfaceQueryLocalInterface2;
        }
        a7.a aVar4 = (a7.a) aVar2;
        aVar4.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
            aVar4.f1460d.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // sc5.j
    public Intent e() {
        if (c.b() && i0.n(Build.MANUFACTURER, "Coolpad", true)) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
            return intent;
        }
        Intent intent2 = new Intent("android.service.action.msa");
        intent2.setPackage("com.android.creator");
        intent2.setComponent(new ComponentName("com.android.creator", "com.android.creator.CreatorService"));
        return intent2;
    }
}
