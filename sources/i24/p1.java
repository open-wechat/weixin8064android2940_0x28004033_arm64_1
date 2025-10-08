package i24;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgListView f266449d;

    /* renamed from: e */
    public final /* synthetic */ List f266450e;

    public p1(StoryMsgListView storyMsgListView, List list) {
        this.f266449d = storyMsgListView;
        this.f266450e = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.LayoutManager layoutManager = this.f266449d.f162113d.getLayoutManager();
        if (layoutManager != null) {
            int size = this.f266450e.size() - 1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(size));
            Collections.reverse(arrayList);
            ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryMsgListView$updateMsgList$1$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(layoutManager, "com/tencent/mm/plugin/story/ui/view/StoryMsgListView$updateMsgList$1$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
    }
}
