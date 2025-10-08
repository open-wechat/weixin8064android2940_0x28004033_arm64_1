package xg3;

import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpRequestBase;

/* loaded from: classes11.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f423455d;

    public i0(j0 j0Var) {
        this.f423455d = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ug3.q qVar = this.f423455d.f423467d;
        if (qVar != null) {
            ug3.i iVar = (ug3.i) qVar;
            iVar.f372890e = true;
            HttpRequestBase httpRequestBase = iVar.f372887b;
            if (httpRequestBase != null && !httpRequestBase.isAborted()) {
                iVar.f372887b.abort();
            }
            HttpClient httpClient = iVar.f372886a;
            if (httpClient != null) {
                httpClient.getConnectionManager().shutdown();
            }
        }
    }

    public String toString() {
        return super.toString() + "|onCancelled";
    }
}
