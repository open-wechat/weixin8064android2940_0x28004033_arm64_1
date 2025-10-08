package v6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import coil.memory.MemoryCache$Key;
import java.util.List;
import kotlinx.coroutines.o0;
import pl5.i0;

/* loaded from: classes12.dex */
public final class j {
    public final Integer A;
    public final Drawable B;
    public final Integer C;
    public final Drawable D;
    public final Integer E;
    public final Drawable F;
    public final d G;
    public final c H;

    /* renamed from: a */
    public final Context f379180a;

    /* renamed from: b */
    public final Object f379181b;

    /* renamed from: c */
    public final x6.b f379182c;

    /* renamed from: d */
    public final i f379183d;

    /* renamed from: e */
    public final MemoryCache$Key f379184e;

    /* renamed from: f */
    public final MemoryCache$Key f379185f;

    /* renamed from: g */
    public final ColorSpace f379186g;

    /* renamed from: h */
    public final oh5.l f379187h;

    /* renamed from: i */
    public final o6.g f379188i;

    /* renamed from: j */
    public final List f379189j;

    /* renamed from: k */
    public final i0 f379190k;

    /* renamed from: l */
    public final p f379191l;

    /* renamed from: m */
    public final androidx.lifecycle.o f379192m;

    /* renamed from: n */
    public final w6.h f379193n;

    /* renamed from: o */
    public final w6.g f379194o;

    /* renamed from: p */
    public final o0 f379195p;

    /* renamed from: q */
    public final y6.e f379196q;

    /* renamed from: r */
    public final w6.d f379197r;

    /* renamed from: s */
    public final Bitmap.Config f379198s;

    /* renamed from: t */
    public final boolean f379199t;

    /* renamed from: u */
    public final boolean f379200u;

    /* renamed from: v */
    public final boolean f379201v;

    /* renamed from: w */
    public final boolean f379202w;

    /* renamed from: x */
    public final b f379203x;

    /* renamed from: y */
    public final b f379204y;

    /* renamed from: z */
    public final b f379205z;

    public j(Context context, Object obj, x6.b bVar, i iVar, MemoryCache$Key memoryCache$Key, MemoryCache$Key memoryCache$Key2, ColorSpace colorSpace, oh5.l lVar, o6.g gVar, List list, i0 i0Var, p pVar, androidx.lifecycle.o oVar, w6.h hVar, w6.g gVar2, o0 o0Var, y6.e eVar, w6.d dVar, Bitmap.Config config, boolean z16, boolean z17, boolean z18, boolean z19, b bVar2, b bVar3, b bVar4, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, d dVar2, c cVar, kotlin.jvm.internal.i iVar2) {
        this.f379180a = context;
        this.f379181b = obj;
        this.f379182c = bVar;
        this.f379183d = iVar;
        this.f379184e = memoryCache$Key;
        this.f379185f = memoryCache$Key2;
        this.f379186g = colorSpace;
        this.f379187h = lVar;
        this.f379188i = gVar;
        this.f379189j = list;
        this.f379190k = i0Var;
        this.f379191l = pVar;
        this.f379192m = oVar;
        this.f379193n = hVar;
        this.f379194o = gVar2;
        this.f379195p = o0Var;
        this.f379196q = eVar;
        this.f379197r = dVar;
        this.f379198s = config;
        this.f379199t = z16;
        this.f379200u = z17;
        this.f379201v = z18;
        this.f379202w = z19;
        this.f379203x = bVar2;
        this.f379204y = bVar3;
        this.f379205z = bVar4;
        this.A = num;
        this.B = drawable;
        this.C = num2;
        this.D = drawable2;
        this.E = num3;
        this.F = drawable3;
        this.G = dVar2;
        this.H = cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (kotlin.jvm.internal.o.b(this.f379180a, jVar.f379180a) && kotlin.jvm.internal.o.b(this.f379181b, jVar.f379181b) && kotlin.jvm.internal.o.b(this.f379182c, jVar.f379182c) && kotlin.jvm.internal.o.b(this.f379183d, jVar.f379183d) && kotlin.jvm.internal.o.b(this.f379184e, jVar.f379184e) && kotlin.jvm.internal.o.b(this.f379185f, jVar.f379185f) && ((Build.VERSION.SDK_INT < 26 || kotlin.jvm.internal.o.b(this.f379186g, jVar.f379186g)) && kotlin.jvm.internal.o.b(this.f379187h, jVar.f379187h) && kotlin.jvm.internal.o.b(this.f379188i, jVar.f379188i) && kotlin.jvm.internal.o.b(this.f379189j, jVar.f379189j) && kotlin.jvm.internal.o.b(this.f379190k, jVar.f379190k) && kotlin.jvm.internal.o.b(this.f379191l, jVar.f379191l) && kotlin.jvm.internal.o.b(this.f379192m, jVar.f379192m) && kotlin.jvm.internal.o.b(this.f379193n, jVar.f379193n) && this.f379194o == jVar.f379194o && kotlin.jvm.internal.o.b(this.f379195p, jVar.f379195p) && kotlin.jvm.internal.o.b(this.f379196q, jVar.f379196q) && this.f379197r == jVar.f379197r && this.f379198s == jVar.f379198s && this.f379199t == jVar.f379199t && this.f379200u == jVar.f379200u && this.f379201v == jVar.f379201v && this.f379202w == jVar.f379202w && this.f379203x == jVar.f379203x && this.f379204y == jVar.f379204y && this.f379205z == jVar.f379205z && kotlin.jvm.internal.o.b(this.A, jVar.A) && kotlin.jvm.internal.o.b(this.B, jVar.B) && kotlin.jvm.internal.o.b(this.C, jVar.C) && kotlin.jvm.internal.o.b(this.D, jVar.D) && kotlin.jvm.internal.o.b(this.E, jVar.E) && kotlin.jvm.internal.o.b(this.F, jVar.F) && kotlin.jvm.internal.o.b(this.G, jVar.G) && kotlin.jvm.internal.o.b(this.H, jVar.H))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.f379180a.hashCode() * 31) + this.f379181b.hashCode()) * 31;
        x6.b bVar = this.f379182c;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        i iVar = this.f379183d;
        int iHashCode3 = (iHashCode2 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        MemoryCache$Key memoryCache$Key = this.f379184e;
        int iHashCode4 = (iHashCode3 + (memoryCache$Key == null ? 0 : memoryCache$Key.hashCode())) * 31;
        MemoryCache$Key memoryCache$Key2 = this.f379185f;
        int iHashCode5 = (iHashCode4 + (memoryCache$Key2 == null ? 0 : memoryCache$Key2.hashCode())) * 31;
        ColorSpace colorSpace = this.f379186g;
        int iHashCode6 = (iHashCode5 + (colorSpace == null ? 0 : colorSpace.hashCode())) * 31;
        oh5.l lVar = this.f379187h;
        int iHashCode7 = (iHashCode6 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        o6.g gVar = this.f379188i;
        int iHashCode8 = (((((((((((((((((((((((((((((((((((iHashCode7 + (gVar == null ? 0 : gVar.hashCode())) * 31) + this.f379189j.hashCode()) * 31) + this.f379190k.hashCode()) * 31) + this.f379191l.hashCode()) * 31) + this.f379192m.hashCode()) * 31) + this.f379193n.hashCode()) * 31) + this.f379194o.hashCode()) * 31) + this.f379195p.hashCode()) * 31) + this.f379196q.hashCode()) * 31) + this.f379197r.hashCode()) * 31) + this.f379198s.hashCode()) * 31) + Boolean.hashCode(this.f379199t)) * 31) + Boolean.hashCode(this.f379200u)) * 31) + Boolean.hashCode(this.f379201v)) * 31) + Boolean.hashCode(this.f379202w)) * 31) + this.f379203x.hashCode()) * 31) + this.f379204y.hashCode()) * 31) + this.f379205z.hashCode()) * 31;
        Integer num = this.A;
        int iIntValue = (iHashCode8 + (num == null ? 0 : num.intValue())) * 31;
        Drawable drawable = this.B;
        int iHashCode9 = (iIntValue + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num2 = this.C;
        int iIntValue2 = (iHashCode9 + (num2 == null ? 0 : num2.intValue())) * 31;
        Drawable drawable2 = this.D;
        int iHashCode10 = (iIntValue2 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Integer num3 = this.E;
        int iIntValue3 = (iHashCode10 + (num3 == null ? 0 : num3.intValue())) * 31;
        Drawable drawable3 = this.F;
        return ((((iIntValue3 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.G.hashCode()) * 31) + this.H.hashCode();
    }

    public String toString() {
        return "ImageRequest(context=" + this.f379180a + ", data=" + this.f379181b + ", target=" + this.f379182c + ", listener=" + this.f379183d + ", memoryCacheKey=" + this.f379184e + ", placeholderMemoryCacheKey=" + this.f379185f + ", colorSpace=" + this.f379186g + ", fetcher=" + this.f379187h + ", decoder=" + this.f379188i + ", transformations=" + this.f379189j + ", headers=" + this.f379190k + ", parameters=" + this.f379191l + ", lifecycle=" + this.f379192m + ", sizeResolver=" + this.f379193n + ", scale=" + this.f379194o + ", dispatcher=" + this.f379195p + ", transition=" + this.f379196q + ", precision=" + this.f379197r + ", bitmapConfig=" + this.f379198s + ", allowConversionToBitmap=" + this.f379199t + ", allowHardware=" + this.f379200u + ", allowRgb565=" + this.f379201v + ", premultipliedAlpha=" + this.f379202w + ", memoryCachePolicy=" + this.f379203x + ", diskCachePolicy=" + this.f379204y + ", networkCachePolicy=" + this.f379205z + ", placeholderResId=" + this.A + ", placeholderDrawable=" + this.B + ", errorResId=" + this.C + ", errorDrawable=" + this.D + ", fallbackResId=" + this.E + ", fallbackDrawable=" + this.F + ", defined=" + this.G + ", defaults=" + this.H + ')';
    }
}
