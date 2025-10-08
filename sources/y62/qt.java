package y62;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class qt implements d72.k0 {

    /* renamed from: a */
    public final /* synthetic */ wt f431574a;

    /* renamed from: b */
    public final /* synthetic */ n82.b f431575b;

    public qt(wt wtVar, n82.b bVar) {
        this.f431574a = wtVar;
        this.f431575b = bVar;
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
        wt wtVar = this.f431574a;
        if (z16) {
            Iterator it = ((LinkedHashMap) wtVar.f432098m).entrySet().iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.widget.dk) ((Map.Entry) it.next()).getValue()).dismiss();
            }
        } else {
            Iterator it5 = ((LinkedHashMap) wtVar.f432098m).entrySet().iterator();
            while (it5.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.widget.dk) ((Map.Entry) it5.next()).getValue()).c(this.f431575b);
            }
        }
    }

    @Override // d72.k0
    public void d(boolean z16) {
    }
}
