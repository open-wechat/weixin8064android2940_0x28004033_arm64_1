package f05;

import com.tencent.mm.ui.MMFragmentActivity;
import d05.g;
import d05.z;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import v55.i0;

/* loaded from: classes9.dex */
public interface b extends g, i0 {
    default void U(MMFragmentActivity activity) {
        o.g(activity, "activity");
        a aVar = (a) z.f207384a.a(activity).a(a.class);
        aVar.getClass();
        String tag = getTag();
        HashMap map = aVar.f224944d;
        if (map.containsKey(tag)) {
            LinkedList linkedList = (LinkedList) map.get(getTag());
            if (linkedList != null) {
                linkedList.add(this);
                return;
            }
            return;
        }
        String tag2 = getTag();
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(this);
        map.put(tag2, linkedList2);
    }

    default void y4(MMFragmentActivity activity) {
        o.g(activity, "activity");
        a aVar = (a) z.f207384a.a(activity).a(a.class);
        aVar.getClass();
        String tag = getTag();
        HashMap map = aVar.f224944d;
        LinkedList linkedList = (LinkedList) map.get(tag);
        if (linkedList != null) {
            linkedList.remove(this);
            if (linkedList.isEmpty()) {
                map.remove(getTag());
            }
        }
    }
}
