package j31;

import com.tencent.mm.plugin.appbrand.ipc.i0;
import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class d extends n0 {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "onStartReportCanvasData";

    /* renamed from: i */
    public static i0 f276510i;

    public void x(t8 t8Var, c cVar, int i16) {
        m2.j("MicroMsg.OnStartReportCanvasDataEvent", "hy: trigger event %d", Integer.valueOf(cVar.f276509d));
        u(t8Var);
        HashMap map = new HashMap(1);
        map.put("event", Integer.valueOf(cVar.f276509d));
        map.put("viewId", Integer.valueOf(i16));
        t(map);
        m();
    }
}
