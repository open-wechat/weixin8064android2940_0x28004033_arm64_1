package qt2;

import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class d1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339780d;

    public d1(AlbumPreviewUI albumPreviewUI) {
        this.f339780d = albumPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        AlbumPreviewUI albumPreviewUI = this.f339780d;
        if (1 != itemId) {
            return albumPreviewUI.q7();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "go smart gallery.", null);
        at2.m.f9124a.f9127c = 1;
        Uri uri = ft2.n2.f233458e;
        ft2.n2 n2Var = ft2.m2.f233455a;
        ArrayList arrayList = albumPreviewUI.f130129m.f339701g;
        n2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "clearSelectedMediaPath", null);
        ArrayList arrayList2 = (ArrayList) n2Var.f233462d;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        Intent intent = new Intent(albumPreviewUI, (Class<?>) SmartGalleryUI.class);
        intent.putExtra("select_type_tag", 2);
        intent.putExtras(albumPreviewUI.getIntent());
        intent.removeExtra("album_query_session_id");
        intent.putExtra("send_raw_img", albumPreviewUI.D);
        albumPreviewUI.startActivityForResult(intent, 4382);
        return true;
    }
}
