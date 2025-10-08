package d4;

import android.util.Base64;
import java.util.List;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f208026a;

    /* renamed from: b, reason: collision with root package name */
    public final String f208027b;

    /* renamed from: c, reason: collision with root package name */
    public final String f208028c;

    /* renamed from: d, reason: collision with root package name */
    public final List f208029d;

    /* renamed from: e, reason: collision with root package name */
    public final String f208030e;

    public f(String str, String str2, String str3, List list) {
        str.getClass();
        this.f208026a = str;
        str2.getClass();
        this.f208027b = str2;
        str3.getClass();
        this.f208028c = str3;
        list.getClass();
        this.f208029d = list;
        this.f208030e = str + "-" + str2 + "-" + str3;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("FontRequest {mProviderAuthority: " + this.f208026a + ", mProviderPackage: " + this.f208027b + ", mQuery: " + this.f208028c + ", mCertificates:");
        int i16 = 0;
        while (true) {
            List list = this.f208029d;
            if (i16 >= list.size()) {
                sb6.append("}mCertificatesArray: 0");
                return sb6.toString();
            }
            sb6.append(" [");
            List list2 = (List) list.get(i16);
            for (int i17 = 0; i17 < list2.size(); i17++) {
                sb6.append(" \"");
                sb6.append(Base64.encodeToString((byte[]) list2.get(i17), 0));
                sb6.append("\"");
            }
            sb6.append(" ]");
            i16++;
        }
    }
}
