package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.st2;

/* loaded from: classes13.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ze.f f365257e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f365258f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(z0 z0Var, ze.f fVar, WeakReference weakReference) {
        super(1);
        this.f365256d = z0Var;
        this.f365257e = fVar;
        this.f365258f = weakReference;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        st2 st2Var = (st2) obj;
        z0 z0Var = this.f365256d;
        z0Var.C = st2Var;
        String string = st2Var != null ? st2Var.getString(2) : null;
        boolean z16 = false;
        boolean z17 = string == null || string.length() == 0;
        ze.f fVar = this.f365257e;
        if (z17) {
            m2.e(z0Var.x(), "insertVideo getFinderVideoInfo callback url empty", null);
            fVar.e("fail");
        } else if (((ze.f) this.f365258f.get()) == null) {
            m2.s(z0Var.x(), "insertVideo getFinderVideoInfo callback context invalid", null);
        } else {
            m71.e eVar = z0Var.f365315n;
            boolean z18 = eVar instanceof com.tencent.mm.plugin.appbrand.video.player.thumb.u;
            if (z18 && st2Var != null) {
                com.tencent.mm.plugin.appbrand.video.player.thumb.u uVar = z18 ? (com.tencent.mm.plugin.appbrand.video.player.thumb.u) eVar : null;
                if (uVar != null) {
                    uVar.E(st2Var);
                }
                z16 = true;
            }
            if (z16) {
                z0Var.B();
            }
            m2.j(z0Var.x(), "insertVideo getFinderVideoInfo callback handleRet: " + z16, null);
            fVar.e(z16 ? "ok" : "fail");
            z0Var.t(fVar);
        }
        return oh5.f0.f319900a;
    }
}
