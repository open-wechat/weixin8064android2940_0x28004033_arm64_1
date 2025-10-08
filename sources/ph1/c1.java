package ph1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.component.DialogActionBar;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DialogActionBar f327168d;

    public c1(DialogActionBar dialogActionBar) {
        this.f327168d = dialogActionBar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/component/DialogActionBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Runnable runnable = this.f327168d.f87328d;
        if (runnable != null) {
            runnable.run();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/component/DialogActionBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
