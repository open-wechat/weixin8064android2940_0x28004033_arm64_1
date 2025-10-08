package ky2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import io.flutter.embedding.android.KeyboardMap;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import rg0.j1;
import wq4.mr4;

/* loaded from: classes9.dex */
public class q extends mg5.a {
    @Override // mg5.a, mg5.b
    public boolean a() {
        return super.a();
    }

    @Override // mg5.a, mg5.b
    public void b(Map map) {
        hy2.q.d(2);
        String str = vj0.a.f383350j;
        String strA = vj0.a.a();
        LinkedList linkedList = new LinkedList();
        for (String str2 : map.keySet()) {
            mr4 mr4Var = new mr4();
            mr4Var.f405113d = str2;
            mr4Var.f405114e = (String) map.get(str2);
            linkedList.add(mr4Var);
        }
        iy2.f.a(linkedList);
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            mr4 mr4Var2 = (mr4) it.next();
            sb6.append(mr4Var2.f405113d);
            sb6.append(":");
            sb6.append(mr4Var2.f405114e);
            sb6.append("\n");
        }
        m2.j("Tinker.TinkerPatchRequestCallback", "checkAvailableUpdate BaseID:%s PatchID:%s config:%s", str, strA, sb6.toString());
        j1.d().g(new iy2.e(str, strA, linkedList, true));
    }

    @Override // mg5.a, mg5.b
    public void c() {
        kg5.b.e().d("uin", String.valueOf(rg0.m.i() & KeyboardMap.kValueMask)).d("network", String.valueOf(w4.y(a3.f181960a) ? 3 : 2)).d("flavor-version", String.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wechat_flavor_version, 0)));
        List<hj1.a> listDa = ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).da();
        if (listDa != null) {
            for (hj1.a aVar : listDa) {
                kg5.b.e().d(Integer.toHexString(aVar.field_key), String.valueOf(aVar.field_dau));
            }
        }
    }
}
