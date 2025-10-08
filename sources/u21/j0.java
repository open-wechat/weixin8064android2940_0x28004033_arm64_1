package u21;

import org.apache.http.client.methods.HttpPost;

/* loaded from: classes8.dex */
public class j0 extends HttpPost {

    /* renamed from: d, reason: collision with root package name */
    public final s21.e f369145d;

    public j0(String str, s21.e eVar) {
        super(str);
        this.f369145d = eVar;
    }

    @Override // org.apache.http.client.methods.HttpPost, org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return this.f369145d.name();
    }
}
