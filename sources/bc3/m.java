package bc3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.app.x;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import f60.u;

/* loaded from: classes9.dex */
public final class m extends ug0.g {

    /* renamed from: f */
    public final h f14170f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f14170f = new h();
    }

    @Override // ug0.g
    public void A3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((ec3.h) ((u) n0.c(u.class))).Fa();
        ((ec3.h) ((u) n0.c(u.class))).Ca();
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.NewLife.NewLifeRedDotFSC", "onAccountInit", null);
        x.INSTANCE.a(this.f14170f);
        k12.b bVar = k12.b.f285577e;
        bVar.p3().f332222i.add(new j(this));
        bVar.p3().f332221h.add(new k(this));
        C3(new l(this));
    }

    @Override // ug0.g
    public void E3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        I3(4, 1006, 3, false, null);
    }

    @Override // ug0.g
    public void G3() {
        m2.j("MicroMsg.NewLife.NewLifeRedDotFSC", "onAccountRelease", null);
        x.INSTANCE.p(this.f14170f);
    }

    public final void I3(int i16, int i17, int i18, boolean z16, String str) {
        StringBuilder sb6 = new StringBuilder("nativeSync, bizType: ");
        sb6.append(i16);
        sb6.append(", syncScene: ");
        sb6.append(i17);
        sb6.append(", shouldCheckConfig: ");
        sb6.append(z16);
        sb6.append(", contextBufferSize: ");
        sb6.append(str != null ? Integer.valueOf(str.length()) : null);
        m2.j("MicroMsg.NewLife.NewLifeRedDotFSC", sb6.toString(), null);
        LifecycleScope lifecycleScopeFa = this.f372752d.fa();
        if (lifecycleScopeFa != null) {
            us4.i.d(lifecycleScopeFa, null, new i(z16, i16, i18, i17, str, null), 1, null);
        }
    }
}
