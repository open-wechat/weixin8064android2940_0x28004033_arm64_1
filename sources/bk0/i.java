package bk0;

import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class i extends e {
    @Override // bk0.e
    public void w(JSONObject data, Object view, j23.i parent) {
        o.g(data, "data");
        o.g(view, "view");
        o.g(parent, "parent");
        super.w(data, view, parent);
        x(view, data, parent);
        y(view, data);
        parent.d(view, parent.b(data), new h(this, view, data));
    }

    public void y(Object view, JSONObject data) {
        o.g(view, "view");
        o.g(data, "data");
    }
}
