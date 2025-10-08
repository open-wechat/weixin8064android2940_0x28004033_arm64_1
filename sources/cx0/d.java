package cx0;

import com.tencent.mm.sdk.platformtools.a2;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final InetAddress f206672a;

    /* renamed from: b, reason: collision with root package name */
    public final int f206673b;

    /* renamed from: c, reason: collision with root package name */
    public final int f206674c;

    public d(InetAddress inetAddress, int i16, int i17) {
        this.f206672a = inetAddress;
        this.f206673b = i16;
        this.f206674c = i17;
    }

    public static d a(String str) throws UnknownHostException {
        String[] strArrSplit;
        if (str != null && (strArrSplit = str.split(":")) != null && strArrSplit.length == 3) {
            try {
                String str2 = strArrSplit[0];
                if (!a2.a(str2) && !a2.b(str2)) {
                    throw new UnknownHostException("invalid ipv4 or ipv6 dotted string");
                }
                InetAddress byName = InetAddress.getByName(str2);
                return new d(byName, Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]));
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.InAddress", "exception:%s", c4.c(e16));
            }
        }
        return null;
    }

    public String toString() {
        int i16 = this.f206674c;
        return this.f206672a.getHostAddress() + ":" + this.f206673b + "(" + (i16 == 2 ? "dns" : i16 == 3 ? "svrdns" : i16 == 4 ? "waphc" : i16 == 5 ? "newdns" : i16 == 6 ? "auth" : i16 == 7 ? "debug" : "hc") + ")";
    }
}
