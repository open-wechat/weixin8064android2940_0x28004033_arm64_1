package ol1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Queue;

/* loaded from: classes7.dex */
public class b implements dv0.w {
    public b(c cVar) {
    }

    public String toString() {
        return "BaseBypSyncHandler";
    }

    @Override // dv0.w
    public boolean v(Queue queue) {
        m2.j("BaseBypSyncHandler", "RUN... %s", Integer.valueOf(queue.size()));
        return false;
    }
}
