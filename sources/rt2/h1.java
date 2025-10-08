package rt2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import qt2.k3$$l;

/* loaded from: classes10.dex */
public final class h1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f349460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$LivePhotoMediaItem f349461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f349462f;

    public h1(i1 i1Var, GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem, c1 c1Var) {
        this.f349460d = i1Var;
        this.f349461e = galleryItem$LivePhotoMediaItem;
        this.f349462f = c1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        i1 i1Var = this.f349460d;
        i1Var.f349466d = true;
        i1Var.f349467e = this.f349461e;
        k3$$l k3__l = (k3$$l) this.f349462f;
        k3__l.getClass();
        int i17 = ImagePreviewUI.S1;
        k3__l.f339913a.U6(true);
    }
}
