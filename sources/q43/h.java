package q43;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f333069a;

    /* renamed from: b, reason: collision with root package name */
    public final BitmapFactory.Options f333070b;

    /* renamed from: c, reason: collision with root package name */
    public final f f333071c;

    public h(Bitmap bitmap, BitmapFactory.Options options, f fVar, int i16, kotlin.jvm.internal.i iVar) {
        options = (i16 & 2) != 0 ? null : options;
        fVar = (i16 & 4) != 0 ? null : fVar;
        this.f333069a = bitmap;
        this.f333070b = options;
        this.f333071c = fVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f333069a, hVar.f333069a) && o.b(this.f333070b, hVar.f333070b) && o.b(this.f333071c, hVar.f333071c);
    }

    public int hashCode() {
        Bitmap bitmap = this.f333069a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        BitmapFactory.Options options = this.f333070b;
        int iHashCode2 = (iHashCode + (options == null ? 0 : options.hashCode())) * 31;
        f fVar = this.f333071c;
        return iHashCode2 + (fVar != null ? fVar.hashCode() : 0);
    }

    public String toString() {
        return "ImageParserResult(bitmap=" + this.f333069a + ", options=" + this.f333070b + ", param=" + this.f333071c + ')';
    }
}
