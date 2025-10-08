package y62;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class m9 implements d72.k0 {

    /* renamed from: a */
    public final /* synthetic */ t9 f431244a;

    /* renamed from: b */
    public final /* synthetic */ n82.b f431245b;

    public m9(t9 t9Var, n82.b bVar) {
        this.f431244a = t9Var;
        this.f431245b = bVar;
    }

    @Override // d72.k0
    public List a() {
        return ph5.p0.f327427d;
    }

    @Override // d72.k0
    public List b() {
        return ph5.p0.f327427d;
    }

    @Override // d72.k0
    public void c(boolean z16) {
        t9 t9Var = this.f431244a;
        if (z16) {
            Iterator it = ((LinkedHashMap) t9Var.f431768n).entrySet().iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.widget.dk) ((Map.Entry) it.next()).getValue()).dismiss();
            }
        } else {
            Iterator it5 = ((LinkedHashMap) t9Var.f431768n).entrySet().iterator();
            while (it5.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.widget.dk) ((Map.Entry) it5.next()).getValue()).c(this.f431245b);
            }
        }
    }

    @Override // d72.k0
    public void d(boolean z16) {
    }
}
