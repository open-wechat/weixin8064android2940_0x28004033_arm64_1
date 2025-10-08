package gj4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public interface e {
    default void b(y2 y2Var, String str) {
        HashMap map = new HashMap();
        map.put("retCode", -1);
        map.put("err_code", -1);
        if (x8.K0(str)) {
            c(y2Var.f247558c, y2Var.f247564i + ":fail", map);
            return;
        }
        c(y2Var.f247558c, y2Var.f247564i + ":fail " + str, map);
    }

    void c(String str, String str2, Map map);
}
