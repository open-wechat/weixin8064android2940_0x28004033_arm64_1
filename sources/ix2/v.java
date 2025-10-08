package ix2;

import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import java.util.Comparator;

/* loaded from: classes3.dex */
public class v implements Comparator {
    public v(GroupSolitatireEditUI groupSolitatireEditUI) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        if (num.intValue() < num2.intValue()) {
            return 1;
        }
        return num == num2 ? 0 : -1;
    }
}
