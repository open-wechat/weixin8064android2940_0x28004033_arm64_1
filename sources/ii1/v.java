package ii1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f270237d;

    public v(z zVar) {
        this.f270237d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f270237d;
        ContentFloatBallView contentFloatBallView = zVar.f270243f;
        if (contentFloatBallView != null && contentFloatBallView.A) {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView = zVar.f270241d;
            if (contentFloatBallRecyclerView != null) {
                int size = zVar.f270246i.size() - 1;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(size));
                Collections.reverse(arrayList);
                ie0.a.d(contentFloatBallRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2$onFloatBallInfoChanged$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                contentFloatBallRecyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(contentFloatBallRecyclerView, "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2$onFloatBallInfoChanged$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        } else {
            ContentFloatBallRecyclerView contentFloatBallRecyclerView2 = zVar.f270241d;
            if (contentFloatBallRecyclerView2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(contentFloatBallRecyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2$onFloatBallInfoChanged$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                contentFloatBallRecyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(contentFloatBallRecyclerView2, "com/tencent/mm/plugin/ball/ui/floatball/FloatBallRecyclerViewHelperV2$onFloatBallInfoChanged$3", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        z.c(zVar);
    }
}
