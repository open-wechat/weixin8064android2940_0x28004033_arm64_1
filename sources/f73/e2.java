package f73;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Map f226394d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f226395e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f226396f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r6 f226397g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f1 f226398h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g2 f226399i;

    public e2(g2 g2Var, Map map, c1 c1Var, r6 r6Var, f1 f1Var) {
        this.f226399i = g2Var;
        this.f226395e = map;
        this.f226396f = c1Var;
        this.f226397g = r6Var;
        this.f226398h = f1Var;
        this.f226394d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f226395e;
        Integer numValueOf = Integer.valueOf(map.size());
        c1 c1Var = this.f226396f;
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv true scan start fileScanResult[%s], subDirMap[%d]", c1Var, numValueOf);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f226399i.Fa(this.f226397g, this.f226396f, null, null, this.f226394d, true, 0);
        if (map.size() > 0) {
            Iterator it = map.entrySet().iterator();
            while (it != null && it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c1Var.f226372h.add(new d1((String) entry.getKey(), ((Integer) entry.getValue()).intValue()));
            }
        }
        c1Var.f226370f = System.currentTimeMillis() - jCurrentTimeMillis;
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv true scan end takes[%d], emptySubDir[%d], fileScanResult[%s], tid[%d]", Long.valueOf(c1Var.f226370f), Integer.valueOf(map.values().size()), c1Var, Long.valueOf(Thread.currentThread().getId()));
        ((b2) this.f226398h).a(0, c1Var);
    }
}
