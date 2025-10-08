package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMFormVerifyCodeInputView f367631d;

    public g2(MMFormVerifyCodeInputView mMFormVerifyCodeInputView) {
        this.f367631d = mMFormVerifyCodeInputView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMFormVerifyCodeInputView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMClearEditText mMClearEditText = this.f367631d.f185775f;
        mMClearEditText.setText("");
        mMClearEditText.d();
        ie0.a.h(this, "com/tencent/mm/ui/base/MMFormVerifyCodeInputView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
