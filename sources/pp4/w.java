package pp4;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.permission.PermissionActivity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class w implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionActivity f329731d;

    public w(PermissionActivity permissionActivity) {
        this.f329731d = permissionActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        PermissionActivity permissionActivity = this.f329731d;
        try {
            m2.j("MicroMsg.PermissionActivity", "START_SETTINGS_REQUEST click ok", null);
            permissionActivity.startActivityForResult(permissionActivity.f179220n, 1);
        } catch (Exception e16) {
            m2.e("MicroMsg.PermissionActivity", "onResume scene = %d startActivityForResult() Exception = %s ", Integer.valueOf(permissionActivity.f179219m), e16.getMessage());
        }
    }
}
