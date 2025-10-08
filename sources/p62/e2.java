package p62;

import android.os.Message;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class e2 implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f324710d;

    public e2(k2 k2Var) {
        this.f324710d = k2Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) throws JSONException {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        k2 k2Var = this.f324710d;
        if (i16 != k2Var.f324879f) {
            return true;
        }
        t21.h hVar = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        t21.h hVar2 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar2 != null) {
            hVar2.h();
        }
        t21.h hVar3 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar3 != null) {
            hVar3.i();
        }
        t21.h hVar4 = ((h62.i) k2Var.f324877d.a(h62.i.class)).f259273f;
        if (hVar4 != null) {
            hVar4.f360324h = null;
        }
        c2 c2Var = k2Var.f324882i;
        if (c2Var == null) {
            return true;
        }
        b3 b3Var = (b3) c2Var;
        com.tencent.mm.sdk.platformtools.m2.j(b3Var.f324635h, "onLinkError errCode:" + it.arg1, null);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Db(yc2.j1.f434043m, b3Var.a());
        return true;
    }
}
