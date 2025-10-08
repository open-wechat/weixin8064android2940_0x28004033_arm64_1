package fv1;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.EmojiEditorItemView;

/* loaded from: classes10.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorItemContainer f233834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f233835e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Matrix f233836f;

    public y(EditorItemContainer editorItemContainer, c0 c0Var, Matrix matrix) {
        this.f233834d = editorItemContainer;
        this.f233835e = c0Var;
        this.f233836f = matrix;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        EditorItemContainer editorItemContainer = this.f233834d;
        ViewGroup viewGroup = editorItemContainer.f93186g;
        c0 c0Var = this.f233835e;
        kotlin.jvm.internal.o.e(c0Var, "null cannot be cast to non-null type android.view.View");
        viewGroup.addView((View) c0Var, layoutParams);
        c0Var.b(editorItemContainer.getValidRect(), editorItemContainer.getContext().getResources().getDimension(R.dimen.f37168vc));
        editorItemContainer.setEditing(c0Var);
        editorItemContainer.f93186g.bringChildToFront(editorItemContainer.getTextItem());
        Matrix m16 = this.f233836f;
        if (m16 == null || !(c0Var instanceof EmojiEditorItemView)) {
            return;
        }
        EmojiEditorItemView emojiEditorItemView = (EmojiEditorItemView) c0Var;
        emojiEditorItemView.getClass();
        kotlin.jvm.internal.o.g(m16, "m");
        ((av1.i) emojiEditorItemView.f93198r).f9556b.f270595g.set(m16);
    }
}
