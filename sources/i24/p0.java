package i24;

import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public final class p0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoryCommentView f266447a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x14.a f266448b;

    public p0(StoryCommentView storyCommentView, x14.a aVar) {
        this.f266447a = storyCommentView;
        this.f266448b = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws NoSuchAlgorithmException {
        if (z16) {
            StoryCommentView.a(this.f266447a, this.f266448b);
        }
    }
}
