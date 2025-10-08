package y45;

import android.view.View;
import com.tencent.mm.ui.widget.MMClearEditText;

/* loaded from: classes12.dex */
public final class l0 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMClearEditText f429873d;

    public l0(MMClearEditText mMClearEditText) {
        this.f429873d = mMClearEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        MMClearEditText mMClearEditText = this.f429873d;
        View.OnFocusChangeListener onFocusChangeListener = mMClearEditText.I;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
        mMClearEditText.t();
    }
}
