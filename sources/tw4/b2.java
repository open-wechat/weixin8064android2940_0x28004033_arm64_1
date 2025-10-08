package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMFormInputView;

/* loaded from: classes8.dex */
public class b2 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMFormInputView f367579d;

    public b2(MMFormInputView mMFormInputView) {
        this.f367579d = mMFormInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        View.OnFocusChangeListener onFocusChangeListener = this.f367579d.f185760i;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
    }
}
