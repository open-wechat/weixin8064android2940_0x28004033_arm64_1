package j42;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class d0 {
    public static final void a(List list, String tag) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        list.size();
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            FinderItem finderItem = (FinderItem) it.next();
            Integer numValueOf = Integer.valueOf(finderItem.getCreateTime());
            StringBuilder sb6 = new StringBuilder("#");
            sb6.append(i16);
            sb6.append(" print item id:");
            sb6.append(finderItem.getId());
            sb6.append(" rowid:");
            sb6.append(finderItem.getLocalId());
            sb6.append(" time: ");
            sb6.append(numValueOf);
            sb6.append(" sourceFlag:");
            sb6.append(finderItem.field_sourceFlag);
            sb6.append(" username:");
            FinderObject finderObject = finderItem.getFinderObject();
            sb6.append(finderObject != null ? finderObject.getUsername() : null);
            m2.j("Finder.FinderLogEx", sb6.toString(), null);
            i16++;
        }
    }
}
