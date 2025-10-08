package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMFormVerifyCodeInputView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class i2 implements u1 {

    /* renamed from: a */
    public final /* synthetic */ MMFormVerifyCodeInputView f367681a;

    public i2(MMFormVerifyCodeInputView mMFormVerifyCodeInputView) {
        this.f367681a = mMFormVerifyCodeInputView;
    }

    public void a(boolean z16) {
        View view = this.f367681a.f185778i;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/base/MMFormVerifyCodeInputView$3", "showClearBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/base/MMFormVerifyCodeInputView$3", "showClearBtn", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
