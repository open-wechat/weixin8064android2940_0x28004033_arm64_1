package fn2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f232195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f232196e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, String str) {
        super(0);
        this.f232195d = yVar;
        this.f232196e = str;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f232195d;
        ConcurrentHashMap concurrentHashMap = yVar.f232202b;
        String str = this.f232196e;
        e eVar = (e) concurrentHashMap.get(str);
        if (eVar != null) {
            eVar.I = true;
            m2.j("FinderNetworkFlowReport", "PRERENDER_stopPreRenderForPlayerStop " + eVar.Q + ' ' + str + " item:" + eVar, null);
            eVar.E = true;
            if (eVar.f232042a == 4 || eVar.f232041J) {
                yVar.f232202b.remove(str);
                yVar.f(eVar, "stopPreRenderForPlayerStop");
            }
        }
        return oh5.f0.f319900a;
    }
}
