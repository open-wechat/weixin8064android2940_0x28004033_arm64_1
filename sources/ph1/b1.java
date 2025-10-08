package ph1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.component.DialogActionBar;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DialogActionBar f327164d;

    public b1(DialogActionBar dialogActionBar) {
        this.f327164d = dialogActionBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/DialogActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Runnable runnable = this.f327164d.f87329e;
        if (runnable != null) {
            runnable.run();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/DialogActionBar$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
