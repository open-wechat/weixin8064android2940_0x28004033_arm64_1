package oq;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.emojisearch.ui.EmojiSearchEditTextView;

/* loaded from: classes13.dex */
public class b implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EmojiSearchEditTextView f321351d;

    public b(EmojiSearchEditTextView emojiSearchEditTextView) {
        this.f321351d = emojiSearchEditTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        EmojiSearchEditTextView emojiSearchEditTextView = this.f321351d;
        String totalQuery = emojiSearchEditTextView.getTotalQuery();
        String str = emojiSearchEditTextView.f61850i;
        if (totalQuery == str || totalQuery.equals(str)) {
            return;
        }
        emojiSearchEditTextView.f61850i = totalQuery;
        if (totalQuery.length() > 0) {
            emojiSearchEditTextView.f61846e.setVisibility(0);
        } else {
            emojiSearchEditTextView.f61846e.setVisibility(8);
        }
        if (emojiSearchEditTextView.getInEditTextQuery().length() == 0) {
            emojiSearchEditTextView.f61847f.setHint(emojiSearchEditTextView.f61848g);
        }
    }
}
