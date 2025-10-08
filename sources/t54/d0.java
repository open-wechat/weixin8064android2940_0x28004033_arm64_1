package t54;

import com.tencent.mm.sdk.platformtools.m2;
import e64.n1;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String statusId) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        m2.j("MicroMsg.TopicSelfItemHelper", "deleteHistoryCardWithStatusId >> ".concat(statusId), null);
        int size = e0.f361623f.size();
        for (int i16 = 0; i16 < size; i16++) {
            LinkedList linkedList = e0.f361623f;
            if (kotlin.jvm.internal.o.b(((n1) linkedList.get(i16)).f219249d, statusId)) {
                linkedList.remove(i16);
                return;
            }
        }
    }
}
