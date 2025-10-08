package v6;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: m */
    public static final c f379123m;

    /* renamed from: a */
    public final o0 f379124a;

    /* renamed from: b */
    public final y6.e f379125b;

    /* renamed from: c */
    public final w6.d f379126c;

    /* renamed from: d */
    public final Bitmap.Config f379127d;

    /* renamed from: e */
    public final boolean f379128e;

    /* renamed from: f */
    public final boolean f379129f;

    /* renamed from: g */
    public final Drawable f379130g;

    /* renamed from: h */
    public final Drawable f379131h;

    /* renamed from: i */
    public final Drawable f379132i;

    /* renamed from: j */
    public final b f379133j;

    /* renamed from: k */
    public final b f379134k;

    /* renamed from: l */
    public final b f379135l;

    static {
        o0 o0Var = p1.f293216c;
        int i16 = y6.e.f430138a;
        y6.d dVar = y6.d.f430137b;
        w6.d dVar2 = w6.d.AUTOMATIC;
        Bitmap.Config config = Build.VERSION.SDK_INT >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        b bVar = b.ENABLED;
        f379123m = new c(o0Var, dVar, dVar2, config, true, false, null, null, null, bVar, bVar, bVar);
    }

    public c(o0 dispatcher, y6.e transition, w6.d precision, Bitmap.Config bitmapConfig, boolean z16, boolean z17, Drawable drawable, Drawable drawable2, Drawable drawable3, b memoryCachePolicy, b diskCachePolicy, b networkCachePolicy) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(transition, "transition");
        kotlin.jvm.internal.o.g(precision, "precision");
        kotlin.jvm.internal.o.g(bitmapConfig, "bitmapConfig");
        kotlin.jvm.internal.o.g(memoryCachePolicy, "memoryCachePolicy");
        kotlin.jvm.internal.o.g(diskCachePolicy, "diskCachePolicy");
        kotlin.jvm.internal.o.g(networkCachePolicy, "networkCachePolicy");
        this.f379124a = dispatcher;
        this.f379125b = transition;
        this.f379126c = precision;
        this.f379127d = bitmapConfig;
        this.f379128e = z16;
        this.f379129f = z17;
        this.f379130g = drawable;
        this.f379131h = drawable2;
        this.f379132i = drawable3;
        this.f379133j = memoryCachePolicy;
        this.f379134k = diskCachePolicy;
        this.f379135l = networkCachePolicy;
    }

    public static c a(c cVar, o0 o0Var, y6.e eVar, w6.d dVar, Bitmap.Config config, boolean z16, boolean z17, Drawable drawable, Drawable drawable2, Drawable drawable3, b bVar, b bVar2, b bVar3, int i16, Object obj) {
        o0 dispatcher = (i16 & 1) != 0 ? cVar.f379124a : o0Var;
        y6.e transition = (i16 & 2) != 0 ? cVar.f379125b : eVar;
        w6.d precision = (i16 & 4) != 0 ? cVar.f379126c : dVar;
        Bitmap.Config bitmapConfig = (i16 & 8) != 0 ? cVar.f379127d : config;
        boolean z18 = (i16 & 16) != 0 ? cVar.f379128e : z16;
        boolean z19 = (i16 & 32) != 0 ? cVar.f379129f : z17;
        Drawable drawable4 = (i16 & 64) != 0 ? cVar.f379130g : drawable;
        Drawable drawable5 = (i16 & 128) != 0 ? cVar.f379131h : drawable2;
        Drawable drawable6 = (i16 & 256) != 0 ? cVar.f379132i : drawable3;
        b memoryCachePolicy = (i16 & 512) != 0 ? cVar.f379133j : bVar;
        b diskCachePolicy = (i16 & 1024) != 0 ? cVar.f379134k : bVar2;
        b networkCachePolicy = (i16 & 2048) != 0 ? cVar.f379135l : bVar3;
        cVar.getClass();
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(transition, "transition");
        kotlin.jvm.internal.o.g(precision, "precision");
        kotlin.jvm.internal.o.g(bitmapConfig, "bitmapConfig");
        kotlin.jvm.internal.o.g(memoryCachePolicy, "memoryCachePolicy");
        kotlin.jvm.internal.o.g(diskCachePolicy, "diskCachePolicy");
        kotlin.jvm.internal.o.g(networkCachePolicy, "networkCachePolicy");
        return new c(dispatcher, transition, precision, bitmapConfig, z18, z19, drawable4, drawable5, drawable6, memoryCachePolicy, diskCachePolicy, networkCachePolicy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (kotlin.jvm.internal.o.b(this.f379124a, cVar.f379124a) && kotlin.jvm.internal.o.b(this.f379125b, cVar.f379125b) && this.f379126c == cVar.f379126c && this.f379127d == cVar.f379127d && this.f379128e == cVar.f379128e && this.f379129f == cVar.f379129f && kotlin.jvm.internal.o.b(this.f379130g, cVar.f379130g) && kotlin.jvm.internal.o.b(this.f379131h, cVar.f379131h) && kotlin.jvm.internal.o.b(this.f379132i, cVar.f379132i) && this.f379133j == cVar.f379133j && this.f379134k == cVar.f379134k && this.f379135l == cVar.f379135l) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f379124a.hashCode() * 31) + this.f379125b.hashCode()) * 31) + this.f379126c.hashCode()) * 31) + this.f379127d.hashCode()) * 31) + Boolean.hashCode(this.f379128e)) * 31) + Boolean.hashCode(this.f379129f)) * 31;
        Drawable drawable = this.f379130g;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.f379131h;
        int iHashCode3 = (iHashCode2 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Drawable drawable3 = this.f379132i;
        return ((((((iHashCode3 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.f379133j.hashCode()) * 31) + this.f379134k.hashCode()) * 31) + this.f379135l.hashCode();
    }

    public String toString() {
        return "DefaultRequestOptions(dispatcher=" + this.f379124a + ", transition=" + this.f379125b + ", precision=" + this.f379126c + ", bitmapConfig=" + this.f379127d + ", allowHardware=" + this.f379128e + ", allowRgb565=" + this.f379129f + ", placeholder=" + this.f379130g + ", error=" + this.f379131h + ", fallback=" + this.f379132i + ", memoryCachePolicy=" + this.f379133j + ", diskCachePolicy=" + this.f379134k + ", networkCachePolicy=" + this.f379135l + ')';
    }
}
