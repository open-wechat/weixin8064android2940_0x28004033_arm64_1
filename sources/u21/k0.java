package u21;

import android.net.http.AndroidHttpClient;
import android.text.TextUtils;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

/* loaded from: classes8.dex */
public class k0 {

    /* renamed from: d, reason: collision with root package name */
    public static k0 f369149d;

    /* renamed from: a, reason: collision with root package name */
    public MulticastSocket f369150a;

    /* renamed from: b, reason: collision with root package name */
    public final InetAddress f369151b;

    /* renamed from: c, reason: collision with root package name */
    public int f369152c;

    public k0(boolean z16) throws SocketException {
        this.f369152c = -1;
        try {
            this.f369151b = InetAddress.getByName("239.255.255.250");
            if (z16) {
                MulticastSocket multicastSocket = new MulticastSocket();
                this.f369150a = multicastSocket;
                multicastSocket.setBroadcast(true);
                this.f369152c = this.f369150a.getLocalPort();
            }
        } catch (IOException e16) {
            r21.b.c("TransporterImpl", e16, "");
        }
    }

    public w21.e a(s21.f fVar) throws IOException {
        AndroidHttpClient androidHttpClientNewInstance = null;
        try {
            androidHttpClientNewInstance = AndroidHttpClient.newInstance("");
            j0 j0Var = new j0(fVar.f351484c, fVar.f351482a);
            Map map = fVar.f351486e;
            if (map != null) {
                HashMap map2 = (HashMap) map;
                if (!map2.isEmpty()) {
                    for (Map.Entry entry : map2.entrySet()) {
                        j0Var.addHeader((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            String strA = fVar.a();
            if (!TextUtils.isEmpty(strA)) {
                StringEntity stringEntity = new StringEntity(strA, ProtocolPackage.ServerEncoding);
                stringEntity.setContentType("text/xml; charset=\"utf-8\"");
                j0Var.setEntity(stringEntity);
            }
            HttpResponse httpResponseExecute = androidHttpClientNewInstance.execute(j0Var);
            androidHttpClientNewInstance.close();
            w21.e eVar = new w21.e(false);
            eVar.f388635a = new w21.b();
            for (Header header : httpResponseExecute.getAllHeaders()) {
                eVar.f388635a.b(header.getName(), header.getValue());
            }
            eVar.f388636b = new l0().a(EntityUtils.toString(httpResponseExecute.getEntity(), ProtocolPackage.ServerEncoding).replaceAll("&(?!amp;)", "&amp;"));
            eVar.f388634c = httpResponseExecute.getStatusLine().getStatusCode();
            return eVar;
        } catch (IOException e16) {
            if (androidHttpClientNewInstance != null) {
                androidHttpClientNewInstance.close();
            }
            r21.b.a("TransporterImpl", e16.toString());
            throw e16;
        }
    }

    public void b(s21.d dVar) throws IOException {
        k0 k0Var = f369149d;
        InetAddress inetAddress = this.f369151b;
        if (this == k0Var) {
            byte[] bytes = dVar.a().getBytes();
            this.f369150a.send(new DatagramPacket(bytes, bytes.length, inetAddress, 1900));
            return;
        }
        if (this.f369150a == null) {
            MulticastSocket multicastSocket = new MulticastSocket();
            this.f369150a = multicastSocket;
            multicastSocket.setBroadcast(true);
            this.f369152c = this.f369150a.getLocalPort();
        }
        byte[] bytes2 = dVar.a().getBytes();
        this.f369150a.send(new DatagramPacket(bytes2, bytes2.length, inetAddress, 1900));
        this.f369150a.close();
    }

    public void finalize() throws Throwable {
        if (this == f369149d) {
            this.f369150a.close();
        }
        super.finalize();
    }
}
