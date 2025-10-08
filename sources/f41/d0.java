package f41;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f225808a = new d0();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f225809b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static v0 f225810c;

    /* renamed from: d, reason: collision with root package name */
    public static com.tencent.mm.plugin.appbrand.jsapi.bluetooth.o f225811d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile boolean f225812e;

    public final void a() {
        synchronized (this) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f225809b;
            ArrayList<a0> arrayList = new ArrayList(concurrentHashMap.size());
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((a0) ((Map.Entry) it.next()).getValue());
            }
            for (a0 a0Var : arrayList) {
                m2.j("MicroMsg.BLE.PeripheralBleServerManager", "destroy server #" + a0Var.f225794d, null);
                a0Var.c();
            }
            ((ConcurrentHashMap) f225809b).clear();
        }
    }

    public final a0 b(int i16) {
        if (f225812e) {
            return null;
        }
        return (a0) ((ConcurrentHashMap) f225809b).get(Integer.valueOf(i16));
    }
}
