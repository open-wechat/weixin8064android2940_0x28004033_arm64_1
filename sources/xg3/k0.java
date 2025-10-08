package xg3;

import android.util.SparseArray;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class k0 {

    /* renamed from: g */
    public static final String f423471g = w9.a(R.string.fyy);

    /* renamed from: h */
    public static SparseArray f423472h;

    /* renamed from: b */
    public z f423474b;

    /* renamed from: c */
    public i f423475c;

    /* renamed from: d */
    public s f423476d;

    /* renamed from: a */
    public final Map f423473a = new HashMap();

    /* renamed from: e */
    public final Map f423477e = new HashMap();

    /* renamed from: f */
    public final Map f423478f = new HashMap();

    static {
        w9.a(R.string.fyy);
        f423472h = null;
    }

    public k0() {
        f();
    }

    public static int a(k0 k0Var, ug3.l lVar) {
        k0Var.getClass();
        boolean z16 = lVar.f372896c.f372893c;
        ug3.j jVar = lVar.f372900g;
        if (!z16) {
            jVar.d(lVar.f372898e.f372906c, null);
            return 0;
        }
        ug3.o oVar = lVar.f372898e;
        Map map = lVar.f372899f;
        if (map == null) {
            jVar.b(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR, "format error");
            return TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR;
        }
        int iO = x8.O((String) map.get(".Response.error.code"), 0);
        if (iO == 0) {
            jVar.d(oVar.f372906c, lVar.f372899f);
            return 0;
        }
        jVar.b(iO, k0Var.e(iO, (String) lVar.f372899f.get(".Response.error.message")));
        return iO;
    }

    public static String c() {
        return "https://" + f423471g;
    }

    public void b(long j16) {
        Map map = this.f423478f;
        j0 j0Var = (j0) ((HashMap) map).get(Long.valueOf(j16));
        if (j0Var != null) {
            j0Var.onCancelled();
            j0Var.cancel(true);
        }
        ((HashMap) map).remove(Long.valueOf(j16));
        ((HashMap) this.f423477e).remove(Long.valueOf(j16));
    }

    public String d() {
        String str;
        StringBuilder sb6 = new StringBuilder();
        synchronized (vj0.b.class) {
            str = vj0.b.D() + "mail/";
        }
        sb6.append(str);
        sb6.append("attach/");
        String string = sb6.toString();
        w6.v(string);
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String e(int r2, java.lang.String r3) {
        /*
            r1 = this;
            r0 = -7
            if (r2 == r0) goto L2c
            r0 = -6
            if (r2 == r0) goto L28
            r0 = -4
            if (r2 == r0) goto L24
            r0 = -3
            if (r2 == r0) goto L24
            r0 = -1
            if (r2 == r0) goto L20
            switch(r2) {
                case -105: goto L28;
                case -104: goto L1c;
                case -103: goto L18;
                case -102: goto L14;
                default: goto L12;
            }
        L12:
            r2 = 0
            goto L2f
        L14:
            r2 = 2131773213(0x7f10471d, float:1.9177807E38)
            goto L2f
        L18:
            r2 = 2131773214(0x7f10471e, float:1.917781E38)
            goto L2f
        L1c:
            r2 = 2131773215(0x7f10471f, float:1.9177811E38)
            goto L2f
        L20:
            r2 = 2131773211(0x7f10471b, float:1.9177803E38)
            goto L2f
        L24:
            r2 = 2131773216(0x7f104720, float:1.9177813E38)
            goto L2f
        L28:
            r2 = 2131773217(0x7f104721, float:1.9177815E38)
            goto L2f
        L2c:
            r2 = 2131773218(0x7f104722, float:1.9177817E38)
        L2f:
            if (r2 != 0) goto L32
            return r3
        L32:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r2 = is4.a.r(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xg3.k0.e(int, java.lang.String):java.lang.String");
    }

    public void f() {
        HashMap map = (HashMap) this.f423478f;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((j0) it.next()).cancel(true);
        }
        map.clear();
        ((HashMap) this.f423477e).clear();
        ((HashMap) this.f423473a).clear();
        String str = ((IPCString) com.tencent.mm.ipcinvoker.d0.f(a3.f181961b, new IPCVoid(), wg3.c.class)).f64406d;
        if (x8.K0(str)) {
            z zVar = new z("wcf://mailapp/addr/mail_address/addrpage");
            this.f423474b = zVar;
            zVar.f423556b.a();
        } else {
            this.f423474b = new z("wcf://mailapp/addr/mail_address/" + str + "/addrpage");
        }
        this.f423475c = new i("wcf://mailapp/draft/");
        this.f423476d = new s("wcf://mailapp/http/", 0);
    }

    public final long g(String str, int i16, Map map, ug3.p pVar, ug3.k kVar, ug3.j jVar) throws SocketException {
        String hostAddress;
        if (map == null) {
            map = new HashMap();
        }
        map.put("appname", "qqmail_weixin");
        map.put("f", "xml");
        map.put("charset", ProtocolPackage.ServerEncoding);
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            loop0: while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        hostAddress = inetAddressNextElement.getHostAddress();
                        break loop0;
                    }
                }
            }
        } catch (SocketException | Exception unused) {
        }
        hostAddress = null;
        map.put("clientip", hostAddress);
        ug3.l lVar = new ug3.l(c() + str, new ug3.n(i16, map, this.f423473a, pVar), jVar);
        lVar.f372896c = kVar;
        x3.h(new h0(this, lVar));
        return lVar.f372894a;
    }
}
