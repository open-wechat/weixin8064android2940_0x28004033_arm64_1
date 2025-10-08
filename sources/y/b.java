package y;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes11.dex */
public abstract class b extends Binder implements c {
    public static c c(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsCallback");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) ? new a(iBinder) : (c) iInterfaceQueryLocalInterface;
    }
}
