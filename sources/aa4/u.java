package aa4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;

/* loaded from: classes9.dex */
public class u implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ TopStoryCommentFloatDialog f2120d;

    public u(TopStoryCommentFloatDialog topStoryCommentFloatDialog) {
        this.f2120d = topStoryCommentFloatDialog;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = TopStoryCommentFloatDialog.f165279t;
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.f2120d;
        topStoryCommentFloatDialog.f();
        topStoryCommentFloatDialog.g();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
