package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import sf2.d3;

/* loaded from: classes14.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f232184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s64.b f232186f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f232187g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d3 f232188h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y f232189i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(long j16, String str, s64.b bVar, String str2, d3 d3Var, y yVar) {
        super(0);
        this.f232184d = j16;
        this.f232185e = str;
        this.f232186f = bVar;
        this.f232187g = str2;
        this.f232188h = d3Var;
        this.f232189i = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        ConcurrentHashMap concurrentHashMap;
        String str;
        String str2;
        String str3;
        oh5.f0 f0Var2;
        d dVar = e.V;
        long j16 = this.f232184d;
        String str4 = this.f232185e;
        s64.b bVar = this.f232186f;
        e eVarA = dVar.a(j16, str4, bVar);
        eVarA.D = true;
        String str5 = this.f232187g;
        kotlin.jvm.internal.o.g(str5, "<set-?>");
        eVarA.Q = str5;
        int i16 = bVar.f352266a;
        if (i16 == 4) {
            eVarA.L = true;
        }
        dVar.c(eVarA, this.f232188h);
        y yVar = this.f232189i;
        e eVar = (e) yVar.f232202b.get(str4);
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        ConcurrentHashMap concurrentHashMap2 = yVar.f232202b;
        if (eVar != null) {
            long jA = kc.a() - eVar.f232064w;
            f0Var = f0Var3;
            StringBuilder sb6 = new StringBuilder("PRERENDER_startPreRender ");
            concurrentHashMap = concurrentHashMap2;
            str = "PRERENDER_startPreRender ";
            sb6.append(yVar.d(i16));
            sb6.append(' ');
            sb6.append(str5);
            sb6.append(" duplicated recentRecordDiffMs:");
            sb6.append(jA);
            sb6.append(" mediaId:");
            sb6.append(str4);
            sb6.append(" feedId:");
            sb6.append(ah0.v.t(j16));
            sb6.append(" startRecordMs:");
            sb6.append(eVar.f232064w);
            str3 = " size:";
            sb6.append(str3);
            sb6.append(concurrentHashMap.size());
            str2 = " list:";
            sb6.append(str2);
            m2.s("FinderNetworkFlowReport", sb6.toString(), null);
            f0Var2 = f0Var;
        } else {
            f0Var = f0Var3;
            concurrentHashMap = concurrentHashMap2;
            str = "PRERENDER_startPreRender ";
            str2 = " list:";
            str3 = " size:";
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            m2.j("FinderNetworkFlowReport", str + yVar.d(i16) + ' ' + str5 + " mediaId:" + str4 + " feedId:" + ah0.v.t(j16) + str3 + concurrentHashMap.size() + str2, null);
        }
        concurrentHashMap.put(str4, eVarA);
        return f0Var;
    }
}
