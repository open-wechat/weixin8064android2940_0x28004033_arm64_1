package kq2;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.flash.permission.FaceFlashPermissionUI;
import com.tencent.mm.sdk.platformtools.m2;
import g70.f;
import h70.j;
import pp4.u;

/* loaded from: classes.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceFlashPermissionUI f293619d;

    public a(FaceFlashPermissionUI faceFlashPermissionUI) {
        this.f293619d = faceFlashPermissionUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.FaceFlashManagerPermission", "[%s]Dialog audio click setting", Integer.valueOf(hashCode()));
        dialogInterface.dismiss();
        j jVar = (j) n0.c(j.class);
        AppCompatActivity context = this.f293619d.getContext();
        ((f) jVar).getClass();
        u.g(context);
    }
}
