package dt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public abstract class d {
    public static final String a(List list) {
        int i16;
        HashSet hashSet = new HashSet();
        int i17 = 0;
        if (list != null) {
            Iterator it = list.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem.getType() == 2) {
                    i17++;
                }
                if (galleryItem$MediaItem.getType() == 1) {
                    i18++;
                }
                hashSet.add(Integer.valueOf(galleryItem$MediaItem.getType()));
                if (hashSet.size() >= 2) {
                    String strR = is4.a.r(a3.f181960a, R.string.f48029fi3);
                    o.f(strR, "getString(...)");
                    return strR;
                }
            }
            i16 = i17;
            i17 = i18;
        } else {
            i16 = 0;
        }
        if (i17 > 9) {
            String strR2 = is4.a.r(a3.f181960a, R.string.f48027fi1);
            o.f(strR2, "getString(...)");
            return strR2;
        }
        if (i16 < 2) {
            return "";
        }
        String strR3 = is4.a.r(a3.f181960a, R.string.f48028fi2);
        o.f(strR3, "getString(...)");
        return strR3;
    }
}
