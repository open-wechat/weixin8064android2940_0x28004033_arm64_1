package fz;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import jq.t;
import kotlin.jvm.internal.o;
import r53.a4;
import rd5.t0;
import ru1.m;

/* loaded from: classes.dex */
public final class b implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        o.d(map);
        String str2 = (String) map.get(".sysmsg.emojisync.syncparam");
        m2.j("MicroMsg.EmojiSyncMsgConsumer", "emoji sync message: syncParam = " + str2, null);
        if (m.f349666b) {
            ((t0) t0.f344539d).B(a.f234250d);
        }
        new t(0, str2).a();
        return null;
    }
}
