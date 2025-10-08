package ui3;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.recordvideo.plugin.parent.MediaTabCameraKitPluginLayout;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class z0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaTabCameraKitPluginLayout f373272d;

    public z0(MediaTabCameraKitPluginLayout mediaTabCameraKitPluginLayout) {
        this.f373272d = mediaTabCameraKitPluginLayout;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaTabCameraKitPluginLayout", "onRequestPermissionsResult: click jump", null);
        dialogInterface.dismiss();
        this.f373272d.R = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
