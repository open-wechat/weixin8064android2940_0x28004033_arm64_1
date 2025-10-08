package f82;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f227209d = new b0();

    public b0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d15.g it = (d15.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("realEnterPlaying removeCallback player: ");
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
