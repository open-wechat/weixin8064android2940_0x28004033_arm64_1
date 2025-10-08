package cl3;

import android.view.View;
import android.widget.Toast;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y3 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25018d;

    public y3(View view) {
        this.f25018d = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResDownloadUI$onCreate$2$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Toast.makeText(this.f25018d.getContext(), "Fore Clean Ads Data", 1000).show();
        ((dj.w) ((ej.i) bv4.n0.c(ej.i.class))).getClass();
        nj.b.f311831b.d();
        ie0.a.i(true, this, "com/tencent/mm/plugin/repairer/ui/RepairerResDownloadUI$onCreate$2$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
