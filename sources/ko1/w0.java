package ko1;

import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanCacheNewUI f292506d;

    public w0(CleanCacheNewUI cleanCacheNewUI) {
        this.f292506d = cleanCacheNewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$initUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f292506d.f90269e;
        if (k0Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        k0Var.x(false);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$initUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
