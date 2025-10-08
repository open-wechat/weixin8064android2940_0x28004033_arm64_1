package n74;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class p implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309314d;

    public p(TingCommentFooter tingCommentFooter) {
        this.f309314d = tingCommentFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TingCommentFooter tingCommentFooter = this.f309314d;
        tingCommentFooter.getEditText().postDelayed(new o(tingCommentFooter), 160L);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        TingCommentFooter tingCommentFooter = this.f309314d;
        if (tingCommentFooter.getScene() == 2 && i18 == 1) {
            if ((charSequence != null ? charSequence.charAt(i16) : ' ') == '@' && tingCommentFooter.j()) {
                tingCommentFooter.getMentionBtn().performClick();
            }
        }
    }
}
