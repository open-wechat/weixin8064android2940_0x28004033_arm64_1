package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.el1;
import wq4.ns;

/* loaded from: classes9.dex */
public final class f implements a65.a {

    /* renamed from: a */
    public static final f f381982a = new f();

    @Override // a65.a
    public Object call(Object obj) {
        String string;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        g.f381986c = false;
        StringBuilder sb6 = new StringBuilder("GetCdnIpReq errType:");
        sb6.append(fVar.f66520a);
        sb6.append(", errCode:");
        sb6.append(fVar.f66521b);
        sb6.append(",errMsg:");
        sb6.append(fVar.f66522c);
        sb6.append(',');
        LinkedList<ns> list = ((el1) fVar.f66523d).getList(1);
        if (list == null || list.isEmpty()) {
            string = "[NULL]";
        } else {
            StringBuilder sb7 = new StringBuilder();
            for (ns nsVar : list) {
                sb7.append("[");
                sb7.append(nsVar.getString(0));
                sb7.append(":");
                sb7.append(nsVar.getList(1));
                sb7.append("]");
            }
            string = sb7.toString();
            kotlin.jvm.internal.o.d(string);
        }
        sb6.append(string);
        m2.j("LiveBackUpUtil", sb6.toString(), null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            g gVar = g.f381984a;
            g.f381985b = ((el1) fVar.f66523d).getList(1);
        } else if (fVar.f66521b == -200291) {
            g.f381987d = true;
        }
        return oh5.f0.f319900a;
    }
}
