package j61;

import com.tencent.mm.plugin.appbrand.page.wb;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j2 extends c0 {

    @Deprecated
    public static final int CTRL_INDEX = 584;

    @Deprecated
    public static final String NAME = "private_setPageOrientation";

    public j2() {
        super(wb.class);
    }

    @Override // j61.c0
    public void C(com.tencent.mm.plugin.appbrand.y env, JSONObject data, int i16, Object obj) {
        wb ext = (wb) obj;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(ext, "ext");
        String strOptString = data.optString("orientation", null);
        if (strOptString == null) {
            env.a(i16, o("fail:invalid data"));
            return;
        }
        if (nb1.m.c(strOptString) == null) {
            env.a(i16, o("fail:invalid data"));
            return;
        }
        HashMap map = new HashMap();
        map.put(k(), strOptString);
        ext.l(strOptString, map);
        env.a(i16, o("ok"));
    }
}
