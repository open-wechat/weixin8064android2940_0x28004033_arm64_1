package android.support.v4.os;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import b0.a;
import b0.b;
import b0.c;
import b0.d;
import b0.e;
import b0.f;

/* loaded from: classes11.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new d();

    /* renamed from: d */
    public final boolean f4862d;

    /* renamed from: e */
    public final Handler f4863e;

    /* renamed from: f */
    public c f4864f;

    public ResultReceiver(Handler handler) {
        this.f4862d = true;
        this.f4863e = handler;
    }

    public void a(int i16, Bundle bundle) {
    }

    public void b(int i16, Bundle bundle) {
        if (this.f4862d) {
            Handler handler = this.f4863e;
            if (handler != null) {
                handler.post(new f(this, i16, bundle));
                return;
            } else {
                a(i16, bundle);
                return;
            }
        }
        c cVar = this.f4864f;
        if (cVar != null) {
            try {
                cVar.q5(i16, bundle);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        synchronized (this) {
            if (this.f4864f == null) {
                this.f4864f = new e(this);
            }
            parcel.writeStrongBinder(this.f4864f.asBinder());
        }
    }

    public ResultReceiver(Parcel parcel) {
        this.f4862d = false;
        c aVar = null;
        this.f4863e = null;
        IBinder strongBinder = parcel.readStrongBinder();
        int i16 = b.f10508d;
        if (strongBinder != null) {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(c.f10509e0);
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof c)) {
                aVar = (c) iInterfaceQueryLocalInterface;
            } else {
                aVar = new a(strongBinder);
            }
        }
        this.f4864f = aVar;
    }
}
