package p60;

import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import java.util.HashMap;
import java.util.LinkedList;
import ox0.h2;
import ox0.i2;

/* loaded from: classes4.dex */
public class h0 implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        i2 i2Var = (i2) ((mx0.b0) bv4.n0.c(mx0.b0.class));
        i2Var.getClass();
        if (n1Var.getType() == 453 && i16 == 0 && i17 == 0) {
            ox0.z zVar = (ox0.z) n1Var;
            HashMap map = i2Var.f322897d;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(zVar.f322997f);
            String str2 = zVar.f322998g;
            sb6.append(str2);
            int i18 = zVar.f323000i;
            sb6.append(i18);
            h2 h2Var = (h2) map.get(sb6.toString());
            if (h2Var != null) {
                LinkedList linkedList = h2Var.f322890b;
                linkedList.clear();
                LinkedList linkedList2 = h2Var.f322889a;
                boolean zIsEmpty = linkedList2.isEmpty();
                String str3 = zVar.f322997f;
                if (!zIsEmpty) {
                    while (linkedList.size() < 10 && !linkedList2.isEmpty()) {
                        linkedList.add((String) linkedList2.removeFirst());
                    }
                    rg0.j1.n().f345592b.g(new ox0.z(str3, str2, linkedList, i18));
                    return;
                }
                map.remove(str3 + str2 + i18);
            }
        }
    }
}
