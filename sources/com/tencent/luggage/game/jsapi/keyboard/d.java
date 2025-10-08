package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.mm.plugin.appbrand.jsapi.n0;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class d extends n0 {
    static final int CTRL_INDEX = -2;
    static final String NAME = "onKeyboardConfirm";

    public void x(String str, t8 t8Var) {
        if (t8Var.isRunning()) {
            HashMap map = new HashMap(2);
            map.put("errMsg", "ok");
            map.put("value", str);
            t(map);
            u(t8Var);
            m();
        }
    }
}
