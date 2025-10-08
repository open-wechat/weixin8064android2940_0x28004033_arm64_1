package s;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketAddress;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import l.p;
import l.t;
import l.w;

/* loaded from: classes11.dex */
public class b extends mb5.c {

    /* renamed from: i */
    public final SocketChannel f351231i;

    /* renamed from: j */
    public final SocketAddress f351232j;

    /* renamed from: k */
    public ByteBuffer f351233k;

    /* renamed from: l */
    public StringBuilder f351234l;

    /* renamed from: m */
    public ByteBuffer f351235m;

    /* renamed from: n */
    public final l.m f351236n;

    /* renamed from: o */
    public final /* synthetic */ c f351237o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, t tVar, p pVar, mb5.c cVar2) throws Exception {
        super(cVar, tVar, pVar, cVar2);
        this.f351237o = cVar;
        this.f351231i = null;
        this.f351232j = null;
        this.f351233k = null;
        this.f351234l = null;
        this.f351235m = null;
        this.f351236n = new a(this);
        if (3 == this.f303810a) {
            return;
        }
        Selector selector = this.f303811b.f294801g;
        if (selector == null) {
            throw new IllegalArgumentException("selector".concat(" can not be null"));
        }
        try {
            try {
                SocketChannel socketChannelOpen = SocketChannel.open();
                this.f351231i = socketChannelOpen;
                g.b.b(cVar.i() + "%s opened", socketChannelOpen);
                try {
                    socketChannelOpen.configureBlocking(false);
                    try {
                        SelectionKey selectionKeyRegister = socketChannelOpen.register(selector, 13);
                        this.f303813d = selectionKeyRegister;
                        selectionKeyRegister.attach(socketChannelOpen);
                        this.f303810a = 1;
                        SocketAddress socketAddressG = cVar.g(this.f303811b.f294795a.f294823d, cVar.f351238b);
                        this.f351232j = socketAddressG;
                        if (socketAddressG == null) {
                            g.b.b(cVar.i() + "get target socket address failed", new Object[0]);
                            this.f303814e.f303799i = 1006;
                            b();
                        }
                    } catch (Exception e16) {
                        mb5.a aVar = this.f303814e;
                        aVar.f303799i = 1005;
                        aVar.f303800m = e16.getMessage();
                        throw e16;
                    }
                } catch (Exception e17) {
                    mb5.a aVar2 = this.f303814e;
                    aVar2.f303799i = 1004;
                    aVar2.f303800m = e17.getMessage();
                    throw e17;
                }
            } catch (Exception e18) {
                mb5.a aVar3 = this.f303814e;
                aVar3.f303799i = 1001;
                aVar3.f303800m = e18.getMessage();
                throw e18;
            }
        } catch (Exception e19) {
            g.b.a(3, e19, cVar.i() + "create socket channel failed", new Object[0]);
            b();
        }
    }

    @Override // mb5.c
    public int c() throws IOException {
        c cVar = this.f351237o;
        try {
            g.b.b(cVar.i() + "connect start", new Object[0]);
            this.f351231i.connect(this.f351232j);
            return 0;
        } catch (Exception e16) {
            g.b.a(3, e16, cVar.i() + "connect failed", new Object[0]);
            b();
            mb5.a aVar = this.f303814e;
            aVar.f303799i = 11001;
            aVar.f303800m = e16.getMessage();
            return 1;
        }
    }

    @Override // mb5.c
    public int d() throws IOException {
        String str;
        w wVar = this.f303811b.f294795a;
        String str2 = wVar.f294823d;
        String str3 = wVar.f294834o;
        n nVar = (n) wVar.f294824e;
        c cVar = this.f351237o;
        String strF = cVar.f(str2, str3, nVar);
        boolean zIsEmpty = TextUtils.isEmpty(strF);
        mb5.a aVar = this.f303814e;
        if (zIsEmpty) {
            aVar.f303799i = 1007;
            b();
            return 1;
        }
        if (TextUtils.isEmpty(strF)) {
            throw new IllegalArgumentException("urlStr".concat(" can not be empty"));
        }
        try {
            URL url = new URL(strF);
            String host = url.getHost();
            str = "GET " + url.getFile() + " HTTP/1.1\r\nConnection: keep-alive\r\nHost: " + host + "\r\n\r\n";
        } catch (MalformedURLException unused) {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            aVar.f303799i = 1008;
            b();
            return 1;
        }
        try {
            g.b.d(cVar.i() + "send httpReq:{\n%s}", str);
            g.b.b(cVar.i() + "lookup send byUrl: %s", strF);
            if (this.f351235m == null) {
                this.f351235m = ByteBuffer.wrap(str.getBytes(rv.f32703b));
            }
            ByteBuffer byteBuffer = this.f351235m;
            int i16 = 0;
            while (byteBuffer.hasRemaining()) {
                int iWrite = this.f351231i.write(byteBuffer);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(cVar.i());
                sb6.append("send request count:");
                i16++;
                sb6.append(i16);
                sb6.append(", res:");
                sb6.append(iWrite);
                g.b.b(sb6.toString(), new Object[0]);
                if (iWrite <= 0) {
                    break;
                }
            }
            if (byteBuffer.hasRemaining()) {
                g.b.b(cVar.i() + "send request has remaining, try again", new Object[0]);
                return 2;
            }
            this.f351235m = null;
            this.f303813d.interestOps(1);
            g.b.b(cVar.i() + "send request finish", new Object[0]);
            return 0;
        } catch (Exception e16) {
            g.b.a(3, e16, cVar.i() + "send request failed, for exception", new Object[0]);
            b();
            aVar.f303799i = 21001;
            aVar.f303800m = e16.getMessage();
            return 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00db A[EDGE_INSN: B:120:0x00db->B:83:0x00db BREAK  A[LOOP:0: B:72:0x0043->B:125:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[LOOP:0: B:72:0x0043->B:125:?, LOOP_END, SYNTHETIC] */
    @Override // mb5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t.a e() throws java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b.e():t.a");
    }
}
