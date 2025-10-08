package r;

import java.net.SocketAddress;
import s.n;

/* loaded from: classes11.dex */
public final class a extends s.c {

    /* renamed from: d, reason: collision with root package name */
    public final s.d f341264d;

    public a(int i16) {
        super(i16);
        this.f341264d = null;
        this.f341264d = new b();
    }

    @Override // s.c
    public String e(String str, String str2) {
        return str;
    }

    @Override // s.c
    public String f(String str, String str2, n nVar) {
        String strB;
        int i16 = this.f351238b;
        if (i16 == 1) {
            strB = c.a.b(str2, nVar.f351256b, nVar.f351258d, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&token=%s");
        } else if (i16 == 2) {
            strB = c.a.b(str2, nVar.f351256b, nVar.f351258d, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&token=%s&type=aaaa");
        } else {
            if (i16 != 3) {
                throw new IllegalStateException("Unexpected value: " + i16);
            }
            strB = c.a.b(str2, nVar.f351256b, nVar.f351258d, "dn=%s&ip=%s&clientip=1&ttl=1&id=%s&token=%s&type=addrs");
        }
        return this.f341264d.b(str, strB);
    }

    @Override // s.c
    public SocketAddress g(String str, int i16) {
        return this.f341264d.c(str);
    }

    @Override // s.c
    public String h() {
        return "Https";
    }

    @Override // s.c
    public String i() {
        return "HttpsDns(" + this.f351238b + ")";
    }
}
