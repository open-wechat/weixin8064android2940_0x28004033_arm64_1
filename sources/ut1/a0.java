package ut1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f375566d;

    public a0(c0 c0Var) {
        this.f375566d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f375566d;
        di5.l lVar = c0Var.f375579h;
        if (lVar != null) {
            lVar.invoke(c0Var.f375578g);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/editor/widgets/EmojiEditorTextInputViewController$setup$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
