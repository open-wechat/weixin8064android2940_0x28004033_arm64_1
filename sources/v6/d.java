package v6;

import android.graphics.Bitmap;
import kotlinx.coroutines.o0;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.o f379136a;

    /* renamed from: b, reason: collision with root package name */
    public final w6.h f379137b;

    /* renamed from: c, reason: collision with root package name */
    public final w6.g f379138c;

    /* renamed from: d, reason: collision with root package name */
    public final o0 f379139d;

    /* renamed from: e, reason: collision with root package name */
    public final y6.e f379140e;

    /* renamed from: f, reason: collision with root package name */
    public final w6.d f379141f;

    /* renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f379142g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f379143h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f379144i;

    /* renamed from: j, reason: collision with root package name */
    public final b f379145j;

    /* renamed from: k, reason: collision with root package name */
    public final b f379146k;

    /* renamed from: l, reason: collision with root package name */
    public final b f379147l;

    public d(androidx.lifecycle.o oVar, w6.h hVar, w6.g gVar, o0 o0Var, y6.e eVar, w6.d dVar, Bitmap.Config config, Boolean bool, Boolean bool2, b bVar, b bVar2, b bVar3) {
        this.f379136a = oVar;
        this.f379137b = hVar;
        this.f379138c = gVar;
        this.f379139d = o0Var;
        this.f379140e = eVar;
        this.f379141f = dVar;
        this.f379142g = config;
        this.f379143h = bool;
        this.f379144i = bool2;
        this.f379145j = bVar;
        this.f379146k = bVar2;
        this.f379147l = bVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (kotlin.jvm.internal.o.b(this.f379136a, dVar.f379136a) && kotlin.jvm.internal.o.b(this.f379137b, dVar.f379137b) && this.f379138c == dVar.f379138c && kotlin.jvm.internal.o.b(this.f379139d, dVar.f379139d) && kotlin.jvm.internal.o.b(this.f379140e, dVar.f379140e) && this.f379141f == dVar.f379141f && this.f379142g == dVar.f379142g && kotlin.jvm.internal.o.b(this.f379143h, dVar.f379143h) && kotlin.jvm.internal.o.b(this.f379144i, dVar.f379144i) && this.f379145j == dVar.f379145j && this.f379146k == dVar.f379146k && this.f379147l == dVar.f379147l) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        androidx.lifecycle.o oVar = this.f379136a;
        int iHashCode = (oVar == null ? 0 : oVar.hashCode()) * 31;
        w6.h hVar = this.f379137b;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        w6.g gVar = this.f379138c;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        o0 o0Var = this.f379139d;
        int iHashCode4 = (iHashCode3 + (o0Var == null ? 0 : o0Var.hashCode())) * 31;
        y6.e eVar = this.f379140e;
        int iHashCode5 = (iHashCode4 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        w6.d dVar = this.f379141f;
        int iHashCode6 = (iHashCode5 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        Bitmap.Config config = this.f379142g;
        int iHashCode7 = (iHashCode6 + (config == null ? 0 : config.hashCode())) * 31;
        Boolean bool = this.f379143h;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f379144i;
        int iHashCode9 = (iHashCode8 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        b bVar = this.f379145j;
        int iHashCode10 = (iHashCode9 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        b bVar2 = this.f379146k;
        int iHashCode11 = (iHashCode10 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        b bVar3 = this.f379147l;
        return iHashCode11 + (bVar3 != null ? bVar3.hashCode() : 0);
    }

    public String toString() {
        return "DefinedRequestOptions(lifecycle=" + this.f379136a + ", sizeResolver=" + this.f379137b + ", scale=" + this.f379138c + ", dispatcher=" + this.f379139d + ", transition=" + this.f379140e + ", precision=" + this.f379141f + ", bitmapConfig=" + this.f379142g + ", allowHardware=" + this.f379143h + ", allowRgb565=" + this.f379144i + ", memoryCachePolicy=" + this.f379145j + ", diskCachePolicy=" + this.f379146k + ", networkCachePolicy=" + this.f379147l + ')';
    }
}
