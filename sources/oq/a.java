package oq;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.emojisearch.ui.EmojiSearchEditTextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a implements View.OnKeyListener {
    public a(EmojiSearchEditTextView emojiSearchEditTextView) {
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i16, KeyEvent keyEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emojisearch/ui/EmojiSearchEditTextView$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        keyEvent.getAction();
        ie0.a.i(false, this, "com/tencent/mm/emojisearch/ui/EmojiSearchEditTextView$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return false;
    }
}
