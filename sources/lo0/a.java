package lo0;

import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final MJAssetInfo f298872a;

    /* renamed from: b, reason: collision with root package name */
    public final int f298873b;

    /* renamed from: c, reason: collision with root package name */
    public final int f298874c;

    public a(MJAssetInfo assetInfo, int i16, int i17) {
        o.g(assetInfo, "assetInfo");
        this.f298872a = assetInfo;
        this.f298873b = i16;
        this.f298874c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f298872a, aVar.f298872a) && this.f298873b == aVar.f298873b && this.f298874c == aVar.f298874c;
    }

    public int hashCode() {
        return (((this.f298872a.hashCode() * 31) + Integer.hashCode(this.f298873b)) * 31) + Integer.hashCode(this.f298874c);
    }

    public String toString() {
        return "MCMediaFile(assetInfo=" + this.f298872a + ", width=" + this.f298873b + ", height=" + this.f298874c + ')';
    }
}
