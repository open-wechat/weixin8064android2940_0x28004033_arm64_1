package com.tencent.mm.booter;

import android.bluetooth.BluetoothAdapter;
import android.os.Looper;
import com.tencent.mm.autogen.events.ExDeviceIBeaconRangingEvent;
import com.tencent.mm.autogen.events.ExDeviceIBeaconRangingResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import dl.f6;
import dl.g6;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.n8;
import wq4.ao3;

/* loaded from: classes8.dex */
public abstract class l2 {

    /* renamed from: a, reason: collision with root package name */
    public static ru0.e f60506a = null;

    /* renamed from: b, reason: collision with root package name */
    public static float f60507b = -85.0f;

    /* renamed from: c, reason: collision with root package name */
    public static float f60508c = -1000.0f;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f60509d;

    /* renamed from: e, reason: collision with root package name */
    public static final Map f60510e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final List f60511f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public static Boolean f60512g = Boolean.FALSE;

    /* renamed from: h, reason: collision with root package name */
    public static final ru0.c f60513h = new i2();

    /* renamed from: i, reason: collision with root package name */
    public static final e4 f60514i = new e4(Looper.getMainLooper(), (d4) new k2(), true);

    /* renamed from: j, reason: collision with root package name */
    public static final IListener f60515j;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f60515j = new IListener<ExDeviceIBeaconRangingResultEvent>(b0Var) { // from class: com.tencent.mm.booter.PostTaskStartRangeForIBeacon$3
            {
                this.__eventId = -1172394697;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ExDeviceIBeaconRangingResultEvent exDeviceIBeaconRangingResultEvent = (ExDeviceIBeaconRangingResultEvent) iEvent;
                if (exDeviceIBeaconRangingResultEvent != null) {
                    g6 g6Var = exDeviceIBeaconRangingResultEvent.f51492g;
                    String str = g6Var.f212908a;
                    int i16 = g6Var.f212909b;
                    int i17 = g6Var.f212910c;
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) l2.f60510e;
                    if (!concurrentHashMap.containsKey(str + "," + i16 + "," + i17)) {
                        ao3 ao3Var = new ao3();
                        ao3Var.f394936d = str;
                        ao3Var.f394937e = i16;
                        ao3Var.f394938f = 65535 & i17;
                        ao3Var.f394939g = g6Var.f212911d;
                        concurrentHashMap.put(str + "," + i16 + "," + i17, ao3Var);
                        if (g6Var.f212911d >= 0.0d && ((CopyOnWriteArrayList) l2.f60511f).size() >= 1) {
                            int i18 = 0;
                            while (true) {
                                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) l2.f60511f;
                                if (i18 >= copyOnWriteArrayList.size()) {
                                    break;
                                }
                                ao3 ao3Var2 = (ao3) copyOnWriteArrayList.get(i18);
                                if (g6Var.f212911d >= ao3Var2.f394939g) {
                                    if (i18 == copyOnWriteArrayList.size() - 1 && g6Var.f212911d > ao3Var2.f394939g) {
                                        copyOnWriteArrayList.add(ao3Var);
                                        break;
                                    }
                                    i18++;
                                } else {
                                    copyOnWriteArrayList.add(i18, ao3Var);
                                    break;
                                }
                            }
                        } else {
                            ((CopyOnWriteArrayList) l2.f60511f).add(ao3Var);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskStartRangeForIBeacon", "[shakezb]result iBeacon = %s,beaconMap.size:%d", str + "," + i16 + "," + i17, Integer.valueOf(((ConcurrentHashMap) l2.f60510e).size()));
                }
                return false;
            }
        };
    }

    public static void a() {
        ru0.e eVar;
        if (!rg0.j1.a() || rg0.m.s()) {
            return;
        }
        com.tencent.mm.storage.r2 r2VarQ = n8.b().q();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_IS_OPEN_BOOLEAN;
        Boolean boolValueOf = Boolean.valueOf(x8.m1((Boolean) r2VarQ.m(y2Var, null), false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskStartRangeForIBeacon", "the range road status is " + boolValueOf, null);
        if (boolValueOf.booleanValue()) {
            if (x8.i1() - x8.k1((Long) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_OPEN_TIEMSTAMP_LONG, null), 0L) > x8.k1((Long) n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_CHANNEL_OPEN_TIME_LONG, null), 0L)) {
                n8.b().q().x(y2Var, Boolean.FALSE);
                n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_LAST_BEACONINFO_STRING, "");
                n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, "");
                n8.b().getClass();
                rg0.j1.i();
                rg0.j1.b().y();
                return;
            }
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null || defaultAdapter.getState() != 12) {
                n8.b().q().x(com.tencent.mm.storage.y2.USERINFO_IBEACON_PUSH_BEACONINFO_STRING, "");
                return;
            }
            List<String> listE = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().e();
            if (listE != null) {
                for (String str : listE) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PostTaskStartRangeForIBeacon", "op=true,iBeacon = %s", str);
                    ExDeviceIBeaconRangingEvent exDeviceIBeaconRangingEvent = new ExDeviceIBeaconRangingEvent();
                    f6 f6Var = exDeviceIBeaconRangingEvent.f51491g;
                    f6Var.f212787a = str;
                    f6Var.f212788b = true;
                    exDeviceIBeaconRangingEvent.e();
                }
                ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                f60506a = ru0.p.d();
                e4 e4Var = f60514i;
                if (e4Var.e()) {
                    e4Var.c(3000L, 3000L);
                }
                if (!f60509d && (eVar = f60506a) != null) {
                    ((ru0.p) eVar).j(f60513h, true, false, false);
                }
                f60515j.alive();
            }
        }
    }
}
