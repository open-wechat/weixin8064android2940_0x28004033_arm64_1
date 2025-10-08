package i24;

import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class w0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoryCommentView f266474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x14.a f266475b;

    public w0(StoryCommentView storyCommentView, x14.a aVar) {
        this.f266474a = storyCommentView;
        this.f266475b = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws NoSuchAlgorithmException {
        if (z16) {
            StoryCommentView.a(this.f266474a, this.f266475b);
        }
    }
}
