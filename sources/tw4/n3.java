package tw4;

import android.view.View;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class n3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLimitedClearEditText f367733d;

    public n3(MMLimitedClearEditText mMLimitedClearEditText) {
        this.f367733d = mMLimitedClearEditText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMLimitedClearEditText$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f367733d.getEditText().setText("");
        ie0.a.h(this, "com/tencent/mm/ui/base/MMLimitedClearEditText$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
