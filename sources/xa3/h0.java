package xa3;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.n0;
import wq4.f72;
import wq4.k72;
import wq4.lh4;

/* loaded from: classes2.dex */
public abstract class h0 {
    public static final String a(lh4 lh4Var) {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        f72 mvInfo;
        LinkedList list;
        if (lh4Var == null || (finderObject = (FinderObject) lh4Var.getCustom(0)) == null || (objectDesc = finderObject.getObjectDesc()) == null || (mvInfo = objectDesc.getMvInfo()) == null || (list = mvInfo.getList(0)) == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((k72) it.next()).getString(3);
            arrayList.add(Integer.valueOf(((string == null || string.length() == 0) ? 1 : 0) ^ 1));
        }
        return n0.e0(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
