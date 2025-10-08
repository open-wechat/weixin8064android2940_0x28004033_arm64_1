package sq0;

import com.tencent.maas.instamovie.MJExportSettings;
import kotlin.jvm.internal.o;
import zn0.g;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final g f357911a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f357912b;

    /* renamed from: c, reason: collision with root package name */
    public final MJExportSettings f357913c;

    public a(g gVar, boolean z16, MJExportSettings exportSettings) {
        o.g(exportSettings, "exportSettings");
        this.f357911a = gVar;
        this.f357912b = z16;
        this.f357913c = exportSettings;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f357911a, aVar.f357911a) && this.f357912b == aVar.f357912b && o.b(this.f357913c, aVar.f357913c);
    }

    public int hashCode() {
        g gVar = this.f357911a;
        return ((((gVar == null ? 0 : gVar.hashCode()) * 31) + Boolean.hashCode(this.f357912b)) * 31) + this.f357913c.hashCode();
    }

    public String toString() {
        return "ExportParams(postSource=" + this.f357911a + ", useFinderPostProcess=" + this.f357912b + ", exportSettings=" + this.f357913c + ')';
    }
}
