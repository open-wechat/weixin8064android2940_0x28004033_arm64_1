package qr0;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public final class g implements r {

    /* renamed from: a */
    public final /* synthetic */ BaseTimelineView f339194a;

    /* renamed from: b */
    public final /* synthetic */ mq0.h f339195b;

    public g(BaseTimelineView baseTimelineView, mq0.h hVar) {
        this.f339194a = baseTimelineView;
        this.f339195b = hVar;
    }

    public void a(int i16, int i17, boolean z16) {
        LinearLayoutManager layoutManager = this.f339194a.getLayoutManager();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView$init$scrollHelper$1", "scrollToPositionWithOffset", "(IIZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        layoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(layoutManager, "com/tencent/mm/mj_publisher/finder/widgets/timelineview/BaseTimelineView$init$scrollHelper$1", "scrollToPositionWithOffset", "(IIZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
    }
}
