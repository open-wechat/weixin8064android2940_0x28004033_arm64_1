package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorPanelHolder;

/* loaded from: classes7.dex */
public final class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditorPanelHolder f262205d;

    public k1(EditorPanelHolder editorPanelHolder) {
        this.f262205d = editorPanelHolder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorPanelHolder editorPanelHolder = this.f262205d;
        editorPanelHolder.setVisibility(8);
        editorPanelHolder.f146769m = false;
    }
}
