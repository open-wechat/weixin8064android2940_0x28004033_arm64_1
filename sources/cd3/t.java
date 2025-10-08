package cd3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.io.FileDescriptor;

/* loaded from: classes11.dex */
public final class t implements IBinder {

    /* renamed from: d, reason: collision with root package name */
    public final Class f23103d;

    /* renamed from: e, reason: collision with root package name */
    public s f23104e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f23105f = null;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f23106g;

    public t(u uVar, Class cls) {
        this.f23106g = uVar;
        this.f23103d = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object[] a(Class[] clsArr) {
        int length = clsArr.length;
        Object[] objArr = new Object[length];
        for (int i16 = 0; i16 < length; i16++) {
            Class cls = clsArr[i16];
            if (cls.isPrimitive()) {
                if (Boolean.TYPE.isAssignableFrom(cls)) {
                    objArr[i16] = Boolean.FALSE;
                } else {
                    objArr[i16] = 0;
                }
            } else if (Number.class.isAssignableFrom(cls)) {
                objArr[i16] = 0;
            } else if (Character.class.isAssignableFrom(cls)) {
                objArr[i16] = (char) 0;
            } else if (Boolean.class.isAssignableFrom(cls)) {
                objArr[i16] = Boolean.FALSE;
            } else {
                objArr[i16] = null;
            }
        }
        return objArr;
    }

    @Override // android.os.IBinder
    public void dump(FileDescriptor fileDescriptor, String[] strArr) {
    }

    @Override // android.os.IBinder
    public void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) {
    }

    @Override // android.os.IBinder
    public String getInterfaceDescriptor() {
        return null;
    }

    @Override // android.os.IBinder
    public boolean isBinderAlive() {
        return false;
    }

    @Override // android.os.IBinder
    public void linkToDeath(IBinder.DeathRecipient deathRecipient, int i16) {
    }

    @Override // android.os.IBinder
    public boolean pingBinder() {
        return false;
    }

    @Override // android.os.IBinder
    public IInterface queryLocalInterface(String str) {
        return null;
    }

    @Override // android.os.IBinder
    public boolean transact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        synchronized (this) {
            s sVar = this.f23104e;
            if (sVar != null) {
                sVar.put(i16, this.f23105f);
            }
        }
        return false;
    }

    @Override // android.os.IBinder
    public boolean unlinkToDeath(IBinder.DeathRecipient deathRecipient, int i16) {
        return false;
    }
}
