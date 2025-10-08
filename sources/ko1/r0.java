package ko1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheNewUI;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheSubListUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanCacheNewUI f292401d;

    /* renamed from: e */
    public final /* synthetic */ m0 f292402e;

    public r0(CleanCacheNewUI cleanCacheNewUI, m0 m0Var) {
        this.f292401d = cleanCacheNewUI;
        this.f292402e = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder$bind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CleanCacheNewUI cleanCacheNewUI = this.f292401d;
        Intent intent = new Intent(cleanCacheNewUI, (Class<?>) CleanCacheSubListUI.class);
        m0 m0Var = this.f292402e;
        Intent intentPutExtra = intent.putExtra("size", m0Var.f292222b).putExtra("checked", m0Var.f292223c).putExtra("appIds", cleanCacheNewUI.f90279r);
        kotlin.jvm.internal.o.f(intentPutExtra, "putExtra(...)");
        j45.t.e(intentPutExtra, true);
        cleanCacheNewUI.startActivityForResult(intentPutExtra, 4);
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheNewUI$ItemViewHolder$bind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
