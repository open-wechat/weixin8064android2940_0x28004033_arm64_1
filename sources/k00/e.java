package k00;

import di5.l;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wq4.mo3;
import wq4.o61;

/* loaded from: classes9.dex */
public final class e implements p12.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f285327a;

    public e(l lVar) {
        this.f285327a = lVar;
    }

    @Override // p12.a
    public int a() {
        return 3930;
    }

    @Override // p12.a
    public void b(int i16, int i17, String str, mo3 mo3Var, JSONObject reportExt) {
        o61 resp = (o61) mo3Var;
        o.g(resp, "resp");
        o.g(reportExt, "reportExt");
        if (i16 == 0 && i17 == 0) {
            this.f285327a.invoke(resp);
        }
    }

    @Override // p12.a
    public void c(int i16, int i17, String str, mo3 mo3Var, JSONObject reportExt) {
        o61 resp = (o61) mo3Var;
        o.g(resp, "resp");
        o.g(reportExt, "reportExt");
    }
}
