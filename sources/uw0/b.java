package uw0;

import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import java.util.Comparator;

/* loaded from: classes13.dex */
public final class b implements Comparator {
    public b(f fVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) obj;
        SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) obj2;
        if (subscribeMsgTmpItem != null && subscribeMsgTmpItem2 != null) {
            int i16 = subscribeMsgTmpItem2.f67700z;
            int i17 = subscribeMsgTmpItem.f67700z;
            if (i17 == 1 && i16 != 1) {
                return 1;
            }
            if (i17 != 1 && i16 == 1) {
                return -1;
            }
        }
        return 0;
    }
}
