package dh;

import android.app.Notification;
import android.app.NotificationChannel;
import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import yg.f3;
import yg.j3;

/* loaded from: classes11.dex */
public class a1 implements a2 {
    @Override // dh.a2
    public Object a(Object obj, Method method, Object[] objArr) {
        return null;
    }

    @Override // dh.a2
    public void b(Method method, Object[] objArr) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object obj = null;
        if ("createNotificationChannels".equals(method.getName())) {
            if (objArr != null) {
                for (Object obj2 : objArr) {
                    if (obj2 != null && obj2.getClass().getName().equals("android.content.pm.ParceledListSlice")) {
                        try {
                            Method declaredMethod = obj2.getClass().getDeclaredMethod("getList", new Class[0]);
                            if (declaredMethod != null) {
                                Object objInvoke = declaredMethod.invoke(obj2, new Object[0]);
                                if (objInvoke instanceof Iterable) {
                                    Iterator it = ((Iterable) objInvoke).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (next != null && next.getClass().getName().equals("android.app.NotificationChannel")) {
                                            obj = next;
                                            break;
                                        }
                                    }
                                }
                            }
                        } catch (Exception e16) {
                            vi.j.f("Matrix.battery.NotificationHooker", "try parse args fail: " + e16.getMessage(), new Object[0]);
                        }
                    }
                }
            }
            Iterator it5 = ((ArrayList) c1.f211322a).iterator();
            while (it5.hasNext()) {
                ((f3) ((b1) it5.next())).getClass();
                if (Build.VERSION.SDK_INT >= 26 && (obj instanceof NotificationChannel)) {
                    StringBuilder sb6 = new StringBuilder("#onCreateNotificationChannel, id = ");
                    NotificationChannel notificationChannel = (NotificationChannel) obj;
                    sb6.append(notificationChannel.getId());
                    sb6.append(", name = ");
                    sb6.append((Object) notificationChannel.getName());
                    vi.j.c("Matrix.battery.NotificationMonitorFeature", sb6.toString(), new Object[0]);
                }
            }
            return;
        }
        if ("enqueueNotificationWithTag".equals(method.getName())) {
            int iIntValue = -1;
            Notification notification = null;
            for (Object obj3 : objArr) {
                if (obj3 instanceof Integer) {
                    if (iIntValue == -1) {
                        iIntValue = ((Integer) obj3).intValue();
                    }
                } else if (obj3 instanceof Notification) {
                    notification = (Notification) obj3;
                }
            }
            Iterator it6 = ((ArrayList) c1.f211322a).iterator();
            while (it6.hasNext()) {
                f3 f3Var = (f3) ((b1) it6.next());
                f3Var.getClass();
                if (notification != null) {
                    String string = notification.extras.getString("android.title", null);
                    String string2 = notification.extras.getString("android.text", null);
                    vi.j.c("Matrix.battery.NotificationMonitorFeature", "#onCreateNotification, id = " + iIntValue + ", title = " + string + ", text = " + string2, new Object[0]);
                    boolean zIsEmpty = TextUtils.isEmpty(string2);
                    j3 j3Var = f3Var.f436379a;
                    if (zIsEmpty) {
                        vi.j.f("Matrix.battery.NotificationMonitorFeature", "notify with empty text!", new Object[0]);
                        j3Var.k(string, "");
                    } else if (string2.equals(j3Var.f436417c)) {
                        vi.j.f("Matrix.battery.NotificationMonitorFeature", "notify with appRunningText: ".concat(string2), new Object[0]);
                        j3Var.k(string, string2);
                    }
                }
            }
        }
    }
}
