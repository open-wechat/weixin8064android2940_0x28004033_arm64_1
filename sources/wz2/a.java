package wz2;

import j11.v0;
import org.json.JSONException;

/* loaded from: classes.dex */
public class a implements v0 {

    /* renamed from: a */
    public final /* synthetic */ b f418269a;

    public a(b bVar) {
        this.f418269a = bVar;
    }

    @Override // j11.v0
    public void a(int i16, String str) throws JSONException {
        this.f418269a.f134947f.a("fail errCode: " + i16 + "  errMsg: " + str);
    }

    @Override // j11.v0
    public void onSuccess() throws JSONException {
        this.f418269a.f134947f.b();
    }
}
