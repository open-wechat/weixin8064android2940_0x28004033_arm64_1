package pp4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.permission.PermissionActivity;

/* loaded from: classes8.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionActivity f329732d;

    public x(PermissionActivity permissionActivity) {
        this.f329732d = permissionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PermissionActivity permissionActivity = this.f329732d;
        permissionActivity.finish();
        g0 g0Var = (g0) u.f329729b.remove(permissionActivity.f179216g);
        if (g0Var != null) {
            g0Var.a(permissionActivity.f179217h, 0, null);
        }
    }
}
