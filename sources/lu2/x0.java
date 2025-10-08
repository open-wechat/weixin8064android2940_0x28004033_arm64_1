package lu2;

import java.util.Map;

/* loaded from: classes9.dex */
public class x0 implements du2.f {

    /* renamed from: a */
    public final /* synthetic */ x f300735a;

    public x0(x xVar) {
        this.f300735a = xVar;
    }

    @Override // du2.f
    public void a(Map map) {
        if (map != null) {
            x xVar = this.f300735a;
            if (map.containsKey(xVar.f300713m.from_username)) {
                du2.h hVar = (du2.h) map.get(xVar.f300713m.from_username);
                xVar.M = hVar;
                xVar.f300719s.post(new w0(this, hVar));
            }
        }
    }
}
