package kj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.item.EditorItemContainer;

/* loaded from: classes10.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorItemContainer f290634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f290635e;

    public h(EditorItemContainer editorItemContainer, View view) {
        this.f290634d = editorItemContainer;
        this.f290635e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorItemContainer editorItemContainer = this.f290634d;
        editorItemContainer.f146882n.removeView(editorItemContainer.f146891w);
        di5.l itemChangeListener = editorItemContainer.getItemChangeListener();
        if (itemChangeListener != null) {
            itemChangeListener.invoke(editorItemContainer.f146891w);
        }
        editorItemContainer.f146891w = null;
        editorItemContainer.f146894z = null;
        View view = this.f290635e;
        if (view instanceof z) {
            editorItemContainer.setLocationView(null);
        } else if (view instanceof v) {
            editorItemContainer.setLyricsView(null);
        } else if (view instanceof c0) {
            editorItemContainer.setTipItemView(null);
        }
    }
}
