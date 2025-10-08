package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import ph5.n0;
import sf2.d3;

/* loaded from: classes14.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f232169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f232171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d3 f232172g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f232173h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s64.b f232174i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f232175m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f f232176n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f232177o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar, String str, long j16, d3 d3Var, boolean z16, s64.b bVar, long j17, f fVar, long j18) {
        super(0);
        this.f232169d = yVar;
        this.f232170e = str;
        this.f232171f = j16;
        this.f232172g = d3Var;
        this.f232173h = z16;
        this.f232174i = bVar;
        this.f232175m = j17;
        this.f232176n = fVar;
        this.f232177o = j18;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        y yVar = this.f232169d;
        ConcurrentHashMap concurrentHashMap = yVar.f232202b;
        String str = this.f232170e;
        e eVar = (e) concurrentHashMap.get(str);
        d dVar = e.V;
        d3 d3Var = this.f232172g;
        if (eVar != null) {
            long j16 = this.f232171f;
            if (j16 > 0) {
                eVar.f232048g = j16;
                eVar.f232047f = j16 / 1000;
            }
            eVar.E = true;
            dVar.d(eVar, d3Var);
            m2.j("FinderNetworkFlowReport", "PRERENDER_stopPreRenderForStartPlay " + eVar.Q + ' ' + str + " item:" + eVar, null);
        } else {
            eVar = null;
        }
        h hVar = (h) yVar.f232203c.get(str);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (hVar != null) {
            ArrayList arrayList = hVar.f232109f;
            boolean z16 = (arrayList.isEmpty() ^ true) && !((e) n0.g0(arrayList)).A;
            boolean z17 = this.f232173h;
            if (z17 && z16) {
                e eVar2 = (e) n0.g0(arrayList);
                if (z17 && eVar2.O > 0) {
                    eVar2.P += kc.a() - eVar2.O;
                    eVar2.O = 0L;
                }
                m2.s("FinderNetworkFlowReport", "PLAY_onPlayerStart " + str + " isManualStart item " + hVar, null);
            } else if (!hVar.f232104a || hVar.f232106c) {
                m2.s("FinderNetworkFlowReport", "PLAY_onPlayerStart " + str + " invalid item " + hVar, null);
            } else if (hVar.f232105b || arrayList.size() != 1) {
                StringBuilder sb6 = new StringBuilder();
                s64.b bVar = this.f232174i;
                sb6.append(yVar.d(bVar.f352266a));
                sb6.append(' ');
                sb6.append(bVar.f352271f);
                sb6.append(' ');
                sb6.append(str);
                String string = sb6.toString();
                e eVarA = dVar.a(this.f232175m, str, bVar);
                eVarA.f232067z = true;
                eVarA.f232059r = kc.a();
                kotlin.jvm.internal.o.g(string, "<set-?>");
                eVarA.Q = string;
                eVarA.f232066y = arrayList.size();
                if (eVar != null) {
                    hVar.f232108e = false;
                    eVarA.S = eVar;
                    if (((int) eVar.f232042a) == 5) {
                        eVarA.B = true;
                        eVarA.C = false;
                    }
                    dVar.c(eVarA, d3Var);
                    m2.j("FinderNetworkFlowReport", "PLAY_onPlayerStart#hasPreRender " + string + ' ' + eVarA, null);
                } else {
                    f fVar = this.f232176n;
                    if (fVar != null) {
                        fVar.a(new r(string, eVarA));
                    }
                }
                m2.j("FinderNetworkFlowReport", "PLAY_onPlayerStart#itembegin " + string + ' ' + eVarA, null);
                arrayList.add(eVarA);
            } else {
                hVar.f232105b = true;
                e eVar3 = (e) n0.V(arrayList);
                eVar3.f232067z = true;
                eVar3.f232061t = this.f232177o;
                eVar3.f232066y = 0L;
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("FinderNetworkFlowReport", "PLAY_onPlayerStart invalid item " + str + ' ' + yVar, null);
        }
        return f0Var2;
    }
}
