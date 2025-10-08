package ia1;

import java.util.ArrayList;
import java.util.Iterator;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* loaded from: classes8.dex */
public class i0 implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HostnameVerifier f268754a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f268755b;

    public i0(HostnameVerifier hostnameVerifier, ArrayList arrayList) {
        this.f268754a = hostnameVerifier;
        this.f268755b = arrayList;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        boolean z16;
        if (this.f268754a.verify(str, sSLSession)) {
            return true;
        }
        ArrayList arrayList = this.f268755b;
        if (arrayList == null || str == null) {
            z16 = true;
            break;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).contains(str)) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        return z16;
    }
}
