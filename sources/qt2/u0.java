package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f340046d;

    /* renamed from: e */
    public final /* synthetic */ AlbumPreviewUI f340047e;

    public u0(AlbumPreviewUI albumPreviewUI, List list) {
        this.f340047e = albumPreviewUI;
        this.f340046d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jLongValue;
        int i16 = AlbumPreviewUI.f130122b2;
        AlbumPreviewUI albumPreviewUI = this.f340047e;
        albumPreviewUI.getClass();
        long j16 = 0;
        for (GalleryItem$MediaItem galleryItem$MediaItem : this.f340046d) {
            st2.p pVar = st2.p.f358923a;
            String strA = pVar.a(galleryItem$MediaItem);
            HashMap map = albumPreviewUI.S1;
            if (map.containsKey(strA)) {
                jLongValue = ((Long) map.get(strA)).longValue();
            } else {
                jLongValue = pVar.b(galleryItem$MediaItem);
                map.put(strA, Long.valueOf(jLongValue));
            }
            j16 += jLongValue;
        }
        String str = j16 > 1073741824 ? String.format("%.1fGB", Float.valueOf(((j16 / 1024.0f) / 1024.0f) / 1024.0f)) : j16 > 1048576 ? String.format("%dMB", Integer.valueOf((int) ((j16 / 1024.0f) / 1024.0f))) : j16 > 0 ? String.format("%dKB", Long.valueOf(j16 / 1024)) : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlbumPreviewUI", "calculate totalLength: " + j16 + " finalStr: " + str, null);
        albumPreviewUI.runOnUiThread(new t0(this, str));
    }
}
