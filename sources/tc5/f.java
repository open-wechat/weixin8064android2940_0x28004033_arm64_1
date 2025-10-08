package tc5;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes8.dex */
public class f implements ServiceConnection {

    /* renamed from: e */
    public final Context f363613e;

    /* renamed from: d */
    public String f363612d = null;

    /* renamed from: f */
    public final e f363614f = new e(this);

    /* renamed from: g */
    public final CountDownLatch f363615g = new CountDownLatch(2);

    public f(Context context) {
        this.f363613e = context.getApplicationContext();
    }

    public final void a() {
        try {
            this.f363613e.unbindService(this);
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            try {
                parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
                parcelObtain.writeStrongBinder(this.f363614f);
                iBinder.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } catch (Exception unused) {
                this.f363615g.countDown();
                a();
            }
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        this.f363615g.countDown();
    }
}
