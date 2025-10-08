package g41;

import android.content.Context;
import android.os.Build;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import h41.i;
import h41.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import l41.e;
import l41.p;
import ue.u;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a */
    public final i f236002a;

    /* renamed from: b */
    public final l41.i f236003b;

    public c(Context context) {
        this.f236002a = new i(context);
        this.f236003b = new l41.i(context);
    }

    public void a() {
        i iVar = this.f236002a;
        synchronized (iVar) {
            m2.j("MicroMsg.Ble.BleConnectMgr", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new Object[0]);
            if (iVar.f258898b == null) {
                iVar.f258898b = new ConcurrentHashMap();
            }
            iVar.f258898b.clear();
        }
        l41.i iVar2 = this.f236003b;
        synchronized (iVar2) {
            m2.j(iVar2.f295653a, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new Object[0]);
            iVar2.f295658f.set(true);
            iVar2.f295666n = new l41.b(iVar2.f295653a);
            iVar2.f295656d = new HashMap();
            iVar2.f295660h = new ArrayList();
            iVar2.f295655c = new e(iVar2);
            iVar2.b();
        }
    }

    public void b() {
        Context context;
        i iVar = this.f236002a;
        synchronized (iVar) {
            m2.j("MicroMsg.Ble.BleConnectMgr", "uninit", new Object[0]);
            Map map = iVar.f258898b;
            if (map != null) {
                Iterator it = ((ConcurrentHashMap) map).values().iterator();
                while (it.hasNext()) {
                    ((k) it.next()).p();
                }
                ((ConcurrentHashMap) iVar.f258898b).clear();
                iVar.f258898b = null;
            }
            iVar.f258899c = null;
            iVar.f258900d = null;
            iVar.f258901e = null;
        }
        l41.i iVar2 = this.f236003b;
        synchronized (iVar2) {
            m2.j(iVar2.f295653a, "uninit", new Object[0]);
            iVar2.d();
            iVar2.f295658f.set(false);
            iVar2.f295666n = p.f295673a;
            Map map2 = iVar2.f295656d;
            if (map2 != null) {
                ((HashMap) map2).clear();
            }
            List list = iVar2.f295660h;
            if (list != null) {
                ((ArrayList) list).clear();
            }
            if ((Build.VERSION.SDK_INT < 31 || ((context = iVar2.f295654b) != null && u.b(context, null, "android.permission.BLUETOOTH_SCAN"))) && m41.b.d() != null && m41.b.d().isDiscovering()) {
                m41.b.d().cancelDiscovery();
            }
            synchronized (iVar2) {
                if (iVar2.f295662j != null && iVar2.f295654b != null) {
                    m2.j(iVar2.f295653a, "bluetoothStateListener uninit", null);
                    iVar2.f295654b.unregisterReceiver(iVar2.f295662j);
                    iVar2.f295662j = null;
                }
            }
        }
        iVar2.f295655c = null;
    }
}
