package rh1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.permission.PermissionRegainUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import kh1.v;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PermissionRegainUI f345942d;

    public d(PermissionRegainUI permissionRegainUI) {
        this.f345942d = permissionRegainUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRegainUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List listB = v.f289500a.b();
        PermissionRegainUI permissionRegainUI = this.f345942d;
        String str = permissionRegainUI.f87363e;
        StringBuilder sb6 = new StringBuilder("Count of available devices is ");
        ArrayList arrayList2 = (ArrayList) listB;
        sb6.append(arrayList2.size());
        m2.j(str, sb6.toString(), null);
        if (arrayList2.isEmpty()) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(permissionRegainUI);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.d(R.string.mza);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRegainUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        ih1.d dVar = permissionRegainUI.f87364f;
        if (dVar == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        if (dVar.f270026f.length() == 0) {
            ih1.d dVar2 = permissionRegainUI.f87364f;
            if (dVar2 == null) {
                o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
                throw null;
            }
            String str2 = ((ih1.d) n0.g0(listB)).f270026f;
            o.g(str2, "<set-?>");
            dVar2.f270026f = str2;
        }
        ih1.d dVar3 = permissionRegainUI.f87364f;
        if (dVar3 == null) {
            o.o(TPReportKeys.Common.COMMON_DEVICE_NAME);
            throw null;
        }
        Intent intentD = mh1.g.f304946a.d(ih1.d.a(dVar3, null, null, null, null, "/", null, null, 111, null));
        o.d(intentD);
        permissionRegainUI.startActivityForResult(intentD, 296);
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/permission/PermissionRegainUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
