package ko1;

import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanOtherAccountUI f292065d;

    public i6(CleanOtherAccountUI cleanOtherAccountUI) {
        this.f292065d = cleanOtherAccountUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f292065d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
