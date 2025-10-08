package fv1;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorChangeTextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditorChangeTextView f233827d;

    public q(EditorChangeTextView editorChangeTextView) {
        this.f233827d = editorChangeTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EditorChangeTextView editorChangeTextView = this.f233827d;
        Editable text = editorChangeTextView.f93173o.getText();
        u callback = editorChangeTextView.getCallback();
        if (callback != null) {
            int i16 = editorChangeTextView.f93176r;
            g gVar = (g) callback;
            String string = text != null ? text.toString() : null;
            if (string != null && string.length() > 50) {
                string = string.substring(0, 50);
                kotlin.jvm.internal.o.f(string, "substring(...)");
            }
            CaptureEditorContainer captureEditorContainer = gVar.f233817a;
            vu1.c presenter = captureEditorContainer.getPresenter();
            if (presenter != null) {
                ((av1.v) presenter).j(string, i16, true);
            }
            captureEditorContainer.f93157m.setShow(false);
        }
        editorChangeTextView.f93173o.clearFocus();
        if (editorChangeTextView.getTextChanged()) {
            EmojiCaptureReporter.b(16, editorChangeTextView.getReporter().f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, editorChangeTextView.getReporter().G);
        }
        EmojiCaptureReporter.b(15, editorChangeTextView.getReporter().f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, editorChangeTextView.getReporter().G);
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/editor/EditorChangeTextView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
