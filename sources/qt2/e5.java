package qt2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.SelectAlbumPreviewFolderUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e5 extends androidx.recyclerview.widget.c2 implements View.OnClickListener {

    /* renamed from: d */
    public final Context f339799d;

    /* renamed from: e */
    public final /* synthetic */ SelectAlbumPreviewFolderUI f339800e;

    public e5(SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI, Context context) {
        this.f339800e = selectAlbumPreviewFolderUI;
        this.f339799d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f339800e.f130213e.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        GalleryItem$MediaItem galleryItem$MediaItem;
        f5 f5Var = (f5) h3Var;
        SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI = this.f339800e;
        GalleryItem$AlbumItem galleryItem$AlbumItem = i16 == 0 ? selectAlbumPreviewFolderUI.f130216h : (GalleryItem$AlbumItem) selectAlbumPreviewFolderUI.f130213e.get(i16 - 1);
        f5Var.f339816i.setOnClickListener(this);
        f5Var.f339816i.setTag(galleryItem$AlbumItem);
        String str = selectAlbumPreviewFolderUI.f130217i;
        ImageView imageView = f5Var.f339815h;
        if (str == null || !(str.equals(galleryItem$AlbumItem.f130028d) || (selectAlbumPreviewFolderUI.f130217i.equals(SelectAlbumPreviewFolderUI.K6(selectAlbumPreviewFolderUI)) && i16 == 0))) {
            imageView.setVisibility(4);
        } else {
            imageView.setVisibility(0);
        }
        TextView textView = f5Var.f339814g;
        ImageView imageView2 = f5Var.f339811d;
        TextView textView2 = f5Var.f339813f;
        if (i16 == 0) {
            imageView2.setImageResource(R.drawable.ccy);
            if (galleryItem$AlbumItem.f130033i != null) {
                g6.a(f5Var.f339811d, galleryItem$AlbumItem.n(), galleryItem$AlbumItem.m(), galleryItem$AlbumItem.h(), galleryItem$AlbumItem.i(), i16, galleryItem$AlbumItem.l());
            }
            textView2.setText(SelectAlbumPreviewFolderUI.K6(selectAlbumPreviewFolderUI));
            imageView2.setVisibility(0);
            textView2.setVisibility(0);
            textView.setVisibility(8);
            return;
        }
        imageView2.setVisibility(0);
        textView2.setVisibility(0);
        textView2.setText(galleryItem$AlbumItem.f130028d);
        textView.setVisibility(0);
        textView.setText(this.f339799d.getString(R.string.fiv, String.valueOf(galleryItem$AlbumItem.f130030f)));
        ImageView imageView3 = f5Var.f339812e;
        if (imageView3 != null && (galleryItem$MediaItem = galleryItem$AlbumItem.f130033i) != null) {
            imageView3.setVisibility(galleryItem$MediaItem.getType() != 2 ? 8 : 0);
        }
        String strM = galleryItem$AlbumItem.m();
        if (!x8.K0(strM) && galleryItem$AlbumItem.f130033i != null) {
            g6.a(f5Var.f339811d, galleryItem$AlbumItem.n(), strM, galleryItem$AlbumItem.h(), galleryItem$AlbumItem.i(), i16, galleryItem$AlbumItem.l());
            return;
        }
        GalleryItem$MediaItem galleryItem$MediaItem2 = galleryItem$AlbumItem.f130033i;
        if (galleryItem$MediaItem2 != null && galleryItem$MediaItem2.getType() == 2) {
            g6.a(f5Var.f339811d, galleryItem$AlbumItem.n(), null, galleryItem$AlbumItem.h(), galleryItem$AlbumItem.i(), i16, galleryItem$AlbumItem.l());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectAlbumPreviewFolderUI", "get folder failed", null);
        imageView2.setVisibility(8);
        textView2.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/SelectAlbumPreviewFolderUI$SelectImageFolderAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelectAlbumPreviewFolderUI selectAlbumPreviewFolderUI = this.f339800e;
        Intent intent = new Intent(selectAlbumPreviewFolderUI, (Class<?>) AlbumPreviewUI.class);
        intent.putExtra("select_folder_name", (GalleryItem$AlbumItem) view.getTag());
        intent.setFlags(67108864);
        selectAlbumPreviewFolderUI.setResult(-1, intent);
        selectAlbumPreviewFolderUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/SelectAlbumPreviewFolderUI$SelectImageFolderAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new f5(this.f339800e, LayoutInflater.from(this.f339799d).inflate(R.layout.cif, viewGroup, false));
    }
}
