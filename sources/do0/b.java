package do0;

import com.tencent.maas.moviecomposing.VocalAdjustmentParams;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f215115a;

    /* renamed from: b, reason: collision with root package name */
    public final String f215116b;

    /* renamed from: c, reason: collision with root package name */
    public final String f215117c;

    /* renamed from: d, reason: collision with root package name */
    public final VocalAdjustmentParams f215118d;

    public b(String str, String str2, String str3, VocalAdjustmentParams vocalAdjustmentParams) {
        this.f215115a = str;
        this.f215116b = str2;
        this.f215117c = str3;
        this.f215118d = vocalAdjustmentParams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f215115a, bVar.f215115a) && kotlin.jvm.internal.o.b(this.f215116b, bVar.f215116b) && kotlin.jvm.internal.o.b(this.f215117c, bVar.f215117c) && kotlin.jvm.internal.o.b(this.f215118d, bVar.f215118d);
    }

    public int hashCode() {
        String str = this.f215115a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f215116b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f215117c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VocalAdjustmentParams vocalAdjustmentParams = this.f215118d;
        return iHashCode3 + (vocalAdjustmentParams != null ? vocalAdjustmentParams.hashCode() : 0);
    }

    public String toString() {
        return "MJAudioResult(recordId=" + this.f215115a + ", audioFilePath=" + this.f215116b + ", silkFilePath=" + this.f215117c + ", boostParams=" + this.f215118d + ')';
    }
}
