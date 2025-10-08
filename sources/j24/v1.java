package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryVideoView f276434d;

    public v1(StoryVideoView storyVideoView) {
        this.f276434d = storyVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = StoryVideoView.T1;
        StoryVideoView storyVideoView = this.f276434d;
        m2.j(storyVideoView.f179440e, "onTextureUpdate", null);
        if (storyVideoView.f179449q == null) {
            return;
        }
        storyVideoView.A();
        Object obj = storyVideoView.f179449q;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.View");
        View view = (View) obj;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView$playLocalVideo$1$onPrepared$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/story/ui/view/gallery/StoryVideoView$playLocalVideo$1$onPrepared$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
