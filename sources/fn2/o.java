package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes14.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s64.b f232156d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f232157e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f232158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f232159g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f232160h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s64.b bVar, y yVar, String str, long j16, f fVar) {
        super(0);
        this.f232156d = bVar;
        this.f232157e = yVar;
        this.f232158f = str;
        this.f232159g = j16;
        this.f232160h = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.f0 f0Var;
        StringBuilder sb6 = new StringBuilder();
        s64.b bVar = this.f232156d;
        sb6.append(bVar.f352271f);
        sb6.append('.');
        int i16 = bVar.f352266a;
        y yVar = this.f232157e;
        sb6.append(yVar.d(i16));
        sb6.append('.');
        String str = this.f232158f;
        sb6.append(j42.w.k(str, 0, 0, 3, null));
        String string = sb6.toString();
        ConcurrentHashMap concurrentHashMap = yVar.f232203c;
        h hVar = (h) concurrentHashMap.get(str);
        if (hVar != null) {
            m2.s("FinderNetworkFlowReport", "PLAY_onPlayerPrepare " + string + " invalid item " + hVar, null);
        }
        e eVarA = e.V.a(this.f232159g, str, bVar);
        h hVar2 = new h(false, false, false, false, false, new ArrayList());
        hVar2.f232104a = true;
        f fVar = this.f232160h;
        if (fVar != null) {
            fVar.a(new n(string, eVarA));
        }
        e eVar = (e) yVar.f232202b.get(str);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (eVar != null) {
            m2.j("FinderNetworkFlowReport", "PLAY_onPlayerPrepare#hitPreRender " + string + ' ' + eVarA, null);
            hVar2.f232108e = true;
            concurrentHashMap.put(str, hVar2);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            eVarA.f232067z = true;
            eVarA.f232059r = kc.a();
            kotlin.jvm.internal.o.g(string, "<set-?>");
            eVarA.Q = string;
            hVar2.f232107d = i16 == 2;
            hVar2.f232109f.add(eVarA);
            concurrentHashMap.put(str, hVar2);
            m2.j("FinderNetworkFlowReport", "PLAY_onPlayerPrepare#itembegin " + string + ' ' + eVarA, null);
        }
        return f0Var2;
    }
}
