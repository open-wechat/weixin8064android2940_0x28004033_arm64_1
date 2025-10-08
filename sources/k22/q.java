package k22;

import android.content.res.Resources;
import android.graphics.Bitmap;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import f12.o2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GalleryItem$MediaItem f285830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f285831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f285832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(GalleryItem$MediaItem galleryItem$MediaItem, String str, s0 s0Var) {
        super(0);
        this.f285830d = galleryItem$MediaItem;
        this.f285831e = str;
        this.f285832f = s0Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Bitmap bitmapX0;
        int type = this.f285830d.getType();
        s0 s0Var = this.f285832f;
        String str = this.f285831e;
        if (type == 2) {
            ((o2) ((jb0.v) n0.c(jb0.v.class))).getClass();
            bitmapX0 = s63.d.p(str);
        } else {
            int dimensionPixelSize = s0Var.f20431e.getResources().getDimensionPixelSize(R.dimen.f36474bu);
            bitmapX0 = com.tencent.mm.sdk.platformtools.x.x0(com.tencent.mm.sdk.platformtools.x.H(str, dimensionPixelSize, dimensionPixelSize), Exif.fromFile(str));
        }
        zs4.b.g(new p(s0Var, bitmapX0));
        return f0.f319900a;
    }
}
