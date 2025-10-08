package l7;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public class m extends ProxySelector {

    /* renamed from: d, reason: collision with root package name */
    public static final List f296309d = Arrays.asList(Proxy.NO_PROXY);

    /* renamed from: a, reason: collision with root package name */
    public final ProxySelector f296310a;

    /* renamed from: b, reason: collision with root package name */
    public final String f296311b;

    /* renamed from: c, reason: collision with root package name */
    public final int f296312c;

    public m(ProxySelector proxySelector, String str, int i16) {
        proxySelector.getClass();
        this.f296310a = proxySelector;
        str.getClass();
        this.f296311b = str;
        this.f296312c = i16;
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f296310a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List select(URI uri) {
        return this.f296311b.equals(uri.getHost()) && this.f296312c == uri.getPort() ? f296309d : this.f296310a.select(uri);
    }
}
