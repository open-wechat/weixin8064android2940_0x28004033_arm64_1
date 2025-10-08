package ge3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u f237802d;

    public p(u uVar) {
        this.f237802d = uVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/patmsg/ui/PatSuffixSettingDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f237802d.cancel();
        ie0.a.h(this, "com/tencent/mm/plugin/patmsg/ui/PatSuffixSettingDialog$initContentView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
