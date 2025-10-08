package i31;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class a extends n0 {
    public static final int CTRL_INDEX = 667;
    public static final String NAME = "onGameRecorderStateChange";

    public void x(t8 t8Var, int i16, String str) {
        u(t8Var);
        m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch error: %d, %s", Integer.valueOf(i16), str);
        HashMap map = new HashMap(3);
        map.put("state", "error");
        map.put("errCode", Integer.valueOf(i16));
        map.put("errMsg", str);
        t(map);
        m();
    }

    public void y(t8 t8Var) {
        u(t8Var);
        m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch pause", null);
        HashMap map = new HashMap(1);
        map.put("state", "pause");
        t(map);
        m();
    }

    public void z(t8 t8Var) {
        u(t8Var);
        m2.j("MicroMsg.OnGameRecorderStateChangeEvent", "hy: dispatch resume", null);
        HashMap map = new HashMap(1);
        map.put("state", "resume");
        t(map);
        m();
    }
}
