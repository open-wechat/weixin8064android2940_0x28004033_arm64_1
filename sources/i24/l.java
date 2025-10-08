package i24;

import com.tencent.mm.plugin.story.ui.view.CommentsContainer;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CommentsContainer f266435d;

    public l(CommentsContainer commentsContainer) {
        this.f266435d = commentsContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        di5.a onLoop = this.f266435d.getOnLoop();
        if (onLoop != null) {
            onLoop.invoke();
        }
    }
}
