package gt2;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;

/* loaded from: classes10.dex */
public final class i0 extends a {
    @Override // gt2.a, gt2.b
    public String a() {
        return "albumpreviewui-onlykeepmediawithlocation";
    }

    @Override // gt2.a, gt2.b
    public boolean b(GalleryItem$MediaItem media) {
        kotlin.jvm.internal.o.g(media, "media");
        if (!super.b(media) || !ru0.b.a(media.f130053q) || !ru0.b.b(media.f130052p)) {
            return false;
        }
        if (media.f130053q == 0.0d) {
            if (media.f130052p == 0.0d) {
                return false;
            }
        }
        return true;
    }
}
