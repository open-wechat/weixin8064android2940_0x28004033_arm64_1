package fv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233810d;

    public c(CaptureEditorContainer captureEditorContainer) {
        this.f233810d = captureEditorContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CaptureEditorContainer captureEditorContainer = this.f233810d;
        EmojiCaptureReporter emojiCaptureReporter = captureEditorContainer.f93153f;
        if (emojiCaptureReporter == null) {
            kotlin.jvm.internal.o.o("reporter");
            throw null;
        }
        EmojiCaptureReporter.b(12, emojiCaptureReporter.f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, emojiCaptureReporter.G);
        captureEditorContainer.a(!(captureEditorContainer.f93165u.getVisibility() == 0));
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
