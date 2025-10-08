package dh;

import android.app.PendingIntent;
import android.os.Build;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class a implements a2 {
    @Override // dh.a2
    public Object a(Object obj, Method method, Object[] objArr) {
        return null;
    }

    @Override // dh.a2
    public void b(Method method, Object[] objArr) {
        d dVar;
        b bVar;
        vi.j.e("Matrix.battery.AlarmHooker", "onServiceMethodInvoke: method name %s", method.getName());
        int i16 = 0;
        d dVar2 = null;
        bVar = null;
        bVar = null;
        bVar = null;
        bVar = null;
        b bVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        dVar2 = null;
        if (!method.getName().equals("set") && !method.getName().equals("setRepeating") && !method.getName().equals("setInexactRepeating")) {
            if (method.getName().equals("remove")) {
                if (objArr == null) {
                    vi.j.f("Matrix.battery.AlarmHooker", "createCancelArgs args null", new Object[0]);
                } else {
                    int i17 = Build.VERSION.SDK_INT;
                    vi.j.c("Matrix.battery.AlarmHooker", "createCancelArgs apiLevel:%d, codeName:%s, versionRelease:%s", Integer.valueOf(i17), Build.VERSION.CODENAME, Integer.valueOf(i17));
                    int length = objArr.length;
                    vi.j.c("Matrix.battery.AlarmHooker", "createCancelArgsAccordingToArgsLength: length:%s", Integer.valueOf(length));
                    if (length != 1) {
                        if (objArr.length != 2) {
                            vi.j.f("Matrix.battery.AlarmHooker", "createCancelArgs2 args length invalid : %d", Integer.valueOf(objArr.length));
                        } else {
                            bVar = new b(null);
                            Object obj = objArr[0];
                            if (obj == null || (obj instanceof PendingIntent)) {
                                bVar.f211310a = (PendingIntent) obj;
                                bVar2 = bVar;
                            } else {
                                vi.j.f("Matrix.battery.AlarmHooker", "createCancelArgs2 args idx 0 not PendingIntent, %s", obj);
                            }
                        }
                    } else if (objArr.length != 1) {
                        vi.j.f("Matrix.battery.AlarmHooker", "createCancelArgs1 args length invalid : %d", Integer.valueOf(objArr.length));
                    } else {
                        bVar = new b(null);
                        Object obj2 = objArr[0];
                        if (obj2 == null || (obj2 instanceof PendingIntent)) {
                            bVar.f211310a = (PendingIntent) obj2;
                            bVar2 = bVar;
                        } else {
                            vi.j.f("Matrix.battery.AlarmHooker", "createCancelArgs1 args idx 0 not PendingIntent, %s", obj2);
                        }
                    }
                }
                if (bVar2 == null) {
                    vi.j.f("Matrix.battery.AlarmHooker", "dispatchCancel cancelArgs null", new Object[0]);
                    return;
                }
                synchronized (e.class) {
                    while (true) {
                        List list = e.f211338c;
                        if (i16 < ((ArrayList) list).size()) {
                            c cVar = (c) ((ArrayList) list).get(i16);
                            PendingIntent pendingIntent = bVar2.f211310a;
                            yg.h hVar = (yg.h) cVar;
                            hVar.getClass();
                            if (pendingIntent != null) {
                                pendingIntent.hashCode();
                                synchronized (hVar.f436395a.f436441c.f436428a) {
                                    r0.f436430c--;
                                }
                            }
                            i16++;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (objArr == null) {
            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args null", new Object[0]);
        } else {
            int i18 = Build.VERSION.SDK_INT;
            vi.j.c("Matrix.battery.AlarmHooker", "createSetArgs apiLevel:%d, codeName:%s, versionRelease:%s", Integer.valueOf(i18), Build.VERSION.CODENAME, Integer.valueOf(i18));
            int length2 = objArr.length;
            vi.j.c("Matrix.battery.AlarmHooker", "createSetArgsAccordingToArgsLength: length:%s", Integer.valueOf(length2));
            if (length2 != 3) {
                if (length2 != 4) {
                    if (length2 == 6 || length2 == 7) {
                        if (objArr.length == 7 || objArr.length == 6) {
                            dVar = new d(null);
                            Object obj3 = objArr[0];
                            if (obj3 instanceof Integer) {
                                dVar.f211326a = ((Integer) obj3).intValue();
                                Object obj4 = objArr[1];
                                if (obj4 instanceof Long) {
                                    dVar.f211327b = ((Long) obj4).longValue();
                                    Object obj5 = objArr[2];
                                    if (obj5 instanceof Long) {
                                        dVar.f211328c = ((Long) obj5).longValue();
                                        Object obj6 = objArr[3];
                                        if (obj6 instanceof Long) {
                                            dVar.f211329d = ((Long) obj6).longValue();
                                            Object obj7 = objArr[4];
                                            if (obj7 == null || (obj7 instanceof PendingIntent)) {
                                                dVar.f211331f = (PendingIntent) obj7;
                                                dVar2 = dVar;
                                            } else {
                                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 4 not PendingIntent, %s", obj7);
                                            }
                                        } else {
                                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 3 not Long, %s", obj6);
                                        }
                                    } else {
                                        vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 2 not Long, %s", obj5);
                                    }
                                } else {
                                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 1 not Long, %s", obj4);
                                }
                            } else {
                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 0 not Integer, %s", obj3);
                            }
                        } else {
                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args length invalid : %d", Integer.valueOf(objArr.length));
                        }
                    } else if (length2 != 8) {
                        if (objArr.length != 11) {
                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args length invalid : %d", Integer.valueOf(objArr.length));
                        } else {
                            dVar = new d(null);
                            Object obj8 = objArr[1];
                            if (obj8 instanceof Integer) {
                                dVar.f211326a = ((Integer) obj8).intValue();
                                Object obj9 = objArr[2];
                                if (obj9 instanceof Long) {
                                    dVar.f211327b = ((Long) obj9).longValue();
                                    Object obj10 = objArr[3];
                                    if (obj10 instanceof Long) {
                                        dVar.f211328c = ((Long) obj10).longValue();
                                        Object obj11 = objArr[4];
                                        if (obj11 instanceof Long) {
                                            dVar.f211329d = ((Long) obj11).longValue();
                                            Object obj12 = objArr[5];
                                            if (obj12 instanceof Integer) {
                                                dVar.f211330e = ((Integer) obj12).intValue();
                                                Object obj13 = objArr[6];
                                                if (obj13 == null || (obj13 instanceof PendingIntent)) {
                                                    dVar.f211331f = (PendingIntent) obj13;
                                                    dVar2 = dVar;
                                                } else {
                                                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 6 not PendingIntent, %s", obj13);
                                                }
                                            } else {
                                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 5 not Integer, %s", obj12);
                                            }
                                        } else {
                                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 4 not Long, %s", obj11);
                                        }
                                    } else {
                                        vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 3 not Long, %s", obj10);
                                    }
                                } else {
                                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 2 not Long, %s", obj9);
                                }
                            } else {
                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 1 not Integer, %s", obj8);
                            }
                        }
                    } else if (objArr.length != 8) {
                        vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args length invalid : %d", Integer.valueOf(objArr.length));
                    } else {
                        dVar = new d(null);
                        Object obj14 = objArr[0];
                        if (obj14 instanceof Integer) {
                            dVar.f211326a = ((Integer) obj14).intValue();
                            Object obj15 = objArr[1];
                            if (obj15 instanceof Long) {
                                dVar.f211327b = ((Long) obj15).longValue();
                                Object obj16 = objArr[2];
                                if (obj16 instanceof Long) {
                                    dVar.f211328c = ((Long) obj16).longValue();
                                    Object obj17 = objArr[3];
                                    if (obj17 instanceof Long) {
                                        dVar.f211329d = ((Long) obj17).longValue();
                                        Object obj18 = objArr[4];
                                        if (obj18 instanceof Integer) {
                                            dVar.f211330e = ((Integer) obj18).intValue();
                                            Object obj19 = objArr[5];
                                            if (obj19 == null || (obj19 instanceof PendingIntent)) {
                                                dVar.f211331f = (PendingIntent) obj19;
                                                dVar2 = dVar;
                                            } else {
                                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 5 not PendingIntent, %s", obj19);
                                            }
                                        } else {
                                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 4 not Integer, %s", obj18);
                                        }
                                    } else {
                                        vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 3 not Long, %s", obj17);
                                    }
                                } else {
                                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 2 not Long, %s", obj16);
                                }
                            } else {
                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 1 not Long, %s", obj15);
                            }
                        } else {
                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 0 not Integer, %s", obj14);
                        }
                    }
                } else if (objArr.length != 4) {
                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args length invalid : %d", Integer.valueOf(objArr.length));
                } else {
                    dVar = new d(null);
                    Object obj20 = objArr[0];
                    if (obj20 instanceof Integer) {
                        dVar.f211326a = ((Integer) obj20).intValue();
                        Object obj21 = objArr[1];
                        if (obj21 instanceof Long) {
                            dVar.f211327b = ((Long) obj21).longValue();
                            Object obj22 = objArr[2];
                            if (obj22 instanceof Long) {
                                dVar.f211329d = ((Long) obj22).longValue();
                                Object obj23 = objArr[3];
                                if (obj23 == null || (obj23 instanceof PendingIntent)) {
                                    dVar.f211331f = (PendingIntent) obj23;
                                    dVar2 = dVar;
                                } else {
                                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 3 not PendingIntent, %s", obj23);
                                }
                            } else {
                                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 2 not Long, %s", obj22);
                            }
                        } else {
                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 1 not Long, %s", obj21);
                        }
                    } else {
                        vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 0 not Integer, %s", obj20);
                    }
                }
            } else if (objArr.length != 3) {
                vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args length invalid : %d", Integer.valueOf(objArr.length));
            } else {
                dVar = new d(null);
                Object obj24 = objArr[0];
                if (obj24 instanceof Integer) {
                    dVar.f211326a = ((Integer) obj24).intValue();
                    Object obj25 = objArr[1];
                    if (obj25 instanceof Long) {
                        dVar.f211327b = ((Long) obj25).longValue();
                        Object obj26 = objArr[2];
                        if (obj26 == null || (obj26 instanceof PendingIntent)) {
                            dVar.f211331f = (PendingIntent) obj26;
                            dVar2 = dVar;
                        } else {
                            vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 2 not PendingIntent, %s", obj26);
                        }
                    } else {
                        vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 1 not Long, %s", obj25);
                    }
                } else {
                    vi.j.f("Matrix.battery.AlarmHooker", "createSetArgs args idx 0 not Integer, %s", obj24);
                }
            }
        }
        if (dVar2 == null) {
            vi.j.f("Matrix.battery.AlarmHooker", "dispatchSet setArgs null", new Object[0]);
            return;
        }
        synchronized (e.class) {
            int i19 = 0;
            while (true) {
                List list2 = e.f211338c;
                if (i19 < ((ArrayList) list2).size()) {
                    ((yg.h) ((c) ((ArrayList) list2).get(i19))).a(dVar2.f211326a, dVar2.f211327b, dVar2.f211328c, dVar2.f211329d, dVar2.f211330e, dVar2.f211331f, null);
                    i19++;
                }
            }
        }
    }
}
