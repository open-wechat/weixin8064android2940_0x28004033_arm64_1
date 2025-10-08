package l51;

import android.content.BroadcastReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f295843a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static BroadcastReceiver f295844b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f295845c;

    public static void a(String str) {
        Map map = f295843a;
        ((ConcurrentHashMap) map).remove(str);
        m2.j("MicroMsg.BeaconManager", "remove Beacon appid:%s", str);
        if (((ConcurrentHashMap) map).size() != 0 || f295844b == null) {
            return;
        }
        m2.j("MicroMsg.BeaconManager", "bluetoothStateListener uninit", null);
        a3.f181960a.unregisterReceiver(f295844b);
        f295844b = null;
    }
}
