package tz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.widget.InputClearablePreference;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ InputClearablePreference f368268d;

    public e(InputClearablePreference inputClearablePreference) {
        this.f368268d = inputClearablePreference;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/InputClearablePreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        InputClearablePreference inputClearablePreference = this.f368268d;
        MMEditText mMEditText = inputClearablePreference.R;
        if (mMEditText != null) {
            mMEditText.setText("");
            inputClearablePreference.K = "";
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/widget/InputClearablePreference$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
