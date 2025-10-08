package fh0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public static final WeakHashMap f229223d = new WeakHashMap();

    public static String a() {
        String string;
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(weakHashMap.size());
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.addAll(weakHashMap.keySet());
            } catch (ConcurrentModificationException unused) {
                m2.s("MicroMsg.ActivityRefDump", "ConcurrentModificationException occur.", null);
                sb6.append("concurrent modification exception");
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Activity activity = (Activity) it.next();
                if (activity != null) {
                    sb6.append("|");
                    sb6.append(activity.getClass().getSimpleName());
                    sb6.append("@");
                    sb6.append(activity.hashCode());
                    sb6.append(":");
                    sb6.append(f229223d.get(activity));
                }
            }
            string = sb6.toString();
        }
        return string;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            weakHashMap.put(activity, 0);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            weakHashMap.put(activity, 5);
        }
        m2.j("MicroMsg.ActivityRefDump", "Activity dump [%s]", a());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            weakHashMap.put(activity, 3);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            weakHashMap.put(activity, 2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            weakHashMap.put(activity, 1);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        WeakHashMap weakHashMap = f229223d;
        synchronized (weakHashMap) {
            weakHashMap.put(activity, 4);
        }
    }
}
