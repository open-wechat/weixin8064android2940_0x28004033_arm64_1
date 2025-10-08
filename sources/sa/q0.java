package sa;

import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import com.google.firebase.iid.zzi;

/* loaded from: classes11.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final Messenger f354189a;

    /* renamed from: b, reason: collision with root package name */
    public final zzi f354190b;

    public q0(IBinder iBinder) throws RemoteException {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f354189a = new Messenger(iBinder);
            this.f354190b = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f354190b = new zzi(iBinder);
            this.f354189a = null;
        } else {
            String strValueOf = String.valueOf(interfaceDescriptor);
            if (strValueOf.length() != 0) {
                "Invalid interface descriptor: ".concat(strValueOf);
            }
            throw new RemoteException();
        }
    }
}
