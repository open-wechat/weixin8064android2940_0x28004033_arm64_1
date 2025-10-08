package ad3;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.mm.normsg.k;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import vc5.i;
import yo3.l;

/* loaded from: classes11.dex */
public class c implements d {

    /* renamed from: d, reason: collision with root package name */
    public static final i f2530d = new a();

    /* renamed from: a, reason: collision with root package name */
    public final q3 f2531a = new b(this, "NormsgSensorEngineWorker");

    /* renamed from: b, reason: collision with root package name */
    public final e f2532b = new e(this);

    /* renamed from: c, reason: collision with root package name */
    public final h f2533c = new h();

    public void a(Message message) {
        int i16 = message.what;
        e eVar = this.f2532b;
        h hVar = this.f2533c;
        switch (i16) {
            case 1:
                bd3.b bVar = (bd3.b) message.obj;
                int i17 = message.arg1;
                this.f2531a.removeMessages(6);
                String str = bVar.f14529c;
                hVar.getClass();
                k.k(str, i17, bVar.f14527a);
                if (hVar.f2547a) {
                    k.h();
                }
                Iterator it = ((ArrayList) hVar.f2548b).iterator();
                while (it.hasNext()) {
                    k.b(((Integer) it.next()).intValue());
                }
                Iterator it5 = ((ArrayList) hVar.f2549c).iterator();
                while (it5.hasNext()) {
                    k.a(((Integer) it5.next()).intValue());
                }
                if (!eVar.f2534d.get()) {
                    HashMap map = (HashMap) eVar.f2536f;
                    map.clear();
                    HandlerThread handlerThread = new HandlerThread("NSL");
                    eVar.f2538h = handlerThread;
                    handlerThread.start();
                    eVar.f2539i = new Handler(eVar.f2538h.getLooper());
                    int[] iArr = bd3.b.f14526d;
                    int i18 = 0;
                    while (true) {
                        d dVar = eVar.f2535e;
                        if (i18 >= 5) {
                            boolean zIsEmpty = map.isEmpty();
                            AtomicBoolean atomicBoolean = eVar.f2534d;
                            if (!zIsEmpty) {
                                atomicBoolean.set(true);
                                break;
                            } else {
                                ((c) dVar).b(3, 0);
                                atomicBoolean.set(false);
                                HandlerThread handlerThread2 = eVar.f2538h;
                                if (handlerThread2 != null) {
                                    handlerThread2.quit();
                                    break;
                                }
                            }
                        } else {
                            int i19 = iArr[i18];
                            if (bd3.a.a(i19) == 0) {
                                m2.e("MicroMsg.NormsgSensorListener", "Unknown sensor type " + i19, null);
                            } else {
                                SensorManager sensorManager = eVar.f2537g;
                                Sensor defaultSensor = sensorManager.getDefaultSensor(i19);
                                int iA = bd3.a.a(i19);
                                if (defaultSensor == null) {
                                    m2.j("MicroMsg.NormsgSensorListener", "Device has no sensor " + iA, null);
                                    ((c) dVar).b(1, iA);
                                } else {
                                    map.put(Integer.valueOf(iA), new f(defaultSensor));
                                    if (!sensorManager.registerListener(eVar, defaultSensor, 0, eVar.f2539i)) {
                                        ((c) dVar).b(2, iA);
                                    }
                                }
                            }
                            i18++;
                        }
                    }
                } else {
                    m2.j("MicroMsg.NormsgSensorEngine", "SensorListener is already started", null);
                    break;
                }
                break;
            case 2:
                int i26 = message.arg1;
                List list = (List) message.obj;
                if (list != null && !list.isEmpty()) {
                    hVar.getClass();
                    if (!list.isEmpty()) {
                        k.f(i26, list);
                        break;
                    }
                } else {
                    m2.e("MicroMsg.NormsgSensorEngine", "Sensor buffer is empty", null);
                    break;
                }
                break;
            case 3:
                String str2 = (String) message.obj;
                hVar.getClass();
                if (!k.j(str2)) {
                    int iD = k.d(str2);
                    if (iD >= 0) {
                        k.i(str2);
                        c(4, 0, str2, iD > 0 ? (iD * 20) + 2000 : 0);
                        break;
                    }
                } else {
                    d(str2);
                    break;
                }
                break;
            case 4:
                d((String) message.obj);
                break;
            case 5:
                String str3 = (String) message.obj;
                hVar.getClass();
                k.l(str3);
                if (!k.e()) {
                    c(6, 0, null, 0L);
                    break;
                }
                break;
            case 6:
                if (eVar.f2534d.get()) {
                    HashMap map2 = (HashMap) eVar.f2536f;
                    Iterator it6 = map2.values().iterator();
                    while (it6.hasNext()) {
                        eVar.f2537g.unregisterListener(eVar, ((f) it6.next()).f2540a);
                    }
                    eVar.f2534d.set(false);
                    map2.clear();
                    HandlerThread handlerThread3 = eVar.f2538h;
                    if (handlerThread3 != null) {
                        handlerThread3.quit();
                    }
                }
                hVar.f2547a = false;
                ((ArrayList) hVar.f2548b).clear();
                ((ArrayList) hVar.f2549c).clear();
                k.g();
                break;
        }
    }

    public void b(int i16, int i17) {
        h hVar = this.f2533c;
        if (i16 == 1) {
            ((ArrayList) hVar.f2549c).add(Integer.valueOf(i17));
            k.a(i17);
            return;
        }
        if (i16 == 2) {
            ((ArrayList) hVar.f2548b).add(Integer.valueOf(i17));
            k.b(i17);
            return;
        }
        if (i16 == 3) {
            hVar.f2547a = true;
            k.h();
        }
    }

    public final void c(int i16, int i17, Object obj, long j16) {
        try {
            Message messageObtain = Message.obtain();
            messageObtain.what = i16;
            messageObtain.arg1 = i17;
            messageObtain.obj = obj;
            this.f2531a.sendMessageDelayed(messageObtain, j16);
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSensorEngine", "Send msg error: %s" + th6.getMessage(), null);
        }
    }

    public final void d(String str) {
        h hVar = this.f2533c;
        hVar.getClass();
        byte[] bArrC = k.c(str);
        if (bArrC != null) {
            l.INSTANCE.Oc(str, bArrC);
        } else {
            m2.s("MicroMsg.NormsgSensorEngine", "Can't get encrypted sensor data: " + str, null);
        }
        hVar.getClass();
        k.l(str);
        if (k.e()) {
            return;
        }
        c(6, 0, null, 0L);
    }
}
