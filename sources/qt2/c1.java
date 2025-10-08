package qt2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.gallery.ui.MediaTabAlbumUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AlbumPreviewUI f339770d;

    public c1(AlbumPreviewUI albumPreviewUI) {
        this.f339770d = albumPreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f339770d;
        albumPreviewUI.f130126h = true;
        if (albumPreviewUI.i7()) {
            albumPreviewUI.o7(-1, false);
        } else {
            Intent intent = new Intent(albumPreviewUI, (Class<?>) ImagePreviewUI.class);
            ft2.p0.o(albumPreviewUI.f130129m.f339701g);
            intent.putExtra("query_source_type", albumPreviewUI.f130144u1);
            intent.putStringArrayListExtra("preview_image_list", albumPreviewUI.f130129m.G());
            intent.putParcelableArrayListExtra("preview_media_item_list", albumPreviewUI.f130129m.f339701g);
            intent.putExtra("key_edit_video_max_time_length", albumPreviewUI.getIntent().getIntExtra("key_edit_video_max_time_length", 10));
            intent.putExtra("max_select_count", albumPreviewUI.N);
            intent.putExtra("send_raw_img", albumPreviewUI.D);
            intent.putExtra("isSelectAlbum", albumPreviewUI.f130151x1);
            intent.putExtra("key_force_hide_edit_image_button", albumPreviewUI.E);
            intent.putExtra("key_force_show_raw_image_button", albumPreviewUI.G);
            intent.putExtra("key_is_raw_image_button_disable", albumPreviewUI.H);
            intent.putExtra("GalleryUI_FromUser", albumPreviewUI.S);
            intent.putExtra("GalleryUI_ToUser", albumPreviewUI.T);
            intent.putExtra("key_filter_hdr_video", albumPreviewUI.getIntent().getBooleanExtra("key_filter_hdr_video", false));
            intent.putExtra("select_type_tag", albumPreviewUI.f130156z1);
            intent.putExtra("album_business_tag", albumPreviewUI.Y);
            intent.putExtra("album_video_max_duration", albumPreviewUI.Z);
            intent.putExtra("album_video_min_duration", albumPreviewUI.f130133p0);
            albumPreviewUI.getClass();
            intent.putExtra("key_from_sns_post_album_multi_tab", albumPreviewUI instanceof MediaTabAlbumUI);
            wn4.b bVar = albumPreviewUI.K;
            if (bVar != null) {
                m45.d.b(intent, "key_quote_extcommon", bVar, new m45.h());
            }
            albumPreviewUI.startActivityForResult(intent, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$30", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
