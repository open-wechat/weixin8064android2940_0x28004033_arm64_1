package ut1;

import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorTextDecorationsContainer f375615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f375616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorEditableText f375617f;

    public s(EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer, t tVar, EmojiEditorEditableText emojiEditorEditableText) {
        this.f375615d = emojiEditorTextDecorationsContainer;
        this.f375616e = tVar;
        this.f375617f = emojiEditorEditableText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$attach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = this.f375615d;
        if (emojiEditorTextDecorationsContainer.isEnabled()) {
            di5.l onUpdateText = emojiEditorTextDecorationsContainer.getOnUpdateText();
            if (onUpdateText != null) {
                onUpdateText.invoke(this.f375616e);
            }
            emojiEditorTextDecorationsContainer.removeView(this.f375617f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextDecorationsContainer$attach$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
