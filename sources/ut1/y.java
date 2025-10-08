package ut1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f375630d;

    public y(c0 c0Var) {
        this.f375630d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f375630d;
        List list = c0Var.f375576e;
        c0Var.f375577f = (x) list.get((list.indexOf(c0Var.f375577f) + 1) % c0Var.f375576e.size());
        ImageView imageView = c0Var.f375574c;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("switcherButton");
            throw null;
        }
        imageView.setImageResource(c0Var.f375577f.b());
        x xVar = c0Var.f375577f;
        EmojiEditorEditableText emojiEditorEditableText = c0Var.f375572a;
        if (emojiEditorEditableText == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        xVar.a(emojiEditorEditableText, c0Var.f375575d);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
