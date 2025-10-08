package q03;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public String f332076a = null;

    /* renamed from: b, reason: collision with root package name */
    public String f332077b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f332078c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f332079d = null;

    /* renamed from: e, reason: collision with root package name */
    public String f332080e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f332081f = null;

    /* renamed from: g, reason: collision with root package name */
    public String f332082g = null;

    public final s a(String str) {
        if (str != null) {
            lf0.g gVar = new lf0.g(str);
            String str2 = null;
            this.f332076a = gVar.optString("type", null);
            this.f332077b = gVar.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, null);
            this.f332078c = gVar.optString("desc", null);
            this.f332079d = gVar.optString("icon", null);
            this.f332080e = gVar.optString("thumbImg", null);
            this.f332081f = gVar.optString(WxaLiteAppInfo.KEY_EXTRA_DATA, null);
            String strOptString = gVar.optString("key", null);
            if (strOptString != null) {
                if (Boolean.valueOf(strOptString.length() > 0).booleanValue()) {
                    str2 = strOptString;
                }
            }
            this.f332082g = str2;
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f332076a, sVar.f332076a) && kotlin.jvm.internal.o.b(this.f332077b, sVar.f332077b) && kotlin.jvm.internal.o.b(this.f332078c, sVar.f332078c) && kotlin.jvm.internal.o.b(this.f332079d, sVar.f332079d) && kotlin.jvm.internal.o.b(this.f332080e, sVar.f332080e) && kotlin.jvm.internal.o.b(this.f332081f, sVar.f332081f) && kotlin.jvm.internal.o.b(this.f332082g, sVar.f332082g);
    }

    public int hashCode() {
        String str = this.f332076a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f332077b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f332078c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f332079d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f332080e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f332081f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f332082g;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "LiteAppTasksParams(type=" + this.f332076a + ", title=" + this.f332077b + ", desc=" + this.f332078c + ", icon=" + this.f332079d + ", thumbImg=" + this.f332080e + ", extraData=" + this.f332081f + ", key=" + this.f332082g + ')';
    }
}
