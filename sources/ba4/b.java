package ba4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f13924d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f13925e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f13926f;

    public b(m mVar, String str, Set set) {
        this.f13926f = mVar;
        this.f13924d = str;
        this.f13925e = set;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Throwable th6;
        Socket socket;
        boolean z16;
        String str = this.f13924d;
        String str2 = String.format("connect %s: ", str);
        m mVar = this.f13926f;
        mVar.c(str, str2, 1);
        Iterator it = this.f13925e.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            mVar.getClass();
            try {
                socket = new Socket();
            } catch (UnknownHostException e16) {
                e = e16;
                socket = null;
            } catch (IOException e17) {
                e = e17;
                socket = null;
            } catch (Exception e18) {
                e = e18;
                socket = null;
            } catch (Throwable th7) {
                th6 = th7;
                socket = null;
            }
            try {
                try {
                    socket.setSoTimeout(5000);
                    boolean z17 = x8.f182599a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    socket.connect(new InetSocketAddress(str, iIntValue));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    m2.j("MicroMsg.MMTraceRoute", "connect success" + str + ":" + iIntValue, null);
                    mVar.c(str, String.format("port = %d, time = %dms ", Integer.valueOf(iIntValue), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis)), 1);
                    try {
                        socket.close();
                    } catch (IOException e19) {
                        m2.e("MicroMsg.MMTraceRoute", "close err: " + e19.getMessage(), null);
                        m2.n("MicroMsg.MMTraceRoute", e19, "", new Object[0]);
                    }
                } catch (UnknownHostException e26) {
                    e = e26;
                    z16 = true;
                    mVar.c(str, String.format("connect err; UnknownHostException: port = %d, errmsg: %s", Integer.valueOf(iIntValue), e.toString()), 1);
                    m2.e("MicroMsg.MMTraceRoute", "connect err: " + e.getMessage(), null);
                    m2.n("MicroMsg.MMTraceRoute", e, "", new Object[0]);
                    if (socket != null) {
                        try {
                            socket.close();
                        } catch (IOException e27) {
                            m2.e("MicroMsg.MMTraceRoute", "close err: " + e27.getMessage(), null);
                            m2.n("MicroMsg.MMTraceRoute", e27, "", new Object[0]);
                        }
                    }
                } catch (IOException e28) {
                    e = e28;
                    mVar.c(str, String.format("connect err; IOException: port = %d, errmsg: %s", Integer.valueOf(iIntValue), e.toString()), 1);
                    m2.e("MicroMsg.MMTraceRoute", "connect err:" + e.getMessage(), null);
                    m2.n("MicroMsg.MMTraceRoute", e, "", new Object[0]);
                    if (socket != null) {
                        try {
                            socket.close();
                        } catch (IOException e29) {
                            m2.e("MicroMsg.MMTraceRoute", "close err: " + e29.getMessage(), null);
                            m2.n("MicroMsg.MMTraceRoute", e29, "", new Object[0]);
                        }
                    }
                    z16 = true;
                } catch (Exception e36) {
                    e = e36;
                    mVar.c(str, String.format("connect err; Exception: port = %d, errmsg: %s", Integer.valueOf(iIntValue), e.toString()), 1);
                    m2.e("MicroMsg.MMTraceRoute", "connect err:" + e.toString(), null);
                    m2.n("MicroMsg.MMTraceRoute", e, "", new Object[0]);
                    if (socket != null) {
                        try {
                            socket.close();
                        } catch (IOException e37) {
                            m2.e("MicroMsg.MMTraceRoute", "close err: " + e37.getMessage(), null);
                            m2.n("MicroMsg.MMTraceRoute", e37, "", new Object[0]);
                        }
                    }
                    z16 = true;
                }
                z16 = true;
            } catch (Throwable th8) {
                th6 = th8;
                if (socket == null) {
                    throw th6;
                }
                try {
                    socket.close();
                    throw th6;
                } catch (IOException e38) {
                    m2.e("MicroMsg.MMTraceRoute", "close err: " + e38.getMessage(), null);
                    m2.n("MicroMsg.MMTraceRoute", e38, "", new Object[0]);
                    throw th6;
                }
            }
        }
        mVar.c(str, "\n", 1);
    }
}
