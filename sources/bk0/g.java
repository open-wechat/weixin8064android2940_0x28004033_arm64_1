package bk0;

import kotlin.jvm.internal.o;
import l23.r;
import l23.s;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class g extends e {
    @Override // bk0.e
    public void w(JSONObject data, Object view, j23.i parent) {
        r rVar;
        o.g(data, "data");
        o.g(view, "view");
        o.g(parent, "parent");
        super.w(data, view, parent);
        s sVar = (s) this.f295323a;
        if (sVar != null && (rVar = sVar.f295352d) != null) {
            rVar.b(u(data));
        }
        y(view, data);
        parent.a(view, new f(this));
    }

    public void y(Object view, JSONObject data) {
        o.g(view, "view");
        o.g(data, "data");
    }
}
