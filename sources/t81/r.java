package t81;

import android.view.KeyEvent;
import com.tencent.mm.plugin.appbrand.ec;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class r extends ec {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f362310c;

    public r(u uVar) {
        this.f362310c = uVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.VideoCast.AppBrandVideoCastHandler", "volume down", null);
        u uVar = this.f362310c;
        u81.c1 c1VarB = uVar.b();
        q qVar = new q(uVar);
        c1VarB.getClass();
        t21.h hVarB = c1VarB.f371320e.b();
        u81.b0 b0Var = new u81.b0(c1VarB, qVar);
        t21.l lVar = hVarB.f360320d;
        if (lVar == null) {
            return true;
        }
        hVarB.f360318b.g(new s21.c(hVarB.a(lVar), hVarB.f360320d.f360334a), b0Var);
        return true;
    }
}
