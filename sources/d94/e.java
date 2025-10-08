package d94;

import android.view.View;
import com.tencent.mm.plugin.ting.view.TingAddToListenEducationDialog;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TingAddToListenEducationDialog f209273d;

    public e(TingAddToListenEducationDialog tingAddToListenEducationDialog) {
        this.f209273d = tingAddToListenEducationDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/view/TingAddToListenEducationDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f209273d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/ting/view/TingAddToListenEducationDialog$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
