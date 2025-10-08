package ia1;

import android.net.nsd.NsdServiceInfo;
import android.util.Base64;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f268796a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final String f268797b;

    /* renamed from: c, reason: collision with root package name */
    public final String f268798c;

    /* renamed from: d, reason: collision with root package name */
    public final String f268799d;

    /* renamed from: e, reason: collision with root package name */
    public final int f268800e;

    public n1(NsdServiceInfo nsdServiceInfo) {
        InetAddress host = nsdServiceInfo.getHost();
        if (host != null) {
            this.f268799d = host.getHostAddress();
        }
        this.f268800e = nsdServiceInfo.getPort();
        this.f268797b = nsdServiceInfo.getServiceName();
        this.f268798c = nsdServiceInfo.getServiceType();
        Map<String, byte[]> attributes = nsdServiceInfo.getAttributes();
        if (attributes != null) {
            for (String str : attributes.keySet()) {
                byte[] bArr = attributes.get(str);
                if (bArr != null) {
                    this.f268796a.put(str, new String(Base64.encode(bArr, 2)));
                }
            }
        }
    }
}
