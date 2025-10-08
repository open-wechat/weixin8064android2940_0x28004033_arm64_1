package ko1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public boolean f292441d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanCacheUI f292442e;

    public s1(CleanCacheUI cleanCacheUI) {
        this.f292442e = cleanCacheUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f292441d) {
            ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        CleanCacheUI cleanCacheUI = this.f292442e;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(cleanCacheUI);
        r1Var.k(cleanCacheUI.getResources().getColor(R.color.f35461ch));
        r1Var.m(R.string.b7q);
        r1Var.g(cleanCacheUI.getString(R.string.b7t));
        r1Var.l(new q1(cleanCacheUI, false));
        r1Var.i(null);
        r1Var.e(new r1(this));
        r1Var.o();
        this.f292441d = true;
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanCacheUI$initUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
