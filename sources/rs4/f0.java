package rs4;

import android.os.AsyncTask;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;

/* loaded from: classes11.dex */
public class f0 extends AsyncTask {

    /* renamed from: a */
    public final int f349259a;

    /* renamed from: b */
    public int f349260b;

    /* renamed from: c */
    public final ps4.b f349261c;

    /* renamed from: d */
    public HttpClient f349262d = null;

    /* renamed from: e */
    public HttpGet f349263e = null;

    /* renamed from: f */
    public HttpResponse f349264f = null;

    /* renamed from: g */
    public HttpEntity f349265g = null;

    /* renamed from: h */
    public final OutputStream f349266h = new e0(this);

    /* renamed from: i */
    public final /* synthetic */ g0 f349267i;

    public f0(g0 g0Var, int i16, int i17, ps4.b bVar) {
        this.f349267i = g0Var;
        this.f349259a = i16;
        this.f349260b = i17;
        this.f349261c = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x00d0 A[PHI: r3 r15
  0x00d0: PHI (r3v2 java.lang.Integer) = (r3v0 int), (r3v3 int), (r3v4 int), (r3v0 int), (r3v0 int), (r3v5 int) binds: [B:247:0x01b0, B:231:0x0186, B:218:0x0155, B:200:0x0121, B:181:0x00f0, B:169:0x00ce] A[DONT_GENERATE, DONT_INLINE]
  0x00d0: PHI (r15v11 org.apache.http.client.HttpClient) = 
  (r15v10 org.apache.http.client.HttpClient)
  (r15v29 org.apache.http.client.HttpClient)
  (r15v34 org.apache.http.client.HttpClient)
  (r15v41 org.apache.http.client.HttpClient)
  (r15v45 org.apache.http.client.HttpClient)
  (r15v49 org.apache.http.client.HttpClient)
 binds: [B:247:0x01b0, B:231:0x0186, B:218:0x0155, B:200:0x0121, B:181:0x00f0, B:169:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rs4.f0.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override // android.os.AsyncTask
    public void onCancelled() throws IOException {
        HttpGet httpGet = this.f349263e;
        if (httpGet != null) {
            httpGet.abort();
        }
        HttpEntity httpEntity = this.f349265g;
        if (httpEntity != null) {
            try {
                httpEntity.consumeContent();
            } catch (IOException e16) {
                m2.n("MicroMsg.NetSceneGetUpdatePackFromCDN", e16, "", new Object[0]);
            }
        }
        HttpClient httpClient = this.f349262d;
        if (httpClient != null) {
            httpClient.getConnectionManager().shutdown();
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        this.f349261c.d(((Integer) obj).intValue(), 0, null);
    }
}
