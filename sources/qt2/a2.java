package qt2;

import android.content.Context;
import android.widget.BaseAdapter;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.PrivateAlbumItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a2 extends BaseAdapter {

    /* renamed from: d */
    public final Context f339719d;

    /* renamed from: f */
    public String f339721f = "";

    /* renamed from: g */
    public String f339722g = "";

    /* renamed from: h */
    public boolean f339723h = true;

    /* renamed from: e */
    public LinkedList f339720e = new LinkedList();

    public a2(Context context) {
        this.f339719d = context;
    }

    public void a(PrivateAlbumItem privateAlbumItem, LinkedList linkedList) {
        LinkedList linkedList2 = this.f339720e;
        if (linkedList2 != null) {
            if (privateAlbumItem != null || linkedList2.size() > 0) {
                if (privateAlbumItem != null) {
                    int i16 = -1;
                    if (!x8.L0(this.f339720e)) {
                        i16 = 0;
                        int i17 = -1;
                        while (true) {
                            if (i16 >= this.f339720e.size()) {
                                i16 = i17;
                                break;
                            }
                            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) this.f339720e.get(i16);
                            if (galleryItem$AlbumItem.f130035n) {
                                break;
                            }
                            if (galleryItem$AlbumItem.f130034m) {
                                i17 = i16;
                            }
                            i16++;
                        }
                    }
                    int i18 = i16 + 1;
                    if (i18 < this.f339720e.size()) {
                        this.f339720e.add(i18, privateAlbumItem);
                    } else {
                        this.f339720e.add(privateAlbumItem);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryAdapter", "add favorite album item. insertFavIndex=%d, all album size=%d", Integer.valueOf(i18), Integer.valueOf(this.f339720e.size()));
                }
                if (linkedList.size() > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryAdapter", "add other private album, size: [%s].", Integer.valueOf(linkedList.size()));
                    this.f339720e.addAll(linkedList);
                }
            }
        }
    }

    @Override // android.widget.Adapter
    /* renamed from: c */
    public GalleryItem$AlbumItem getItem(int i16) {
        LinkedList linkedList = this.f339720e;
        if (linkedList == null || i16 >= linkedList.size()) {
            return null;
        }
        return (GalleryItem$AlbumItem) this.f339720e.get(i16);
    }

    public void d(LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryAdapter", "setAlbumFolder: old=%s new=%s", Integer.valueOf(this.f339720e.size()), Integer.valueOf(linkedList.size()));
        this.f339720e = linkedList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f339720e.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x024e  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r32, android.view.View r33, android.view.ViewGroup r34) {
        /*
            Method dump skipped, instructions count: 797
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qt2.a2.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
