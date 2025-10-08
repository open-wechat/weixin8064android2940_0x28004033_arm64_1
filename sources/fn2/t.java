package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import sf2.d3;

/* loaded from: classes14.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f232178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f232180f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f232181g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f232182h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f232183i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar, String str, d3 d3Var, long j16, long j17, f fVar) {
        super(0);
        this.f232178d = yVar;
        this.f232179e = str;
        this.f232180f = d3Var;
        this.f232181g = j16;
        this.f232182h = j17;
        this.f232183i = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        ConcurrentHashMap concurrentHashMap = this.f232178d.f232203c;
        String str = this.f232179e;
        h hVar = (h) concurrentHashMap.get(str);
        if (hVar != null) {
            y yVar = this.f232178d;
            d3 d3Var = this.f232180f;
            long j16 = this.f232181g;
            long j17 = this.f232182h;
            f fVar = this.f232183i;
            boolean z16 = hVar.f232106c;
            ArrayList arrayList = hVar.f232109f;
            if (!z16 && !arrayList.isEmpty()) {
                hVar.f232106c = true;
                e eVar = (e) n0.g0(arrayList);
                if (!eVar.A) {
                    y.b(yVar, hVar, eVar, d3Var, j16, j17, true, fVar, "onPlayerStop");
                }
                y.a(yVar, str, hVar, "onPlayerStop");
            } else if (hVar.f232108e && arrayList.isEmpty()) {
                yVar.f232203c.remove(str);
                m2.s("FinderNetworkFlowReport", "PLAY_onPlayerStop pre render item remove " + str + ' ' + yVar.g() + ' ' + hVar, null);
            } else {
                m2.s("FinderNetworkFlowReport", "PLAY_onPlayerStop invalid item " + str + ' ' + hVar, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
