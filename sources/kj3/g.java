package kj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.item.EditorItemContainer;

/* loaded from: classes10.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditorItemContainer f290633d;

    public g(EditorItemContainer editorItemContainer) {
        this.f290633d = editorItemContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorItemContainer editorItemContainer = this.f290633d;
        View view = editorItemContainer.f146894z;
        if (view != null) {
            kotlin.jvm.internal.o.d(view);
            editorItemContainer.i(view, false);
        }
    }
}
