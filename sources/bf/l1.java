package bf;

import android.view.KeyEvent;
import com.tencent.mm.plugin.appbrand.ec;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class l1 extends ec {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o1 f14924c;

    public l1(o1 o1Var) {
        this.f14924c = o1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.MediaCastHandler", "volume down", null);
        o1 o1Var = this.f14924c;
        o0 o0VarQ = o1Var.q();
        k1 k1Var = new k1(o1Var);
        o0VarQ.getClass();
        t21.h hVarC = o0VarQ.f14945e.c();
        s sVar = new s(k1Var);
        t21.l lVar = hVarC.f360320d;
        if (lVar == null) {
            return true;
        }
        hVarC.f360318b.g(new s21.c(hVarC.a(lVar), hVarC.f360320d.f360334a), sVar);
        return true;
    }
}
