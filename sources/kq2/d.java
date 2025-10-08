package kq2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPermissionUI f293622d;

    public d(FaceFlashPermissionUI faceFlashPermissionUI) {
        this.f293622d = faceFlashPermissionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%s]Dialog audio click cancel", Integer.valueOf(hashCode()));
        int i17 = FaceFlashPermissionUI.f129046m;
        FaceFlashPermissionUI faceFlashPermissionUI = this.f293622d;
        faceFlashPermissionUI.setResult(1, faceFlashPermissionUI.M6(4, 90009, "fail"));
        faceFlashPermissionUI.finish();
    }
}
