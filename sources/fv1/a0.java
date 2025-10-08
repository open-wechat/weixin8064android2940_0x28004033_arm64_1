package fv1;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;

/* loaded from: classes10.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorItemContainer f233807d;

    public a0(EditorItemContainer editorItemContainer) {
        this.f233807d = editorItemContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorItemContainer editorItemContainer = this.f233807d;
        c0 c0Var = editorItemContainer.f93193q;
        if (c0Var != null) {
            kotlin.jvm.internal.o.d(c0Var);
            if (!c0Var.l()) {
                ViewGroup viewGroup = editorItemContainer.f93186g;
                Object obj = editorItemContainer.f93193q;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type android.view.View");
                viewGroup.removeView((View) obj);
            }
        }
        editorItemContainer.f93193q = null;
        editorItemContainer.f93191o = null;
    }
}
