package qw4;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.f83;

/* loaded from: classes.dex */
public class b0 implements h3 {
    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        LinkedList linkedList;
        m2.j("MicroMsg.AppBrandServiceHelper", "callback, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        f83 f83Var = (f83) oVar.f66621b.f66604a;
        if (i16 != 0 || i17 != 0 || f83Var == null || (linkedList = f83Var.f398864d) == null) {
            return 0;
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb6.append(((String) it.next()) + "|");
        }
        linkedList.size();
        j1.u().d().x(y2.APPBRAND_BLOCK_QRCODE_PREFIX_STRING_SYNC, sb6.toString());
        return 0;
    }
}
