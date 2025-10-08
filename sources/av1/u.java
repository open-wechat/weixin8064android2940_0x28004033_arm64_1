package av1;

import android.view.View;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.TextEditorItemView;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;

/* loaded from: classes10.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f9589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f9590e;

    public u(v vVar, h0 h0Var) {
        this.f9589d = vVar;
        this.f9590e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emojicapture/presenter/EditorPresenter$updateTextWithoutCheck$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f9589d;
        vu1.d dVar = vVar.f9592b;
        h0 h0Var = this.f9590e;
        ((CaptureEditorContainer) dVar).b(true, ((TextEditorItemView) h0Var.f292782d).getText(), ((TextEditorItemView) h0Var.f292782d).getTextColor());
        EmojiCaptureReporter emojiCaptureReporter = vVar.f9595e;
        EmojiCaptureReporter.b(13, emojiCaptureReporter.f93041d, 0L, 0L, 0L, 0L, 0L, 0, 0, emojiCaptureReporter.G);
        ie0.a.h(this, "com/tencent/mm/plugin/emojicapture/presenter/EditorPresenter$updateTextWithoutCheck$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
