package fv1;

import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorItemContainer f233809d;

    public b0(EditorItemContainer editorItemContainer) {
        this.f233809d = editorItemContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorItemContainer editorItemContainer = this.f233809d;
        editorItemContainer.getValidRect();
        if (editorItemContainer.f93190n.isEmpty()) {
            return;
        }
        Iterator it = editorItemContainer.f93194r.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
