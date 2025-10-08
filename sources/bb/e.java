package bb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: a */
    public final j f13959a;

    /* renamed from: b */
    public final g f13960b;

    /* renamed from: c */
    public final c f13961c;

    /* renamed from: d */
    public d f13962d;

    /* renamed from: e */
    public int f13963e = -1;

    /* renamed from: f */
    public final IBinder.DeathRecipient f13964f;

    public e(j jVar, Looper looper, int i16) throws RemoteException {
        a aVar = new a(this);
        this.f13964f = aVar;
        this.f13959a = jVar;
        c cVar = new c(this, looper);
        b bVar = new b(this);
        this.f13960b = bVar;
        h hVar = (h) jVar;
        hVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.huawei.securitymgr.IAuthenticationService");
            parcelObtain.writeStrongBinder(bVar.asBinder());
            parcelObtain.writeInt(i16);
            hVar.f13965d.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (!(parcelObtain2.readInt() != 0)) {
                throw new RuntimeException();
            }
            this.f13961c = cVar;
            jVar.asBinder().linkToDeath(aVar, 0);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static j a() {
        IBinder service = ServiceManager.getService("authentication_service");
        int i16 = i.f13966d;
        if (service == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface("com.huawei.securitymgr.IAuthenticationService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof j)) ? new h(service) : (j) iInterfaceQueryLocalInterface;
    }

    public void b() {
        j jVar = this.f13959a;
        c cVar = this.f13961c;
        if (cVar != null) {
            cVar.removeMessages(8);
        }
        try {
            ((h) jVar).e(this.f13960b);
            jVar.asBinder().unlinkToDeath(this.f13964f, 0);
        } catch (RemoteException unused) {
        }
    }
}
