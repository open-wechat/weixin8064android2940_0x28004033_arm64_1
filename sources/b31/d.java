package b31;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.v8_snapshot.j3;
import com.tencent.mm.plugin.appbrand.v8_snapshot.t1;

/* loaded from: classes8.dex */
public class d implements fk.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11507a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f11508b;

    public d(a aVar, String str) {
        this.f11508b = aVar;
        this.f11507a = str;
    }

    @Override // fk.o
    public void a() {
        String str = this.f11507a;
        a aVar = this.f11508b;
        if (str != null) {
            aVar.getClass();
            aVar.M0(new a$$b(t1.f85575d));
        }
        j3.f85495a.p(aVar.L, aVar.M);
    }

    @Override // fk.o
    public void b(long j16, long j17) {
        String str = this.f11507a;
        a aVar = this.f11508b;
        if (str != null) {
            aVar.M0(new a$$c(t1.f85575d));
        }
        j3.f85495a.o(aVar.L, aVar.M, j16, j17, false, (x) aVar.F());
    }
}
