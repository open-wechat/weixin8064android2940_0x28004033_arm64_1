package ut1;

import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f375568d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f375569e;

    public b0(c0 c0Var, int i16) {
        this.f375568d = c0Var;
        this.f375569e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f375568d;
        int i16 = this.f375569e;
        c0Var.f375575d = i16;
        x xVar = c0Var.f375577f;
        EmojiEditorEditableText emojiEditorEditableText = c0Var.f375572a;
        if (emojiEditorEditableText == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        xVar.a(emojiEditorEditableText, i16);
        c0Var.b();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
