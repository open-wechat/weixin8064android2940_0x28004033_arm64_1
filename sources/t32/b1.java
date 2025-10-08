package t32;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public c1 f360400d = c1.f360406g;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f360401e;

    public b1(r1 r1Var) {
        this.f360401e = r1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (rg0.j1.a()) {
            r1 r1Var = this.f360401e;
            r1Var.f360511j = false;
            m2.j("Finder.GlobalPushNewXmlConsumer", "[pendingTask] dispatch delay task. size=" + r1Var.f360506e.size(), null);
            LinkedList<z0> linkedList = new LinkedList(r1Var.f360506e);
            r1Var.f360506e.clear();
            u1.f360527a.a(1);
            r1Var.getClass();
            ArrayList<z0> arrayList = new ArrayList();
            for (z0 z0Var : linkedList) {
                String str2 = (String) z0Var.f360546b.get(".sysmsg.content.task_id");
                if (str2 == null) {
                    str2 = "";
                }
                Map map = z0Var.f360546b;
                int iD1 = x8.D1((String) map.get(".sysmsg.content.action_type"), 0);
                if (iD1 == 3) {
                    ph5.h0.A(arrayList, new p1(str2));
                    arrayList.add(z0Var);
                } else if (iD1 == 2) {
                    boolean zA = ph5.h0.A(arrayList, new q1(str2));
                    z0 z0Var2 = new z0(z0Var.f360545a, new HashMap(map), z0Var.f360547c, z0Var.f360548d);
                    if (zA) {
                        z0Var2.f360546b.put(".sysmsg.content.action_type", String.valueOf(1));
                        arrayList.add(z0Var2);
                    }
                    arrayList.add(z0Var);
                } else if (iD1 == 1) {
                    arrayList.add(z0Var);
                }
            }
            for (z0 z0Var3 : arrayList) {
                c1 c1Var = this.f360400d;
                if (c1Var == c1.f360404e && z0Var3.f360548d == 1) {
                    str = "1";
                } else {
                    c1 c1Var2 = c1.f360405f;
                    str = (c1Var == c1Var2 && z0Var3.f360548d == 1) ? "2" : (c1Var == c1.f360403d && z0Var3.f360548d == 1) ? "3" : (c1Var == c1Var2 && z0Var3.f360548d == 2) ? "5" : "0";
                }
                r1Var.k(z0Var3.f360545a, z0Var3.f360546b, z0Var3.f360547c, str);
            }
        }
    }
}
