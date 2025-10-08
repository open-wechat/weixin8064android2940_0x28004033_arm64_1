package ko1;

import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheProgressUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheProgressUI f291925d;

    public d1(CleanCacheProgressUI cleanCacheProgressUI) {
        this.f291925d = cleanCacheProgressUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f291925d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheProgressUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
