package h91;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.launching.g9;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import h21.b5;

/* loaded from: classes8.dex */
public class r implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f260149a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g9 f260150b;

    public r(s sVar, g9 g9Var) {
        this.f260149a = sVar;
        this.f260150b = g9Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(b5 b5Var) {
        s sVar = this.f260149a;
        if (b5Var == null) {
            m2.j("MicroMsg.AppBrand.WxaBanJumpHelper", "[banjump] shouldBanJump, get contact info fail", null);
            t.a(sVar);
            return;
        }
        boolean zB = b5Var.D0().b();
        g9 g9Var = this.f260150b;
        if (!(g9Var.E0("banJumpGame") && zB) && (!g9Var.E0("banJumpApp") || zB)) {
            m2.j("MicroMsg.AppBrand.WxaBanJumpHelper", "[banjump] shouldBanJump, no need to ban jump", null);
            t.a(sVar);
            return;
        }
        m2.j("MicroMsg.AppBrand.WxaBanJumpHelper", "[banjump] shouldBanJump, return should ban jump", null);
        if (sVar != null) {
            b bVar = (b) sVar;
            m2.j("MicroMsg.AppBrand.AbsLinkOpener", "[banjump] should ban, from appid:%s, to username:%s", bVar.f260118a, bVar.f260119b);
            new q3(Looper.getMainLooper()).post(new a(bVar));
        }
    }
}
