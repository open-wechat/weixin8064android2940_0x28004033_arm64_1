package u21;

import android.util.Log;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.List;

/* loaded from: classes8.dex */
public class x {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f369172h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final y f369173a;

    /* renamed from: b, reason: collision with root package name */
    public i0 f369174b;

    /* renamed from: c, reason: collision with root package name */
    public List f369175c;

    /* renamed from: d, reason: collision with root package name */
    public InetSocketAddress f369176d;

    /* renamed from: e, reason: collision with root package name */
    public MulticastSocket f369177e;

    /* renamed from: f, reason: collision with root package name */
    public MulticastSocket f369178f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f369179g = false;

    public x(y yVar, List list, i0 i0Var, int i16) throws Exception {
        this.f369173a = yVar;
        this.f369174b = i0Var;
        this.f369175c = list;
        try {
            MulticastSocket multicastSocket = new MulticastSocket(i16);
            this.f369177e = multicastSocket;
            multicastSocket.setReuseAddress(true);
            this.f369177e.setReceiveBufferSize(32768);
            StringBuilder sb6 = new StringBuilder("Creating wildcard socketNotify (for receiving multicast datagrams) on port: ");
            int i17 = yVar.f369181b;
            sb6.append(i17);
            r21.b.b("x", sb6.toString());
            this.f369176d = new InetSocketAddress(yVar.f369180a, i17);
            MulticastSocket multicastSocket2 = new MulticastSocket(i17);
            this.f369178f = multicastSocket2;
            multicastSocket2.setReuseAddress(true);
            this.f369178f.setReceiveBufferSize(32768);
            for (NetworkInterface networkInterface : this.f369175c) {
                r21.b.b("x", "Joining multicast group: " + this.f369176d + " on network interface: " + networkInterface.getDisplayName());
                this.f369178f.joinGroup(this.f369176d, networkInterface);
            }
        } catch (Exception e16) {
            throw new Exception("Could not initialize x: " + e16);
        }
    }

    public static void a(x xVar) {
        r21.b.b("x", "Entering blocking search receiving loop, listening for UDP datagrams on port: " + xVar.f369177e.getLocalPort());
        l0 l0Var = new l0();
        while (xVar.f369179g) {
            try {
                int i16 = xVar.f369173a.f369182c;
                DatagramPacket datagramPacket = new DatagramPacket(new byte[i16], i16);
                xVar.f369177e.receive(datagramPacket);
                String str = new String(datagramPacket.getData(), 0, datagramPacket.getLength(), ProtocolPackage.ServerEncoding);
                r21.b.b("x", "loopSearch: content = " + str);
                w21.b bVarC = l0Var.c(str);
                if (bVarC != null) {
                    xVar.f369174b.e(bVarC);
                } else {
                    r21.b.a("x", "discard this message");
                }
            } catch (IOException e16) {
                r21.b.a("x", "search fail: " + Log.getStackTraceString(e16));
                xVar.f369179g = false;
                throw e16;
            }
        }
        r21.b.a("x", "loop end");
    }

    public static void b(x xVar) {
        r21.b.b("x", "Entering blocking notify receiving loop, listening for UDP datagrams on port: " + xVar.f369178f.getLocalPort());
        l0 l0Var = new l0();
        while (xVar.f369179g) {
            try {
                int i16 = xVar.f369173a.f369182c;
                DatagramPacket datagramPacket = new DatagramPacket(new byte[i16], i16);
                xVar.f369178f.receive(datagramPacket);
                String str = new String(datagramPacket.getData(), 0, datagramPacket.getLength(), ProtocolPackage.ServerEncoding);
                r21.b.b("x", str);
                w21.b bVarC = l0Var.c(str);
                if (bVarC != null) {
                    xVar.f369174b.e(bVarC);
                } else {
                    r21.b.b("x", "receive a not care notify message");
                }
            } catch (IOException e16) {
                r21.b.a("x", "notify fail: " + Log.getStackTraceString(e16));
                xVar.f369179g = false;
                throw e16;
            }
        }
        r21.b.a("x", "loop end");
    }

    public synchronized void c() {
        if (this.f369179g) {
            return;
        }
        this.f369179g = true;
        new Thread(new w(this, null)).start();
        new Thread(new v(this, null)).start();
    }
}
