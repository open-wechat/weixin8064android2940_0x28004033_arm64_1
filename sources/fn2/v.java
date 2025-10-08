package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import sf2.d3;

/* loaded from: classes14.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f232190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s64.b f232192f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f232193g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y f232194h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(long j16, String str, s64.b bVar, d3 d3Var, y yVar) {
        super(0);
        this.f232190d = j16;
        this.f232191e = str;
        this.f232192f = bVar;
        this.f232193g = d3Var;
        this.f232194h = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        oh5.f0 f0Var;
        d dVar = e.V;
        long j16 = this.f232190d;
        String str2 = this.f232191e;
        s64.b bVar = this.f232192f;
        e eVarA = dVar.a(j16, str2, bVar);
        String str3 = bVar.f352271f;
        kotlin.jvm.internal.o.g(str3, "<set-?>");
        eVarA.Q = str3;
        eVarA.F = this.f232193g.field_cacheSize;
        y yVar = this.f232194h;
        e eVar = (e) yVar.f232201a.get(str2);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        ConcurrentHashMap concurrentHashMap = yVar.f232201a;
        if (eVar != null) {
            long jA = kc.a() - eVar.f232064w;
            StringBuilder sb6 = new StringBuilder("PRELOAD_startPreload ");
            sb6.append(eVar.Q);
            sb6.append(" duplicated recentRecordDiffMs:");
            sb6.append(jA);
            sb6.append(" mediaId:");
            sb6.append(str2);
            sb6.append(" feedId:");
            sb6.append(ah0.v.t(j16));
            sb6.append(" startRecordMs:");
            sb6.append(eVar.f232064w);
            sb6.append(" size:");
            sb6.append(concurrentHashMap.size());
            str = " list:";
            sb6.append(str);
            m2.s("FinderNetworkFlowReport", sb6.toString(), null);
            f0Var = f0Var2;
        } else {
            str = " list:";
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("FinderNetworkFlowReport", "PRELOAD_startPreload " + eVarA.Q + " mediaId:" + str2 + " feedId:" + ah0.v.t(j16) + " size:" + concurrentHashMap.size() + str, null);
        }
        concurrentHashMap.put(str2, eVarA);
        return f0Var2;
    }
}
