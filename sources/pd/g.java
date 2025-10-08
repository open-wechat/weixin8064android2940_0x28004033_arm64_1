package pd;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;

/* loaded from: classes12.dex */
public class g extends Spannable.Factory {
    public g(WAGamePanelInputEditText wAGamePanelInputEditText) {
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        return new SpannableStringBuilder(charSequence);
    }
}
