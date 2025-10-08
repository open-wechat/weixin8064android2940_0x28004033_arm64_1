package ba4;

import com.tencent.mm.plugin.traceroute.ui.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class m {

    /* renamed from: i */
    public static String f13942i;

    /* renamed from: j */
    public static p f13943j;

    /* renamed from: a */
    public boolean f13944a = false;

    /* renamed from: b */
    public final h f13945b = new h(this, null);

    /* renamed from: c */
    public final Map f13946c = new HashMap();

    /* renamed from: d */
    public final String f13947d;

    /* renamed from: e */
    public f f13948e;

    /* renamed from: f */
    public e f13949f;

    /* renamed from: g */
    public d f13950g;

    /* renamed from: h */
    public c f13951h;

    public m(String str) {
        this.f13947d = str;
        f13942i = eo.m.b().getAbsolutePath() + "/tencent/traceroute_log_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()).toString() + ".log";
    }

    public static void a(m mVar) {
        c cVar = mVar.f13951h;
        if (cVar != null) {
            ((x) cVar).f165365a.f165367a.f165341n.sendEmptyMessage(3);
        }
    }

    public void b(String[] strArr, boolean z16) {
        if (strArr == null || strArr.length == 0) {
            m2.e("MicroMsg.MMTraceRoute", "no ip contains", null);
            return;
        }
        String str = z16 ? "long: " : "short: ";
        for (String str2 : strArr) {
            String[] strArrSplit = str2.split(":");
            if (strArrSplit == null || strArrSplit.length != 3) {
                m2.e("MicroMsg.MMTraceRoute", "err ip ".concat(str2), null);
            } else {
                Map map = this.f13946c;
                if (((HashMap) map).containsKey(strArrSplit[0])) {
                    ((Set) ((HashMap) map).get(strArrSplit[0])).add(Integer.valueOf(x8.O(strArrSplit[1], 0)));
                } else {
                    HashSet hashSet = new HashSet();
                    hashSet.add(Integer.valueOf(x8.O(strArrSplit[1], 0)));
                    ((HashMap) map).put(strArrSplit[0], hashSet);
                    str = str + strArrSplit[0] + " ";
                }
            }
        }
        w6.a(f13942i, (str + "\n").getBytes());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void c(String str, String str2, Integer num) {
        if (str != null && str2 != null) {
            if (num.intValue() >= 0) {
                if (!this.f13945b.containsKey(str)) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    concurrentHashMap.put(num, new StringBuilder(str2));
                    this.f13945b.put(str, concurrentHashMap);
                } else if (((ConcurrentHashMap) this.f13945b.get(str)).containsKey(num)) {
                    ((StringBuilder) ((ConcurrentHashMap) this.f13945b.get(str)).get(num)).append(str2);
                } else {
                    new ConcurrentHashMap().put(num, new StringBuilder(str2));
                    ((ConcurrentHashMap) this.f13945b.get(str)).put(num, new StringBuilder(str2));
                }
            }
        }
    }

    public void d() {
        synchronized (this) {
            this.f13944a = true;
        }
        p pVar = f13943j;
        if (pVar != null) {
            try {
                pVar.shutdownNow();
            } catch (Exception e16) {
                m2.e("MicroMsg.MMTraceRoute", "failed to shutdown threadpool: " + e16.getMessage(), null);
            }
        }
    }
}
