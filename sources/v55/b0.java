package v55;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes11.dex */
public class b0 extends Binder {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IBinder[] f378888d;

    public b0(IBinder[] iBinderArr) {
        this.f378888d = iBinderArr;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        if (i16 != 1) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        synchronized (this.f378888d) {
            this.f378888d[0] = parcel.readStrongBinder();
            this.f378888d.notifyAll();
        }
        return true;
    }
}
