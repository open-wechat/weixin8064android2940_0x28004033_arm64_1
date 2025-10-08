package pp4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.permission.PermissionActivity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionActivity f329734d;

    public z(PermissionActivity permissionActivity) {
        this.f329734d = permissionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.PermissionActivity", "onResume() goIgnoreBatteryOptimizations app_cancel", null);
        this.f329734d.finish();
    }
}
