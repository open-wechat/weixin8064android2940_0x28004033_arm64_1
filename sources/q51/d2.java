package q51;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class d2 extends b {
    public static final int CTRL_INDEX = 200;
    public static final String NAME = "translateMapMarker";

    /* renamed from: g */
    public final List f333134g = new ArrayList();

    /* renamed from: h */
    public final AtomicBoolean f333135h = new AtomicBoolean(false);

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        ((ArrayList) this.f333134g).add(new b2(this, lVar, jSONObject, i16));
        F();
    }

    public final synchronized void F() {
        if (this.f333135h.get()) {
            return;
        }
        if (((ArrayList) this.f333134g).size() == 0) {
            return;
        }
        Runnable runnable = (Runnable) ((ArrayList) this.f333134g).remove(0);
        if (runnable != null) {
            zc1.k0.a().postToWorker(runnable);
        }
    }

    public final void G(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, boolean z16) {
        C(lVar, i16, o(str), str.equals("ok"), z16);
        this.f333135h.set(false);
        F();
    }
}
