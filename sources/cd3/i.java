package cd3;

import android.graphics.Region;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.LruCache;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class i extends n {

    /* renamed from: f */
    public final t f23076f;

    /* renamed from: g */
    public final WeakReference f23077g;

    /* renamed from: h */
    public final /* synthetic */ u f23078h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u uVar, Object obj, IBinder iBinder) {
        super(uVar, iBinder);
        this.f23078h = uVar;
        this.f23076f = null;
        this.f23077g = null;
        try {
            this.f23077g = new WeakReference(obj);
            String str = u.f23114n + "$Stub";
            LruCache lruCache = k0.f23086a;
            try {
                this.f23076f = new t(uVar, Class.forName(str));
            } catch (Throwable th6) {
                throw new j0(th6);
            }
        } catch (Throwable th7) {
            u.d(uVar, th7);
        }
    }

    @Override // cd3.n, android.os.Binder
    public boolean onTransact(int i16, Parcel parcel, Parcel parcel2, int i17) {
        s sVar;
        if (i16 < 1 || i16 > 16777215) {
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        if (this.f23076f == null) {
            m2.e("MicroMsg.AED", "init failed, give up intercepting.", null);
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        if (this.f23077g.get() == null) {
            m2.e("MicroMsg.AED", "lost viewRootImpl instance, give up intercepting.", null);
            return super.onTransact(i16, parcel, parcel2, i17);
        }
        t tVar = this.f23076f;
        synchronized (tVar) {
            sVar = tVar.f23104e;
            if (sVar == null) {
                tVar.f23104e = new s(tVar, null);
                try {
                    IInterface iInterface = (IInterface) k0.b(tVar.f23103d, "asInterface", new Class[]{IBinder.class}, tVar);
                    for (Class<?> cls : tVar.f23103d.getInterfaces()) {
                        if (IInterface.class.isAssignableFrom(cls)) {
                            for (Method method : cls.getDeclaredMethods()) {
                                if (!"asBinder".equals(method.getName())) {
                                    tVar.f23105f = method.getName();
                                    if (!method.isAccessible()) {
                                        method.setAccessible(true);
                                    }
                                    method.invoke(iInterface, tVar.a(method.getParameterTypes()));
                                }
                            }
                        }
                    }
                    sVar = tVar.f23104e;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.AED", th6, "unexpected exception.", new Object[0]);
                    u.d(tVar.f23106g, th6);
                    tVar.f23104e.clear();
                    throw null;
                }
            }
        }
        String str = (String) sVar.get(i16);
        try {
            parcel.enforceInterface(u.f23114n);
            if (u.f23119s.equals(str)) {
                parcel.readLong();
                if (parcel.readInt() != 0) {
                    Region.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder, Integer.valueOf(parcel.readInt()));
            } else if (u.f23120t.equals(str)) {
                parcel.readLong();
                parcel.readInt();
                parcel.readInt();
                IBinder strongBinder2 = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder2, Integer.valueOf(parcel.readInt()));
            } else if (u.f23121u.equals(str)) {
                parcel.readLong();
                parcel.readString();
                if (parcel.readInt() != 0) {
                    Region.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                IBinder strongBinder3 = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder3, Integer.valueOf(parcel.readInt()));
            } else if (u.f23122v.equals(str)) {
                parcel.readLong();
                parcel.readString();
                if (parcel.readInt() != 0) {
                    Region.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                IBinder strongBinder4 = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder4, Integer.valueOf(parcel.readInt()));
            } else if (u.f23123w.equals(str)) {
                parcel.readLong();
                parcel.readInt();
                if (parcel.readInt() != 0) {
                    Region.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                IBinder strongBinder5 = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder5, Integer.valueOf(parcel.readInt()));
            } else if (u.f23124x.equals(str)) {
                parcel.readLong();
                parcel.readInt();
                if (parcel.readInt() != 0) {
                    Region.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                IBinder strongBinder6 = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder6, Integer.valueOf(parcel.readInt()));
            } else if (u.f23125y.equals(str)) {
                parcel.readLong();
                parcel.readInt();
                if (parcel.readInt() != 0) {
                    Bundle.CREATOR.createFromParcel(parcel);
                }
                parcel.readInt();
                IBinder strongBinder7 = parcel.readStrongBinder();
                parcel.readInt();
                ((ConcurrentHashMap) this.f23078h.f23129c).put(strongBinder7, Integer.valueOf(parcel.readInt()));
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.AED", th7, "unexpected exception.", new Object[0]);
            u.d(this.f23078h, th7);
        }
        return super.onTransact(i16, parcel, parcel2, i17);
    }
}
