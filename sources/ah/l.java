package ah;

import dh.t0;
import java.util.Map;
import yg.n3;
import yg.o2;

/* loaded from: classes11.dex */
public class l implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f3232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f3233b;

    public l(n nVar, o2 o2Var, Map map) {
        this.f3232a = o2Var;
        this.f3233b = map;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        o2 o2Var2 = this.f3232a;
        if (((bh.g) o2Var2.f436476c).f15822f.containsKey("power-mobile-statByte")) {
            Object obj2 = ((bh.g) o2Var2.f436476c).f15822f.get("power-mobile-statByte");
            if (obj2 instanceof Double) {
                f4.d dVar = new f4.d("mAh", Double.valueOf(((Double) obj2).doubleValue()));
                Map map = this.f3233b;
                map.put(" - mobile-PowerBytes", dVar);
                map.put("   - mobile-RxBytes", new f4.d("byte", Double.valueOf(((Long) ((n3) o2Var.f436476c).f436464h.f436542a).longValue())));
                map.put("   - mobile-TxBytes", new f4.d("byte", Double.valueOf(((Long) ((n3) o2Var.f436476c).f436465i.f436542a).longValue())));
            }
        }
    }
}
