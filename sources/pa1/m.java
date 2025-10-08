package pa1;

import com.tencent.mm.sdk.platformtools.m2;
import kb1.r;

/* loaded from: classes8.dex */
public class m implements r {

    /* renamed from: a */
    public final /* synthetic */ na1.d f326130a;

    /* renamed from: b */
    public final /* synthetic */ String f326131b;

    /* renamed from: c */
    public final /* synthetic */ n f326132c;

    public m(n nVar, na1.d dVar, String str) {
        this.f326132c = nVar;
        this.f326130a = dVar;
        this.f326131b = str;
    }

    @Override // kb1.r
    public void a() {
        this.f326132c.c(this.f326130a, 1);
    }

    @Override // kb1.r
    public void c(int i16, String str) {
        m2.e("Luggage.NodeJS.RequireUserAuth", "onDeny apiName[%s], errno[%d], errMsg[%s]", this.f326131b, Integer.valueOf(i16), str);
        this.f326132c.c(this.f326130a, 2);
    }

    @Override // kb1.r
    public void onCancel() {
        this.f326132c.c(this.f326130a, 3);
    }
}
