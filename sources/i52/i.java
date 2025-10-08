package i52;

import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes2.dex */
public final class i implements y0 {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentShareDialogFragment f267072d;

    public i(FinderCommentShareDialogFragment finderCommentShareDialogFragment) {
        this.f267072d = finderCommentShareDialogFragment;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        this.f267072d.dismiss();
    }
}
