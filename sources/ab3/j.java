package ab3;

import ah0.v;
import android.os.Parcelable;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import kotlin.jvm.internal.o;
import wq4.h05;

/* loaded from: classes4.dex */
public final class j extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f2161d;

    /* renamed from: e, reason: collision with root package name */
    public int f2162e;

    /* renamed from: f, reason: collision with root package name */
    public final h05 f2163f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2164g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2165h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2166i;

    /* renamed from: m, reason: collision with root package name */
    public final GalleryItem$MediaItem f2167m;

    public j(String id6, int i16, h05 previewItem, String listId) {
        o.g(id6, "id");
        o.g(previewItem, "previewItem");
        o.g(listId, "listId");
        this.f2161d = id6;
        this.f2162e = i16;
        this.f2163f = previewItem;
        this.f2164g = listId;
        com.tencent.mm.protobuf.g gVar = previewItem.f400447g;
        if (gVar != null) {
            byte[] bArrG = gVar.g();
            int i17 = previewItem.f400445e;
            if (i17 == 1) {
                Parcelable.Creator<GalleryItem$MediaItem> CREATOR = GalleryItem$ImageMediaItem.CREATOR;
                o.f(CREATOR, "CREATOR");
                this.f2167m = (GalleryItem$MediaItem) v.X(bArrG, CREATOR);
            } else if (i17 == 2) {
                Parcelable.Creator<GalleryItem$MediaItem> CREATOR2 = GalleryItem$VideoMediaItem.CREATOR;
                o.f(CREATOR2, "CREATOR");
                this.f2167m = (GalleryItem$MediaItem) v.X(bArrG, CREATOR2);
            }
        }
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        j other = (j) obj;
        o.g(other, "other");
        return o.b(this.f2161d, other.f2161d) && o.b(this.f2163f, other.f2163f) && o.b(this.f2164g, other.f2164g) && this.f2166i == other.f2166i;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        j other = (j) obj;
        o.g(other, "other");
        int i16 = this.f2162e;
        return o.i(i16, i16);
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f2163f.f400445e;
    }

    @Override // pb3.d
    public String v() {
        return this.f2164g + '-' + this.f2161d;
    }
}
