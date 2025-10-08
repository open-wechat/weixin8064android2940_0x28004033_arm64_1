package ry4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;
import nt0.kc;

/* loaded from: classes7.dex */
public class b extends kv0.c {

    /* renamed from: l, reason: collision with root package name */
    public int f350828l;

    /* renamed from: m, reason: collision with root package name */
    public String f350829m;

    /* renamed from: n, reason: collision with root package name */
    public long f350830n;

    /* renamed from: o, reason: collision with root package name */
    public String f350831o;

    public b(Map map, i8 i8Var) {
        super(map, i8Var);
        this.f350830n = 0L;
    }

    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null) {
            m2.e("MicroMsg.InvokeMessageNewXmlMsg", "[parseXml] values == null ", null);
            return false;
        }
        if (map.containsKey(".sysmsg.invokeMessage.preContent")) {
            i8 i8Var = this.f294189b;
            if (i8Var == null || i8Var.getType() == 10002) {
                this.f350829m = (String) map.get(".sysmsg.invokeMessage.preContent");
            } else {
                this.f350829m = i8Var.j();
            }
        }
        if (map.containsKey(".sysmsg.invokeMessage.msgSource")) {
            this.f350831o = (String) map.get(".sysmsg.invokeMessage.msgSource");
        }
        if (map.containsKey(".sysmsg.invokeMessage.timestamp")) {
            this.f350830n = x8.E1((String) map.get(".sysmsg.invokeMessage.timestamp"));
        }
        if (map.containsKey(".sysmsg.invokeMessage.type")) {
            this.f350828l = x8.D1((String) map.get(".sysmsg.invokeMessage.type"), 0);
        }
        StringBuilder sb6 = new StringBuilder();
        int length = 0;
        for (String str : map.keySet()) {
            if (str.startsWith(".sysmsg.invokeMessage.text")) {
                if (sb6.length() > 0) {
                    sb6.insert(0, (String) map.get(str));
                } else {
                    sb6.append((String) map.get(str));
                }
            } else if (str.startsWith(".sysmsg.invokeMessage.link.text") && !x8.K0((String) map.get(str))) {
                String str2 = (String) map.get(str);
                sb6.append(str2);
                this.f294194g.add(str2);
                length = str2.length();
            }
        }
        this.f294195h.addFirst(Integer.valueOf(sb6.length() - length));
        this.f294196i.add(Integer.valueOf(sb6.length()));
        this.f294190c = sb6.toString();
        if (kc.c() - this.f350830n < 300000 || x8.K0(this.f350829m)) {
            return true;
        }
        ot4.d.b(new a(this), "[checkExpired]");
        return true;
    }
}
