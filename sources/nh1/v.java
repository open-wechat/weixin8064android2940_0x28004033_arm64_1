package nh1;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.v1;
import java.util.ArrayList;
import jh1.f0;

/* loaded from: classes7.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f311499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ih1.d f311500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f311501f;

    public v(v1 v1Var, ih1.d dVar, f0 f0Var) {
        this.f311499d = v1Var;
        this.f311500e = dVar;
        this.f311501f = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ih1.d dVar = this.f311500e;
        f0 f0Var = this.f311501f;
        v1 v1Var = this.f311499d;
        v1Var.h(new u(dVar, f0Var, v1Var));
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/BackupUIUtils$showConnectionSwitchBottomDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
