package s;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public SocketAddress f351240a = null;

    public abstract int a();

    public abstract String b(String str, String str2);

    public SocketAddress c(String str) {
        try {
            this.f351240a = new InetSocketAddress(InetAddress.getByName(str), a());
        } catch (Exception e16) {
            g.b.c("exception: %s", e16);
        }
        return this.f351240a;
    }
}
