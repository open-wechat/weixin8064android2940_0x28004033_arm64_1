package ba4;

import com.tencent.mm.plugin.traceroute.ui.y;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import tq4.lf;
import vn.q;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f13927d;

    /* renamed from: e */
    public final /* synthetic */ String f13928e;

    /* renamed from: f */
    public final /* synthetic */ PByteArray f13929f;

    /* renamed from: g */
    public final /* synthetic */ h f13930g;

    public g(h hVar, int i16, String str, PByteArray pByteArray) {
        this.f13930g = hVar;
        this.f13927d = i16;
        this.f13928e = str;
        this.f13929f = pByteArray;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = "https://" + a3.f181960a.getSharedPreferences("system_config_prefs", 0).getString("support.weixin.qq.com", "support.weixin.qq.com");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str + "/cgi-bin/mmsupport-bin/stackreport?version=");
        stringBuffer.append(Integer.toHexString(lf.f366626g));
        stringBuffer.append("&devicetype=");
        stringBuffer.append(q.f384892a);
        stringBuffer.append("&filelength=");
        stringBuffer.append(this.f13927d);
        stringBuffer.append("&sum=");
        stringBuffer.append(this.f13928e);
        stringBuffer.append("&reporttype=4");
        h hVar = this.f13930g;
        String str2 = hVar.f13931d.f13947d;
        if (str2 != null && !str2.equals("")) {
            stringBuffer.append("&username=");
            stringBuffer.append(hVar.f13931d.f13947d);
        }
        String string = stringBuffer.toString();
        byte[] bArr = this.f13929f.value;
        int i16 = 3;
        while (true) {
            int i17 = i16 - 1;
            m mVar = hVar.f13931d;
            if (i16 <= 0) {
                m.a(mVar);
                return;
            }
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient();
            HttpPost httpPost = new HttpPost(string);
            try {
                ByteArrayEntity byteArrayEntity = new ByteArrayEntity(bArr);
                byteArrayEntity.setContentType("binary/octet-stream");
                httpPost.setEntity(byteArrayEntity);
                m2.j("MicroMsg.MMTraceRoute", "http pose returnContent : " + x8.d(defaultHttpClient.execute(httpPost).getEntity().getContent()), null);
                d dVar = mVar.f13950g;
                if (dVar != null) {
                    ((y) dVar).f165366a.f165367a.f165341n.sendEmptyMessage(4);
                    return;
                }
                return;
            } catch (IOException e16) {
                m2.e("MicroMsg.MMTraceRoute", "http post IOException: " + e16.getMessage(), null);
                m2.n("MicroMsg.MMTraceRoute", e16, "", new Object[0]);
            } catch (IllegalStateException e17) {
                m2.e("MicroMsg.MMTraceRoute", "http post IllegalStateException: " + e17.getMessage(), null);
                m2.n("MicroMsg.MMTraceRoute", e17, "", new Object[0]);
            }
            i16 = i17;
        }
    }
}
