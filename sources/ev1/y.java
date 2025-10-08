package ev1;

import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorStickerView f224202d;

    public y(EditorStickerView editorStickerView) {
        this.f224202d = editorStickerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorStickerView.a(this.f224202d);
    }
}
