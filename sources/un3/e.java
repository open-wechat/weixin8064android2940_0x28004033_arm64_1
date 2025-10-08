package un3;

import com.tencent.qbar.ScanIdentifyReportInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f374417a;

    /* renamed from: b, reason: collision with root package name */
    public final int f374418b;

    /* renamed from: c, reason: collision with root package name */
    public final String f374419c;

    /* renamed from: d, reason: collision with root package name */
    public final int f374420d;

    /* renamed from: e, reason: collision with root package name */
    public final int f374421e;

    /* renamed from: f, reason: collision with root package name */
    public final String f374422f;

    /* renamed from: g, reason: collision with root package name */
    public final ScanIdentifyReportInfo f374423g;

    public e(int i16, int i17, String str, int i18, int i19, String str2, ScanIdentifyReportInfo scanIdentifyReportInfo) {
        this.f374417a = i16;
        this.f374418b = i17;
        this.f374419c = str;
        this.f374420d = i18;
        this.f374421e = i19;
        this.f374422f = str2;
        this.f374423g = scanIdentifyReportInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f374417a == eVar.f374417a && this.f374418b == eVar.f374418b && o.b(this.f374419c, eVar.f374419c) && this.f374420d == eVar.f374420d && this.f374421e == eVar.f374421e && o.b(this.f374422f, eVar.f374422f) && o.b(this.f374423g, eVar.f374423g);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f374417a) * 31) + Integer.hashCode(this.f374418b)) * 31;
        String str = this.f374419c;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.f374420d)) * 31) + Integer.hashCode(this.f374421e)) * 31;
        String str2 = this.f374422f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ScanIdentifyReportInfo scanIdentifyReportInfo = this.f374423g;
        return iHashCode3 + (scanIdentifyReportInfo != null ? scanIdentifyReportInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ScanCodeOcrReportRequest{getA8KeyScene: ");
        sb6.append(this.f374417a);
        sb6.append(", getA8KeyRequestId: ");
        sb6.append(this.f374418b);
        sb6.append(", codeContent: ");
        sb6.append(this.f374419c);
        sb6.append("}, codeType: ");
        sb6.append(this.f374420d);
        sb6.append(", scanSource: ");
        sb6.append(this.f374421e);
        sb6.append(", svrMsgId: ");
        sb6.append(this.f374422f);
        sb6.append(", identifyReportInfo.imagePath: ");
        ScanIdentifyReportInfo scanIdentifyReportInfo = this.f374423g;
        sb6.append(scanIdentifyReportInfo != null ? scanIdentifyReportInfo.f201863h : null);
        sb6.append('}');
        return sb6.toString();
    }
}
