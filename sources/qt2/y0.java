package qt2;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class y0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f340092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f340093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f340094f;

    public y0(AlbumPreviewUI albumPreviewUI, GalleryItem$MediaItem galleryItem$MediaItem, int i16) {
        this.f340094f = albumPreviewUI;
        this.f340092d = galleryItem$MediaItem;
        this.f340093e = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "ShowAlert", null);
        Intent intent = new Intent();
        StringBuilder sb6 = new StringBuilder("file://");
        GalleryItem$MediaItem galleryItem$MediaItem = this.f340092d;
        sb6.append(Uri.encode(galleryItem$MediaItem.f130043d));
        intent.setData(Uri.parse(sb6.toString()));
        int i17 = AlbumPreviewUI.f130122b2;
        AlbumPreviewUI albumPreviewUI = this.f340094f;
        albumPreviewUI.v7(-1, intent);
        at2.m.f9124a.c(galleryItem$MediaItem.f130043d, albumPreviewUI.f130156z1, this.f340093e);
        albumPreviewUI.finish();
    }
}
