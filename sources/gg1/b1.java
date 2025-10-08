package gg1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f246819d;

    public b1(j1 j1Var) {
        this.f246819d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j1 j1Var = this.f246819d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) j1Var.f246846d.getContext(), 1, true);
        i1Var.q(j1Var.f246846d.getString(R.string.jyx), 17, 0);
        i1Var.f198461i = new z0(this);
        i1Var.f198469q = new a1(this);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/backuppcui/BackupPcUI$3$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
