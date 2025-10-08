package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMClearEditText;

/* loaded from: classes12.dex */
public class s1 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ MMClearEditText f367787d;

    public s1(MMClearEditText mMClearEditText) {
        this.f367787d = mMClearEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        MMClearEditText mMClearEditText = this.f367787d;
        View.OnFocusChangeListener onFocusChangeListener = mMClearEditText.f185726g;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z16);
        }
        mMClearEditText.b();
    }
}
