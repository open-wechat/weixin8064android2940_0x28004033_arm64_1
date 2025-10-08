package ut1;

import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiEditorTextDecorationsContainer f375599d;

    public p(EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer) {
        this.f375599d = emojiEditorTextDecorationsContainer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = EmojiEditorTextDecorationsContainer.f92111s;
        this.f375599d.b(null);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
