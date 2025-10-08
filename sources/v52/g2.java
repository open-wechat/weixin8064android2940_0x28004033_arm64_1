package v52;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pp2.j7;
import wq4.a21;
import wq4.jp1;
import wq4.vy3;
import wq4.y75;

/* loaded from: classes9.dex */
public final class g2 {

    /* renamed from: e */
    public static volatile LinkedList f378478e;

    /* renamed from: f */
    public static volatile boolean f378479f;

    /* renamed from: h */
    public static j7 f378481h;

    /* renamed from: a */
    public static final g2 f378474a = new g2();

    /* renamed from: b */
    public static final Map f378475b = Collections.synchronizedMap(new HashMap());

    /* renamed from: c */
    public static final ConcurrentHashMap f378476c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final int f378477d = 1;

    /* renamed from: g */
    public static final int f378480g = 60;

    /* renamed from: i */
    public static final com.tencent.mm.sdk.platformtools.q3 f378482i = new com.tencent.mm.sdk.platformtools.q3("FinderLiveNotifyRefreshManager", d2.f378443d);

    public synchronized void a(LinkedList data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (!data.isEmpty() && f378479f) {
            f378478e = data;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyRefreshManager", "allow to request,size = " + data.size(), null);
            com.tencent.mm.sdk.platformtools.q3 q3Var = f378482i;
            int i16 = f378477d;
            q3Var.removeMessages(i16);
            q3Var.sendMessage(q3Var.obtainMessage(i16, data));
        }
    }

    public void b(a21 a21Var) {
        jp1 jp1Var;
        LinkedList list;
        if (a21Var == null || (jp1Var = (jp1) a21Var.getCustom(1)) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyRefreshManager", "updateLiveInfoResp liveInfo null", null);
            return;
        }
        vy3 vy3Var = (vy3) a21Var.getCustom(29);
        if (vy3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyRefreshManager", "updateLiveInfoResp notification_dynamic_display_info null", null);
            return;
        }
        f378476c.put(Long.valueOf(jp1Var.getLong(0)), (y75) vy3Var.getCustom(0));
        StringBuilder sb6 = new StringBuilder("updateLiveInfoResp liveId:");
        sb6.append(jp1Var.getLong(0));
        sb6.append(", reason isvalid:");
        y75 y75Var = (y75) vy3Var.getCustom(0);
        sb6.append(y75Var != null ? Boolean.valueOf(y75Var.getBoolean(0)) : null);
        sb6.append(", string:");
        y75 y75Var2 = (y75) vy3Var.getCustom(0);
        sb6.append((y75Var2 == null || (list = y75Var2.getList(1)) == null) ? null : ph5.n0.e0(list, null, null, null, 0, null, f2.f378466d, 31, null));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyRefreshManager", sb6.toString(), null);
    }
}
