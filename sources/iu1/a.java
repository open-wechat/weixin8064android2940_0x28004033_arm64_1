package iu1;

import android.view.View;
import com.tencent.mm.plugin.emoji.ui.picker.EmojiMediaPickerUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiMediaPickerUI f272453d;

    public a(EmojiMediaPickerUI emojiMediaPickerUI) {
        this.f272453d = emojiMediaPickerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/picker/EmojiMediaPickerUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        EmojiMediaPickerUI emojiMediaPickerUI = this.f272453d;
        emojiMediaPickerUI.setResult(0);
        emojiMediaPickerUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/picker/EmojiMediaPickerUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
