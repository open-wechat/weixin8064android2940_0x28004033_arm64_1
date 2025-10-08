package ut1;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f375631d;

    public z(c0 c0Var) {
        this.f375631d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Rect rect;
        Rect rect2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f375631d;
        EmojiEditorEditableText emojiEditorEditableText = c0Var.f375572a;
        if (emojiEditorEditableText == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        int i16 = 0;
        if (!(String.valueOf(emojiEditorEditableText.getText()).length() > 0)) {
            di5.l lVar = c0Var.f375579h;
            if (lVar != null) {
                lVar.invoke(null);
            }
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        t tVar = c0Var.f375578g;
        int i17 = (tVar == null || (rect2 = tVar.f375621d) == null) ? 0 : rect2.left;
        if (tVar != null && (rect = tVar.f375621d) != null) {
            i16 = rect.top;
        }
        EmojiEditorEditableText emojiEditorEditableText2 = c0Var.f375572a;
        if (emojiEditorEditableText2 == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        String strValueOf = String.valueOf(emojiEditorEditableText2.getText());
        x xVar = c0Var.f375577f;
        EmojiEditorEditableText emojiEditorEditableText3 = c0Var.f375572a;
        if (emojiEditorEditableText3 == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        int width = emojiEditorEditableText3.getWidth() + i17;
        EmojiEditorEditableText emojiEditorEditableText4 = c0Var.f375572a;
        if (emojiEditorEditableText4 == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        t tVar2 = new t(strValueOf, xVar, c0Var.f375575d, new Rect(i17, i16, width, emojiEditorEditableText4.getHeight() + i16), 0.0f, null, 0.0f, 0.0f, false, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
        t tVar3 = c0Var.f375578g;
        if (tVar3 != null) {
            tVar2.f375625h = tVar3.f375625h;
            tVar2.f375624g = tVar3.f375624g;
            tVar2.f375626i = tVar3.f375626i;
        }
        di5.l lVar2 = c0Var.f375579h;
        if (lVar2 != null) {
            lVar2.invoke(tVar2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
