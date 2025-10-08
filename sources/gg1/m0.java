package gg1;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f246851d;

    public m0(j1 j1Var) {
        this.f246851d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.e1.l(this.f246851d.f246846d, R.string.aa3, R.string.aa2, R.string.aba, R.string.a72, false, new l0(this), null, R.color.ek);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
