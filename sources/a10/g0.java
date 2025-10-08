package a10;

import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f364e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(s0 s0Var, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f363d = s0Var;
        this.f364e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        bd0.q it = (bd0.q) obj;
        kotlin.jvm.internal.o.g(it, "it");
        s0 s0Var = this.f363d;
        if (kotlin.jvm.internal.o.b(it, s0Var.f385e)) {
            s0Var.f385e = null;
            s0Var.f387g = null;
            s0Var.f386f = null;
            s0Var.f388h = null;
            if (this.f364e.f292771d) {
                StringBuilder sb6 = new StringBuilder("checkRecreateEngineGroup: isBackground:");
                ProcessExplicitBackgroundOwner processExplicitBackgroundOwner = ProcessExplicitBackgroundOwner.INSTANCE;
                sb6.append(processExplicitBackgroundOwner.isBackground());
                m2.j("MicroMsg.FlutterEngineService", sb6.toString(), null);
                if (!processExplicitBackgroundOwner.isBackground()) {
                    s0Var.ya();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
