package kb1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.ds3;

/* loaded from: classes8.dex */
public class j implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.networking.c0 f288063a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f288064b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f288065c;

    public j(t tVar, com.tencent.mm.plugin.appbrand.networking.c0 c0Var, String str) {
        this.f288065c = tVar;
        this.f288063a = c0Var;
        this.f288064b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ds3 ds3Var = (ds3) obj;
        try {
            t tVar = this.f288065c;
            com.tencent.mm.plugin.appbrand.networking.c0 c0Var = this.f288063a;
            tVar.getClass();
            t.a(tVar, c0Var, ds3Var);
            return null;
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApiUserAuth", "requireUserAuth appId = %s, e = %s", this.f288064b, e16);
            e65.u.b().a(e16);
            return null;
        }
    }
}
