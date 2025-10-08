package kb1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;

/* loaded from: classes8.dex */
public class f extends q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f288053b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(t tVar, r rVar, a0 a0Var) {
        super(rVar);
        this.f288053b = a0Var;
    }

    @Override // kb1.q, kb1.r
    public void a() {
        super.a();
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "onConfirm " + d(), null);
    }

    @Override // kb1.q, kb1.r
    public void c(int i16, String str) {
        super.c(i16, str);
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "onDeny errno[%d] errMsg[%s] %s", Integer.valueOf(i16), str, d());
    }

    public final String d() {
        a0 a0Var = this.f288053b;
        com.tencent.mm.plugin.appbrand.y yVar = a0Var.f288037a;
        return String.format(Locale.ENGLISH, "component[%s %d], api[%s] callbackId[%d]", yVar.getAppId(), Integer.valueOf(yVar.getComponentId()), a0Var.f288038b, Integer.valueOf(a0Var.f288040d));
    }

    @Override // kb1.q, kb1.r
    public void onCancel() {
        super.onCancel();
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "onCancel " + d(), null);
    }
}
