package pu1;

import com.tencent.mm.plugin.emoji.ui.v3.widget.preview.PreviewRelativeEmotionRecyclerView;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PreviewRelativeEmotionRecyclerView f330725d;

    public a(PreviewRelativeEmotionRecyclerView previewRelativeEmotionRecyclerView) {
        this.f330725d = previewRelativeEmotionRecyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreviewRelativeEmotionRecyclerView previewRelativeEmotionRecyclerView = this.f330725d;
        if (previewRelativeEmotionRecyclerView.W1) {
            return;
        }
        previewRelativeEmotionRecyclerView.getAdapter();
    }
}
