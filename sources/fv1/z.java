package fv1;

import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;

/* loaded from: classes10.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorItemContainer f233837d;

    public z(EditorItemContainer editorItemContainer) {
        this.f233837d = editorItemContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorItemContainer editorItemContainer = this.f233837d;
        c0 c0Var = editorItemContainer.f93191o;
        if (c0Var != null) {
            kotlin.jvm.internal.o.d(c0Var);
            editorItemContainer.d(c0Var, false);
        }
    }
}
