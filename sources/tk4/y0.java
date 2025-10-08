package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.st2;

/* loaded from: classes13.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var) {
        super(1);
        this.f365307d = z0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.e eVar;
        boolean z16;
        st2 st2Var = (st2) obj;
        z0 z0Var = this.f365307d;
        String strX = z0Var.x();
        StringBuilder sb6 = new StringBuilder("updateFinderFeed getFinderVideoInfo callback, mediaId: ");
        boolean z17 = true;
        sb6.append(st2Var != null ? st2Var.getString(1) : null);
        m2.j(strX, sb6.toString(), null);
        String string = st2Var != null ? st2Var.getString(2) : null;
        if (string != null && string.length() != 0) {
            z17 = false;
        }
        if (z17) {
            m2.e(z0Var.x(), "updateFinderFeed getFinderVideoInfo callback, url empty", null);
        } else if (st2Var != null && ((z16 = (eVar = z0Var.f365315n) instanceof com.tencent.mm.plugin.appbrand.video.player.thumb.u))) {
            com.tencent.mm.plugin.appbrand.video.player.thumb.u uVar = z16 ? (com.tencent.mm.plugin.appbrand.video.player.thumb.u) eVar : null;
            if (uVar != null) {
                uVar.E(st2Var);
            }
            z0Var.B();
        }
        return oh5.f0.f319900a;
    }
}
