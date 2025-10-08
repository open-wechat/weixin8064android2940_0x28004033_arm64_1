package gt2;

import android.net.Uri;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f255782a = new f0();

    public final boolean a(GalleryItem$MediaItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        Object obj = item.f130056t.get("KEY_MEDIA_PARENT");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        z7 z7VarA = z7.a(str.concat(b(item)));
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public final String b(GalleryItem$MediaItem galleryItem$MediaItem) {
        HashMap map;
        Object obj = (galleryItem$MediaItem == null || (map = galleryItem$MediaItem.f130056t) == null) ? null : map.get("KEY_MEDIA_NAME");
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? "" : str;
    }

    public final Uri c(GalleryItem$MediaItem galleryItem$MediaItem) {
        HashMap map;
        Object obj = (galleryItem$MediaItem == null || (map = galleryItem$MediaItem.f130056t) == null) ? null : map.get("KEY_MEDIA_URI");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            return null;
        }
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str != null) {
            return Uri.parse(str);
        }
        return null;
    }
}
