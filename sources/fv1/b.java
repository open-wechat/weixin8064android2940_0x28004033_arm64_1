package fv1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureEditorContainer f233808d;

    public b(CaptureEditorContainer captureEditorContainer) {
        this.f233808d = captureEditorContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CaptureEditorContainer captureEditorContainer = this.f233808d;
        EmojiCaptureReporter emojiCaptureReporter = captureEditorContainer.f93153f;
        if (emojiCaptureReporter == null) {
            kotlin.jvm.internal.o.o("reporter");
            throw null;
        }
        long j16 = emojiCaptureReporter.f93041d;
        if (emojiCaptureReporter == null) {
            kotlin.jvm.internal.o.o("reporter");
            throw null;
        }
        EmojiCaptureReporter.b(11, j16, 0L, 0L, 0L, 0L, 0L, 0, 0, emojiCaptureReporter.G);
        View view2 = captureEditorContainer.f93160p;
        vu1.c presenter = captureEditorContainer.getPresenter();
        boolean z16 = false;
        if (presenter != null) {
            av1.v vVar = (av1.v) presenter;
            m2.j("MicroMsg.EditorPresenter", "speedUp " + vVar.f9600j, null);
            vu1.d dVar = vVar.f9592b;
            EmojiVideoPlayTextureView f93155h = dVar.getF93155h();
            if (kotlin.jvm.internal.o.a(f93155h != null ? Float.valueOf(f93155h.getPlayRate()) : null, 1.0f)) {
                EmojiVideoPlayTextureView f93155h2 = dVar.getF93155h();
                if (f93155h2 != null) {
                    f93155h2.setPlayRate(2.0f);
                }
                vVar.f9600j = true;
                z16 = true;
            } else {
                EmojiVideoPlayTextureView f93155h3 = dVar.getF93155h();
                if (f93155h3 != null) {
                    f93155h3.setPlayRate(1.0f);
                }
                vVar.f9600j = false;
            }
        }
        view2.setSelected(z16);
        captureEditorContainer.f93163s.setImageDrawable(captureEditorContainer.f93160p.isSelected() ? captureEditorContainer.f93168x : captureEditorContainer.f93169y);
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/ui/editor/CaptureEditorContainer$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
