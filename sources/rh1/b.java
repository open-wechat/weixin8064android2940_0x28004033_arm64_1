package rh1;

import android.view.View;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionDeniedUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PermissionDeniedUI f345940d;

    public b(PermissionDeniedUI permissionDeniedUI) {
        this.f345940d = permissionDeniedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionDeniedUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f345940d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionDeniedUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
