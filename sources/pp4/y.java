package pp4;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.pluginsdk.permission.PermissionActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public class y implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionActivity f329733d;

    public y(PermissionActivity permissionActivity) {
        this.f329733d = permissionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.PermissionActivity", "onResume() goIgnoreBatteryOptimizations ", null);
        int i17 = PermissionActivity.f179214t;
        PermissionActivity permissionActivity = this.f329733d;
        permissionActivity.getClass();
        m2.j("MicroMsg.PermissionActivity", "goIgnoreBatteryOptimizations()", null);
        try {
            permissionActivity.startActivityForResult(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS").setData(Uri.parse("package:" + permissionActivity.getPackageName())), 1);
            if (com.tencent.mm.booter.o.a().getBoolean("954_93_first", true)) {
                ql3.f.INSTANCE.idkeyStat(954L, 93L, 1L, false);
                r4 r4VarA = com.tencent.mm.booter.o.a();
                r4VarA.getClass();
                r4VarA.putBoolean("954_93_first", false);
            }
            ql3.f.INSTANCE.idkeyStat(954L, 94L, 1L, false);
        } catch (Exception e16) {
            m2.e("MicroMsg.PermissionActivity", "onResume scene = %d startActivityForResult() Exception = %s ", Integer.valueOf(permissionActivity.f179219m), e16.getMessage());
        }
    }
}
