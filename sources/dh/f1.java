package dh;

import android.os.Build;
import android.os.IBinder;
import android.os.WorkSource;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import yg.q3;

/* loaded from: classes11.dex */
public class f1 implements a2 {
    @Override // dh.a2
    public Object a(Object obj, Method method, Object[] objArr) {
        return null;
    }

    @Override // dh.a2
    public void b(Method method, Object[] objArr) {
        g1 g1Var;
        vi.j.e("Matrix.battery.PowerHooker", "onServiceMethodInvoke: method name %s", method.getName());
        i1 i1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1Var = null;
        g1 g1Var2 = null;
        i1Var = null;
        i1Var = null;
        i1Var = null;
        int i16 = 0;
        if (!method.getName().equals("acquireWakeLock")) {
            if (method.getName().equals("releaseWakeLock")) {
                if (objArr == null) {
                    vi.j.f("Matrix.battery.PowerHooker", "createReleaseWakeLockArgs args null", new Object[0]);
                } else {
                    int i17 = Build.VERSION.SDK_INT;
                    vi.j.c("Matrix.battery.PowerHooker", "createReleaseWakeLockArgs apiLevel:%d, codeName:%s, versionRelease:%s", Integer.valueOf(i17), Build.VERSION.CODENAME, Integer.valueOf(i17));
                    vi.j.c("Matrix.battery.PowerHooker", "createReleaseWakeLockArgsAccordingToArgsLength: length:%s", Integer.valueOf(objArr.length));
                    if (objArr.length != 2) {
                        vi.j.f("Matrix.battery.PowerHooker", "createReleaseWakeLockArgs2 args length invalid : %d", Integer.valueOf(objArr.length));
                    } else {
                        i1 i1Var2 = new i1(null);
                        Object obj = objArr[0];
                        if (obj instanceof IBinder) {
                            i1Var2.f211373a = (IBinder) obj;
                            Object obj2 = objArr[1];
                            if (obj2 instanceof Integer) {
                                i1Var2.f211374b = ((Integer) obj2).intValue();
                                i1Var = i1Var2;
                            } else {
                                vi.j.f("Matrix.battery.PowerHooker", "createReleaseWakeLockArgs2 args idx 1 not Integer, %s", obj2);
                            }
                        } else {
                            vi.j.f("Matrix.battery.PowerHooker", "createReleaseWakeLockArgs2 args idx 0 not IBinder, %s", obj);
                        }
                    }
                }
                if (i1Var == null) {
                    vi.j.f("Matrix.battery.PowerHooker", "dispatchReleaseWakeLock AcquireWakeLockArgs null", new Object[0]);
                    return;
                }
                synchronized (j1.class) {
                    while (true) {
                        List list = j1.f211386a;
                        if (i16 < ((ArrayList) list).size()) {
                            ((q3) ((h1) ((ArrayList) list).get(i16))).b(i1Var.f211373a, i1Var.f211374b);
                            i16++;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (objArr == null) {
            vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs args null", new Object[0]);
        } else {
            int i18 = Build.VERSION.SDK_INT;
            vi.j.c("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs apiLevel:%d, codeName:%s, versionRelease:%s", Integer.valueOf(i18), Build.VERSION.CODENAME, Integer.valueOf(i18));
            int length = objArr.length;
            vi.j.c("Matrix.battery.PowerHooker", "createAcquireWakeLockArgsAccordingToArgsLength: length:%s", Integer.valueOf(length));
            if (length != 4) {
                if (objArr.length == 6 || objArr.length == 5) {
                    g1Var = new g1(null);
                    Object obj3 = objArr[0];
                    if (obj3 instanceof IBinder) {
                        g1Var.f211357a = (IBinder) obj3;
                        Object obj4 = objArr[1];
                        if (obj4 instanceof Integer) {
                            g1Var.f211358b = ((Integer) obj4).intValue();
                            Object obj5 = objArr[2];
                            if (obj5 == null || (obj5 instanceof String)) {
                                g1Var.f211359c = (String) obj5;
                                Object obj6 = objArr[3];
                                if (obj6 == null || (obj6 instanceof String)) {
                                    g1Var.f211360d = (String) obj6;
                                    Object obj7 = objArr[4];
                                    if (obj7 == null || (obj7 instanceof WorkSource)) {
                                        g1Var.f211361e = (WorkSource) obj7;
                                        if (objArr.length != 5) {
                                            Object obj8 = objArr[5];
                                            if (obj8 == null || (obj8 instanceof String)) {
                                                g1Var.f211362f = (String) obj8;
                                                g1Var2 = g1Var;
                                            } else {
                                                vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 5 not String, %s", obj8);
                                            }
                                        } else {
                                            g1Var2 = g1Var;
                                        }
                                    } else {
                                        vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 4 not WorkSource, %s", obj7);
                                    }
                                } else {
                                    vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 3 not String, %s", obj6);
                                }
                            } else {
                                vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 2 not String, %s", obj5);
                            }
                        } else {
                            vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 1 not Integer, %s", obj4);
                        }
                    } else {
                        vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 0 not IBinder, %s", obj3);
                    }
                } else {
                    vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args length invalid : %d", Integer.valueOf(objArr.length));
                }
            } else if (objArr.length != 4) {
                vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs4 args length invalid : %d", Integer.valueOf(objArr.length));
            } else {
                g1Var = new g1(null);
                Object obj9 = objArr[2];
                if (obj9 == null || (obj9 instanceof String)) {
                    g1Var.f211359c = (String) obj9;
                    Object obj10 = objArr[3];
                    if (obj10 == null || (obj10 instanceof WorkSource)) {
                        g1Var.f211361e = (WorkSource) obj10;
                        Object obj11 = objArr[0];
                        if (obj11 instanceof Integer) {
                            g1Var.f211358b = ((Integer) obj11).intValue();
                            Object obj12 = objArr[1];
                            if (obj12 instanceof IBinder) {
                                g1Var.f211357a = (IBinder) obj12;
                                g1Var2 = g1Var;
                            } else {
                                vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 1 not IBinder, %s", obj12);
                            }
                        } else if (obj11 instanceof IBinder) {
                            g1Var.f211357a = (IBinder) obj11;
                            Object obj13 = objArr[1];
                            if (obj13 instanceof Integer) {
                                g1Var.f211358b = ((Integer) obj13).intValue();
                                g1Var2 = g1Var;
                            } else {
                                vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs4 args idx 1 not Integer, %s", obj13);
                            }
                        } else {
                            vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs4 args idx 0 not IBinder an Integer, %s", obj11);
                        }
                    } else {
                        vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 3 not WorkSource, %s", obj10);
                    }
                } else {
                    vi.j.f("Matrix.battery.PowerHooker", "createAcquireWakeLockArgs6 args idx 2 not String, %s", obj9);
                }
            }
        }
        if (g1Var2 == null) {
            vi.j.f("Matrix.battery.PowerHooker", "dispatchAcquireWakeLock AcquireWakeLockArgs null", new Object[0]);
            return;
        }
        synchronized (j1.class) {
            while (true) {
                List list2 = j1.f211386a;
                if (i16 < ((ArrayList) list2).size()) {
                    ((q3) ((h1) ((ArrayList) list2).get(i16))).a(g1Var2.f211357a, g1Var2.f211358b, g1Var2.f211359c, g1Var2.f211360d, g1Var2.f211361e, g1Var2.f211362f);
                    i16++;
                }
            }
        }
    }
}
