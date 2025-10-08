package cl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25007d;

    public x3(View view) {
        this.f25007d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerResDownloadUI$onCreate$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iA = yj.n.a(((MMEditText) this.f25007d.findViewById(R.id.orm)).getText().toString(), 0);
        if (iA != 0) {
            ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).aa(iA);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerResDownloadUI$onCreate$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
