package l22;

import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.v71;

/* loaded from: classes10.dex */
public final class e implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final v71 f295304d;

    /* renamed from: e, reason: collision with root package name */
    public final int f295305e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f295306f;

    /* renamed from: g, reason: collision with root package name */
    public final String f295307g;

    /* renamed from: h, reason: collision with root package name */
    public final String f295308h;

    /* renamed from: i, reason: collision with root package name */
    public final GalleryItem$MediaItem f295309i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f295310m;

    public e(v71 data, int i16, boolean z16, String str, String keyword, GalleryItem$MediaItem galleryItem$MediaItem, boolean z17, int i17, i iVar) {
        i16 = (i17 & 2) != 0 ? 0 : i16;
        z16 = (i17 & 4) != 0 ? false : z16;
        str = (i17 & 8) != 0 ? null : str;
        keyword = (i17 & 16) != 0 ? "" : keyword;
        galleryItem$MediaItem = (i17 & 32) != 0 ? null : galleryItem$MediaItem;
        z17 = (i17 & 64) != 0 ? false : z17;
        o.g(data, "data");
        o.g(keyword, "keyword");
        this.f295304d = data;
        this.f295305e = i16;
        this.f295306f = z16;
        this.f295307g = str;
        this.f295308h = keyword;
        this.f295309i = galleryItem$MediaItem;
        this.f295310m = z17;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f295304d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return this.f295305e;
    }
}
