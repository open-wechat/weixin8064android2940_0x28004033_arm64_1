package qt2;

import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class o0 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339958a;

    public o0(AlbumPreviewUI albumPreviewUI) {
        this.f339958a = albumPreviewUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) throws Throwable {
        boolean zBooleanValue = bool.booleanValue();
        yt4.h0 h0Var = yt4.h0.CAMERA;
        AlbumPreviewUI albumPreviewUI = this.f339958a;
        if (zBooleanValue) {
            albumPreviewUI.onBusinessPermissionGranted(h0Var.f439632d);
        } else {
            albumPreviewUI.onBusinessPermissionDenied(h0Var.f439632d);
        }
    }
}
