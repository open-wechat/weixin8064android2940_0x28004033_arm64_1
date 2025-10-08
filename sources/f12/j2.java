package f12;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;
import pp2.o7;
import x52.nl;

@cv4.b
/* loaded from: classes7.dex */
public final class j2 extends bv4.w implements o7 {

    /* renamed from: i, reason: collision with root package name */
    public kotlinx.coroutines.q2 f225530i;

    /* renamed from: n, reason: collision with root package name */
    public long f225532n;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f225525d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f225526e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f225527f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public long f225528g = 60000;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f225529h = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f225531m = kotlinx.coroutines.y0.a(((b3) r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));

    /* renamed from: o, reason: collision with root package name */
    public final HashSet f225533o = new HashSet();

    /* renamed from: p, reason: collision with root package name */
    public final CopyOnWriteArrayList f225534p = new CopyOnWriteArrayList();

    public List aa(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.D).getValue()).p()).intValue();
        if (iIntValue <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveQosReportService", "getReportCgiQosList: switch is close, source=".concat(source), null);
            return ph5.p0.f327427d;
        }
        List listJ0 = ph5.n0.J0(new ArrayList(this.f225534p), iIntValue);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveQosReportService", "getReportCgiQosList: source=" + source + ", qosSize=" + listJ0.size(), null);
        return listJ0;
    }

    public void da(long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveQosReportService", "reportCgiWithLiveId: isAdd=" + z16 + ", liveId=" + ah0.v.t(j16), null);
        HashSet hashSet = this.f225533o;
        if (z16) {
            hashSet.add(Long.valueOf(j16));
        } else {
            hashSet.remove(Long.valueOf(j16));
        }
    }
}
