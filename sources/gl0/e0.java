package gl0;

import android.content.Context;
import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;

/* loaded from: classes11.dex */
public final class e0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f254091b;

    public e0(t0 t0Var) {
        this.f254091b = t0Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "deepBg=true", null);
        this.f254091b.i().setAccDeepBgCount(this.f254091b.i().getAccDeepBgCount() + 1);
        if (this.f254091b.f254213a) {
            a3 a3VarA = a3.f254075d.a();
            a3VarA.getClass();
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                x0 x0Var = x0.f254243a;
                x0Var.c("RECYCLE_DEEP_BG", "check");
                if (j2.f254112b.a()) {
                    ((rd5.t0) rd5.t0.f344539d).g(new w2(a3VarA));
                    return;
                }
                boolean zQ = com.tencent.mm.sdk.platformtools.a3.q();
                String str = Platform.UNKNOWN;
                String str2 = !zQ ? "abort: not-main" : !a3VarA.m() ? "abort: not-support" : !AppExplicitBackgroundOwner.INSTANCE.isBackground() ? pg.d.c() ? "abort: fg" : com.tencent.mm.app.x.INSTANCE.f51246n ? "abort: fg-legacy" : "abort skip: matrix-fg but legacy-bg" : Platform.UNKNOWN;
                if (a3VarA.k()) {
                    p1 p1VarA = p1.f254161d.a();
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    p1VarA.getClass();
                    if (!com.tencent.mm.booter.o.f(context)) {
                        str = "supported NO: ignoreBattOpt=false";
                    } else if (a3VarA.g()) {
                        str = "supported YES: hasDebugger";
                    } else if (Build.VERSION.SDK_INT >= 30 && !a3VarA.j()) {
                        str = "supported NO: forced splash logo";
                    } else if (!a3VarA.l()) {
                        str = "supported NO: ban model";
                    }
                } else {
                    str = "supported NO: disabled";
                }
                x0Var.c("RECYCLE_DEEP_BG", "check-fail", "notSupported", str2, str);
            }
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "deepBg=false", null);
        this.f254091b.f254213a = true;
    }
}
