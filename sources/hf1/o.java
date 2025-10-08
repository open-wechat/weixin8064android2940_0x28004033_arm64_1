package hf1;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;

/* loaded from: classes3.dex */
public final class o implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261078d;

    public o(BizCommentFooter bizCommentFooter) {
        this.f261078d = bizCommentFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        BizCommentFooter bizCommentFooter = this.f261078d;
        bizCommentFooter.getEditText().postDelayed(new n(bizCommentFooter), 160L);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        BizCommentFooter bizCommentFooter = this.f261078d;
        if (bizCommentFooter.getScene() == 2 && i18 == 1) {
            if ((charSequence != null ? charSequence.charAt(i16) : ' ') == '@' && bizCommentFooter.j()) {
                bizCommentFooter.getMentionBtn().performClick();
            }
        }
    }
}
