package to2;

import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class r1 {
    public r1(kotlin.jvm.internal.i iVar) {
    }

    public final String a(kr item) {
        kotlin.jvm.internal.o.g(item, "item");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(item.f101352d.getLong(0));
        sb6.append('_');
        LinkedList list = item.f101352d.getList(4);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        FinderObject finderObject = (FinderObject) ph5.n0.X(list);
        sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        sb6.append('_');
        LinkedList list2 = item.f101352d.getList(4);
        kotlin.jvm.internal.o.f(list2, "getObject(...)");
        FinderObject finderObject2 = (FinderObject) ph5.n0.i0(list2);
        sb6.append(finderObject2 != null ? Long.valueOf(finderObject2.getId()) : null);
        return sb6.toString();
    }
}
