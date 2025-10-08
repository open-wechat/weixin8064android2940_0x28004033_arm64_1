package lf;

import com.tencent.mm.plugin.appbrand.extendplugin.h;
import uc.f;

/* loaded from: classes8.dex */
public interface c extends uc.b {
    static c getInstance() {
        c cVar = (c) f.a(c.class);
        if (cVar != null) {
            return cVar;
        }
        if (h.f73614d == null) {
            h.f73614d = new h();
        }
        return h.f73614d;
    }

    b M5(String str);
}
