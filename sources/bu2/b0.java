package bu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.af0;
import wq4.yd;

/* loaded from: classes9.dex */
public class b0 implements u0 {

    /* renamed from: d */
    public final /* synthetic */ d0 f18023d;

    public b0(d0 d0Var) {
        this.f18023d = d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        yd ydVarL;
        int type = n1Var.getType();
        boolean z16 = x8.f182599a;
        if ((type == 697) && (n1Var instanceof du1.b)) {
            du1.b bVar = (du1.b) n1Var;
            if (i16 == 0 && i17 == 0 && (ydVarL = ((du1.h) bVar).L()) != null) {
                LinkedList linkedList = ydVarL.f415114g;
                if (x8.L0(linkedList)) {
                    return;
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    String str2 = ((af0) it.next()).f394713d;
                    d0 d0Var = this.f18023d;
                    d0Var.getClass();
                    if (!x8.K0(str2)) {
                        List list = (List) ((HashMap) d0Var.f18030a).get(str2);
                        if (x8.L0(list)) {
                            continue;
                        } else {
                            Iterator it5 = list.iterator();
                            if (it5.hasNext()) {
                                s.e.a(it5.next());
                                throw null;
                            }
                        }
                    }
                }
            }
        }
    }
}
