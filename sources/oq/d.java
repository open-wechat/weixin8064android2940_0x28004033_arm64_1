package oq;

import android.view.View;
import com.tencent.mm.emojisearch.ui.EmojiSearchEditTextView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiSearchEditTextView f321353d;

    public d(EmojiSearchEditTextView emojiSearchEditTextView) {
        this.f321353d = emojiSearchEditTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emojisearch/ui/EmojiSearchEditTextView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = g.ClearText;
        EmojiSearchEditTextView emojiSearchEditTextView = this.f321353d;
        emojiSearchEditTextView.f61851m = gVar;
        emojiSearchEditTextView.f61847f.setText("");
        emojiSearchEditTextView.f61847f.setHint(emojiSearchEditTextView.f61848g);
        emojiSearchEditTextView.f61846e.setVisibility(8);
        emojiSearchEditTextView.f61851m = g.UserInput;
        emojiSearchEditTextView.getClass();
        ie0.a.h(this, "com/tencent/mm/emojisearch/ui/EmojiSearchEditTextView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
