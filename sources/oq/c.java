package oq;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.emojisearch.ui.EmojiSearchEditTextView;

/* loaded from: classes13.dex */
public class c implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiSearchEditTextView f321352d;

    public c(EmojiSearchEditTextView emojiSearchEditTextView) {
        this.f321352d = emojiSearchEditTextView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (3 != i16) {
            return false;
        }
        int i17 = EmojiSearchEditTextView.f61844o;
        this.f321352d.getClass();
        return false;
    }
}
