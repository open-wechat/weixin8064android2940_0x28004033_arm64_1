package f82;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f227228d = new g0();

    public g0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d15.g it = (d15.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("triggerLiveEnterAnim removeCallback player: ");
        HashMap map = it.f207487i;
        sb6.append(map.get("key_player"));
        m2.j("FinderLiveSurfaceViewService", sb6.toString(), null);
        Object obj2 = map.get("key_player");
        yh0.c cVar = obj2 instanceof yh0.c ? (yh0.c) obj2 : null;
        if (cVar != null) {
            m2.j("FinderLiveSurfaceViewService", "remove callback stop play", null);
            xh0.w.s(cVar, true, false, false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
