package ve1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.List;

/* loaded from: classes8.dex */
public class h extends com.tencent.luggage.sdk.jsapi.component.service.b {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f381253g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, com.tencent.mm.plugin.appbrand.jsapi.m mVar) {
        super(mVar);
        this.f381253g = iVar;
    }

    @Override // ek.a
    public void a() {
        ((fk.a) this.f381253g.f381257g.f230072b).f229917b.a();
    }

    @Override // ek.a
    public boolean d() {
        return ((fk.a) this.f381253g.f381257g.f230072b).f229917b.d();
    }

    @Override // ek.a
    public String g(int i16, long j16, long j17, long j18) {
        return "";
    }

    @Override // ek.a
    public void o(int i16) {
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.b, ek.a
    public String u(String str, String str2, String str3, int i16, boolean z16, int i17, int i18) {
        i iVar = this.f381253g;
        List list = iVar.f381255e;
        if (list == null || !list.contains(str)) {
            com.tencent.mm.plugin.appbrand.jsapi.m mVar = iVar.f381254d;
            mVar.E(i16, mVar.S(str, "fail:not supported"), iVar.f381256f);
            return "fail:not supported";
        }
        try {
            return iVar.f381254d.Q(str, str2, str3, i16, z16, iVar.f381256f, i18);
        } catch (Throwable th6) {
            m2.n("MicroMsg.V8EngineWorkerManagerLU", th6, "IMBInvokeHandler.invoke", new Object[0]);
            x3.h(new g(this, th6));
            return "";
        }
    }
}
