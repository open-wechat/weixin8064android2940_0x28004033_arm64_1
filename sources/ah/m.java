package ah;

import dh.t0;
import java.util.Map;
import yg.d3;
import yg.n3;
import yg.o2;

/* loaded from: classes11.dex */
public class m implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o2 f3234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f3235b;

    public m(n nVar, o2 o2Var, Map map) {
        this.f3234a = o2Var;
        this.f3235b = map;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        o2 o2Var = (o2) obj;
        o2 o2Var2 = this.f3234a;
        boolean zContainsKey = ((bh.g) o2Var2.f436476c).f15822f.containsKey("power-wifi-statByte");
        d3 d3Var = o2Var2.f436476c;
        Map map = this.f3235b;
        if (zContainsKey) {
            Object obj2 = ((bh.g) d3Var).f15822f.get("power-wifi-statByte");
            if (obj2 instanceof Double) {
                map.put(" - wifi-PowerBytes", new f4.d("mAh", Double.valueOf(((Double) obj2).doubleValue())));
                map.put("   - wifi-RxBytes", new f4.d("byte", Double.valueOf(((Long) ((n3) o2Var.f436476c).f436460d.f436542a).longValue())));
                map.put("   - wifi-TxBytes", new f4.d("byte", Double.valueOf(((Long) ((n3) o2Var.f436476c).f436461e.f436542a).longValue())));
            }
        }
        if (((bh.g) d3Var).f15822f.containsKey("power-wifi-statPacket")) {
            Object obj3 = ((bh.g) d3Var).f15822f.get("power-wifi-statPacket");
            if (obj3 instanceof Double) {
                map.put(" - wifi-PowerPackets", new f4.d("mAh", Double.valueOf(((Double) obj3).doubleValue())));
                map.put("   - wifi-RxPackets", new f4.d("packet", Double.valueOf(((Long) ((n3) o2Var.f436476c).f436462f.f436542a).longValue())));
                map.put("   - wifi-TxPackets", new f4.d("packet", Double.valueOf(((Long) ((n3) o2Var.f436476c).f436463g.f436542a).longValue())));
            }
        }
    }
}
