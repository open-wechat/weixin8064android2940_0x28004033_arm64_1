package qt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f339781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f339782e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339783f;

    public d4(ImagePreviewUI imagePreviewUI, List list, List list2) {
        this.f339783f = imagePreviewUI;
        this.f339781d = list;
        this.f339782e = list2;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        long jLongValue;
        ImagePreviewUI imagePreviewUI = this.f339783f;
        List<GalleryItem$MediaItem> list = this.f339781d;
        List list2 = this.f339782e;
        String str = "";
        ArrayList arrayList = imagePreviewUI.f130179i;
        if (arrayList == null || arrayList.isEmpty()) {
            str = "";
        } else {
            synchronized (imagePreviewUI.f130181m) {
                if (((HashMap) imagePreviewUI.f130181m).isEmpty()) {
                    for (GalleryItem$MediaItem galleryItem$MediaItem : list) {
                        ((HashMap) imagePreviewUI.f130181m).put(Long.valueOf(galleryItem$MediaItem.f130047h), galleryItem$MediaItem);
                    }
                }
                Iterator it = list2.iterator();
                j16 = 0;
                while (it.hasNext()) {
                    GalleryItem$MediaItem galleryItem$MediaItem2 = (GalleryItem$MediaItem) ((HashMap) imagePreviewUI.f130181m).get(Long.valueOf(((GalleryItem$MediaItem) it.next()).f130047h));
                    if (galleryItem$MediaItem2 != null) {
                        st2.p pVar = st2.p.f358923a;
                        String strA = pVar.a(galleryItem$MediaItem2);
                        if (imagePreviewUI.N1.containsKey(strA)) {
                            jLongValue = ((Long) imagePreviewUI.N1.get(strA)).longValue();
                        } else {
                            jLongValue = pVar.b(galleryItem$MediaItem2);
                            imagePreviewUI.N1.put(strA, Long.valueOf(jLongValue));
                        }
                        j16 += jLongValue;
                    }
                }
            }
            if (j16 > 1073741824) {
                str = String.format("%.1fGB", Float.valueOf(((j16 / 1024.0f) / 1024.0f) / 1024.0f));
            } else if (j16 > 1048576) {
                str = String.format("%dMB", Integer.valueOf((int) ((j16 / 1024.0f) / 1024.0f)));
            } else if (j16 > 0) {
                str = String.format("%dKB", Long.valueOf(j16 / 1024));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "calculate totalLength: " + j16 + " finalStr: " + str, null);
        }
        this.f339783f.runOnUiThread(new c4(this, str));
    }
}
