package fv1;

import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.TextEditorItemView;

/* loaded from: classes10.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextEditorItemView f233812d;

    public d0(TextEditorItemView textEditorItemView) {
        this.f233812d = textEditorItemView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextEditorItemView textEditorItemView = this.f233812d;
        EditorItemContainer itemContainer = textEditorItemView.getItemContainer();
        if (itemContainer != null) {
            itemContainer.setEditing(textEditorItemView);
        }
    }
}
