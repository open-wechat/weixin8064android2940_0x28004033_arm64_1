package i24;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.view.StoryCommentInputView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentInputView f266412d;

    /* renamed from: e */
    public final /* synthetic */ int f266413e;

    public h0(StoryCommentInputView storyCommentInputView, int i16) {
        this.f266412d = storyCommentInputView;
        this.f266413e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.LayoutManager layoutManager = this.f266412d.f162054o.getLayoutManager();
        kotlin.jvm.internal.o.d(layoutManager);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f266413e));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$scrollToPosition$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        layoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(layoutManager, "com/tencent/mm/plugin/story/ui/view/StoryCommentInputView$scrollToPosition$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
