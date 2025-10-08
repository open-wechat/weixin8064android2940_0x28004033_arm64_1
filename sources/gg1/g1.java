package gg1;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class g1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f246837d;

    public g1(j1 j1Var) {
        this.f246837d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tw4.e1.l(this.f246837d.f246846d, R.string.aa5, R.string.aa4, R.string.abb, R.string.a72, false, new f1(this), null, R.color.ek);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
