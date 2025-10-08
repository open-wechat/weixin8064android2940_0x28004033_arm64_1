package g32;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a01;

/* loaded from: classes.dex */
public final class v3 extends com.tencent.mm.modelbase.i {
    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ArrayList arrayList;
        a01 resp = (a01) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" resp=");
        LinkedList list = resp.getList(1);
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FinderContact) it.next()).getUsername());
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiGetFinderContact", sb6.toString(), null);
    }
}
