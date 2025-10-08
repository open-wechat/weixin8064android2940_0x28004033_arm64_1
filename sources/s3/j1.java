package s3;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes11.dex */
public class j1 implements Handler.Callback, ServiceConnection {

    /* renamed from: d, reason: collision with root package name */
    public final Context f351617d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f351618e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f351619f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public Set f351620g = new HashSet();

    public j1(Context context) {
        this.f351617d = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f351618e = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(i1 i1Var) {
        boolean z16;
        ArrayDeque arrayDeque;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(i1Var.f351586a);
            i1Var.f351589d.size();
        }
        if (i1Var.f351589d.isEmpty()) {
            return;
        }
        boolean z17 = i1Var.f351587b;
        ComponentName componentName = i1Var.f351586a;
        if (z17) {
            z16 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f351617d;
            boolean zBindService = context.bindService(component, this, 33);
            i1Var.f351587b = zBindService;
            if (zBindService) {
                i1Var.f351590e = 0;
            } else {
                Objects.toString(componentName);
                context.unbindService(this);
            }
            z16 = i1Var.f351587b;
        }
        if (!z16 || i1Var.f351588c == null) {
            b(i1Var);
            return;
        }
        while (true) {
            arrayDeque = i1Var.f351589d;
            k1 k1Var = (k1) arrayDeque.peek();
            if (k1Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    k1Var.toString();
                }
                a0.c cVar = i1Var.f351588c;
                g1 g1Var = (g1) k1Var;
                Notification notification = g1Var.f351580d;
                a0.a aVar = (a0.a) cVar;
                String str = g1Var.f351577a;
                int i16 = g1Var.f351578b;
                String str2 = g1Var.f351579c;
                aVar.getClass();
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(a0.c.f26a0);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i16);
                    parcelObtain.writeString(str2);
                    if (notification != null) {
                        parcelObtain.writeInt(1);
                        notification.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    aVar.f24d.transact(1, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    arrayDeque.remove();
                } catch (Throwable th6) {
                    parcelObtain.recycle();
                    throw th6;
                }
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException unused2) {
                Objects.toString(componentName);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(i1Var);
    }

    public final void b(i1 i1Var) {
        Handler handler = this.f351618e;
        if (handler.hasMessages(3, i1Var.f351586a)) {
            return;
        }
        int i16 = i1Var.f351590e + 1;
        i1Var.f351590e = i16;
        ComponentName componentName = i1Var.f351586a;
        if (i16 <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << (i16 - 1)) * 1000);
        } else {
            ArrayDeque arrayDeque = i1Var.f351589d;
            arrayDeque.size();
            Objects.toString(componentName);
            arrayDeque.clear();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        Map map = this.f351619f;
        a0.c aVar = null;
        Context context = this.f351617d;
        if (i16 != 0) {
            if (i16 == 1) {
                h1 h1Var = (h1) message.obj;
                i1 i1Var = (i1) ((HashMap) map).get(h1Var.f351583a);
                if (i1Var != null) {
                    int i17 = a0.b.f25d;
                    IBinder iBinder = h1Var.f351584b;
                    if (iBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(a0.c.f26a0);
                        aVar = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a0.c)) ? new a0.a(iBinder) : (a0.c) iInterfaceQueryLocalInterface;
                    }
                    i1Var.f351588c = aVar;
                    i1Var.f351590e = 0;
                    a(i1Var);
                }
                return true;
            }
            if (i16 != 2) {
                if (i16 != 3) {
                    return false;
                }
                i1 i1Var2 = (i1) ((HashMap) map).get((ComponentName) message.obj);
                if (i1Var2 != null) {
                    a(i1Var2);
                }
                return true;
            }
            i1 i1Var3 = (i1) ((HashMap) map).get((ComponentName) message.obj);
            if (i1Var3 != null) {
                if (i1Var3.f351587b) {
                    context.unbindService(this);
                    i1Var3.f351587b = false;
                }
                i1Var3.f351588c = null;
            }
            return true;
        }
        k1 k1Var = (k1) message.obj;
        Set setB = l1.b(context);
        if (!setB.equals(this.f351620g)) {
            this.f351620g = setB;
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setB.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        componentName.toString();
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ComponentName componentName2 = (ComponentName) it.next();
                HashMap map2 = (HashMap) map;
                if (!map2.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName2);
                    }
                    map2.put(componentName2, new i1(componentName2));
                }
            }
            Iterator it5 = ((HashMap) map).entrySet().iterator();
            while (it5.hasNext()) {
                Map.Entry entry = (Map.Entry) it5.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(entry.getKey());
                    }
                    i1 i1Var4 = (i1) entry.getValue();
                    if (i1Var4.f351587b) {
                        context.unbindService(this);
                        i1Var4.f351587b = false;
                    }
                    i1Var4.f351588c = null;
                    it5.remove();
                }
            }
        }
        for (i1 i1Var5 : ((HashMap) map).values()) {
            i1Var5.f351589d.add(k1Var);
            a(i1Var5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f351618e.obtainMessage(1, new h1(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f351618e.obtainMessage(2, componentName).sendToTarget();
    }
}
