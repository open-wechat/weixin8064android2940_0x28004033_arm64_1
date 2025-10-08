package i24;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgListView f266446d;

    public o1(StoryMsgListView storyMsgListView) {
        this.f266446d = storyMsgListView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.LayoutManager layoutManager;
        StoryMsgListView storyMsgListView = this.f266446d;
        androidx.recyclerview.widget.c2 adapter = storyMsgListView.f162113d.getAdapter();
        if (adapter == null || (layoutManager = storyMsgListView.f162113d.getLayoutManager()) == null) {
            return;
        }
        int itemCount = adapter.getItemCount() - 1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(itemCount));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryMsgListView$setup$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(layoutManager, "com/tencent/mm/plugin/story/ui/view/StoryMsgListView$setup$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
