package o6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import kotlin.jvm.internal.o;
import pl5.i0;
import v6.p;

/* loaded from: classes12.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f316774a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f316775b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorSpace f316776c;

    /* renamed from: d, reason: collision with root package name */
    public final w6.g f316777d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f316778e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f316779f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f316780g;

    /* renamed from: h, reason: collision with root package name */
    public final i0 f316781h;

    /* renamed from: i, reason: collision with root package name */
    public final p f316782i;

    /* renamed from: j, reason: collision with root package name */
    public final v6.b f316783j;

    /* renamed from: k, reason: collision with root package name */
    public final v6.b f316784k;

    /* renamed from: l, reason: collision with root package name */
    public final v6.b f316785l;

    public k(Context context, Bitmap.Config config, ColorSpace colorSpace, w6.g scale, boolean z16, boolean z17, boolean z18, i0 headers, p parameters, v6.b memoryCachePolicy, v6.b diskCachePolicy, v6.b networkCachePolicy) {
        o.g(context, "context");
        o.g(config, "config");
        o.g(scale, "scale");
        o.g(headers, "headers");
        o.g(parameters, "parameters");
        o.g(memoryCachePolicy, "memoryCachePolicy");
        o.g(diskCachePolicy, "diskCachePolicy");
        o.g(networkCachePolicy, "networkCachePolicy");
        this.f316774a = context;
        this.f316775b = config;
        this.f316776c = colorSpace;
        this.f316777d = scale;
        this.f316778e = z16;
        this.f316779f = z17;
        this.f316780g = z18;
        this.f316781h = headers;
        this.f316782i = parameters;
        this.f316783j = memoryCachePolicy;
        this.f316784k = diskCachePolicy;
        this.f316785l = networkCachePolicy;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (o.b(this.f316774a, kVar.f316774a) && this.f316775b == kVar.f316775b && ((Build.VERSION.SDK_INT < 26 || o.b(this.f316776c, kVar.f316776c)) && this.f316777d == kVar.f316777d && this.f316778e == kVar.f316778e && this.f316779f == kVar.f316779f && this.f316780g == kVar.f316780g && o.b(this.f316781h, kVar.f316781h) && o.b(this.f316782i, kVar.f316782i) && this.f316783j == kVar.f316783j && this.f316784k == kVar.f316784k && this.f316785l == kVar.f316785l)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((this.f316774a.hashCode() * 31) + this.f316775b.hashCode()) * 31;
        ColorSpace colorSpace = this.f316776c;
        return ((((((((((((((((((iHashCode + (colorSpace == null ? 0 : colorSpace.hashCode())) * 31) + this.f316777d.hashCode()) * 31) + Boolean.hashCode(this.f316778e)) * 31) + Boolean.hashCode(this.f316779f)) * 31) + Boolean.hashCode(this.f316780g)) * 31) + this.f316781h.hashCode()) * 31) + this.f316782i.hashCode()) * 31) + this.f316783j.hashCode()) * 31) + this.f316784k.hashCode()) * 31) + this.f316785l.hashCode();
    }

    public String toString() {
        return "Options(context=" + this.f316774a + ", config=" + this.f316775b + ", colorSpace=" + this.f316776c + ", scale=" + this.f316777d + ", allowInexactSize=" + this.f316778e + ", allowRgb565=" + this.f316779f + ", premultipliedAlpha=" + this.f316780g + ", headers=" + this.f316781h + ", parameters=" + this.f316782i + ", memoryCachePolicy=" + this.f316783j + ", diskCachePolicy=" + this.f316784k + ", networkCachePolicy=" + this.f316785l + ')';
    }
}
