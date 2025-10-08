package ls0;

/* loaded from: classes6.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f299445a;

    /* renamed from: b, reason: collision with root package name */
    public String f299446b;

    /* renamed from: c, reason: collision with root package name */
    public final String f299447c;

    /* renamed from: d, reason: collision with root package name */
    public final String f299448d;

    /* renamed from: e, reason: collision with root package name */
    public String f299449e;

    /* renamed from: f, reason: collision with root package name */
    public final String f299450f;

    public b0(String outputVideoPath, String coverImagePath, String templateId, String str, String str2, String str3, int i16, kotlin.jvm.internal.i iVar) {
        coverImagePath = (i16 & 2) != 0 ? "" : coverImagePath;
        str = (i16 & 8) != 0 ? null : str;
        str2 = (i16 & 16) != 0 ? null : str2;
        str3 = (i16 & 32) != 0 ? null : str3;
        kotlin.jvm.internal.o.g(outputVideoPath, "outputVideoPath");
        kotlin.jvm.internal.o.g(coverImagePath, "coverImagePath");
        kotlin.jvm.internal.o.g(templateId, "templateId");
        this.f299445a = outputVideoPath;
        this.f299446b = coverImagePath;
        this.f299447c = templateId;
        this.f299448d = str;
        this.f299449e = str2;
        this.f299450f = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.o.b(this.f299445a, b0Var.f299445a) && kotlin.jvm.internal.o.b(this.f299446b, b0Var.f299446b) && kotlin.jvm.internal.o.b(this.f299447c, b0Var.f299447c) && kotlin.jvm.internal.o.b(this.f299448d, b0Var.f299448d) && kotlin.jvm.internal.o.b(this.f299449e, b0Var.f299449e) && kotlin.jvm.internal.o.b(this.f299450f, b0Var.f299450f);
    }

    public int hashCode() {
        int iHashCode = ((((this.f299445a.hashCode() * 31) + this.f299446b.hashCode()) * 31) + this.f299447c.hashCode()) * 31;
        String str = this.f299448d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f299449e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f299450f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MaasExportInfoHolder(outputVideoPath=" + this.f299445a + ", coverImagePath=" + this.f299446b + ", templateId=" + this.f299447c + ", musicId=" + this.f299448d + ", aiTaskId=" + this.f299449e + ", aiModelType=" + this.f299450f + ')';
    }
}
