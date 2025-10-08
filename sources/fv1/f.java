package fv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233815d;

    public f(CaptureEditorContainer captureEditorContainer) {
        this.f233815d = captureEditorContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CaptureEditorContainer captureEditorContainer = this.f233815d;
        if (captureEditorContainer.f93165u.getVisibility() == 0) {
            captureEditorContainer.a(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
