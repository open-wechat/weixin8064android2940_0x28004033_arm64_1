package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class xd extends f {
    public static final int CTRL_INDEX = 65;
    public static final String NAME = "systemLog";

    /* renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f79003g = new ThreadLocal();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l service, JSONObject data, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(StateEvent.Name.MESSAGE);
        if (strOptString == null || strOptString.length() == 0) {
            return;
        }
        try {
            ThreadLocal threadLocal = f79003g;
            String strC = (String) threadLocal.get();
            if (strC == null) {
                strC = C(service);
                threadLocal.set(strC);
            }
            ai5.v.a(new StringReader(strOptString), new wd(strC));
            service.a(i16, o("ok"));
        } catch (OutOfMemoryError unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSystemLog", "oom", null);
        }
    }

    public final String C(l lVar) {
        String string;
        if (lVar instanceof com.tencent.mm.plugin.appbrand.t8) {
            StringBuilder sb6 = new StringBuilder("Service{appId:");
            com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
            sb6.append(t8Var.getAppId());
            sb6.append(",id:");
            sb6.append(t8Var.hashCode());
            sb6.append('}');
            string = sb6.toString();
        } else if (lVar instanceof com.tencent.mm.plugin.appbrand.page.p5) {
            StringBuilder sb7 = new StringBuilder("Page{appId:");
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) lVar;
            sb7.append(p5Var.getAppId());
            sb7.append(",id:");
            sb7.append(p5Var.getComponentId());
            sb7.append('}');
            string = sb7.toString();
        } else {
            string = "";
        }
        return string + " print:";
    }
}
