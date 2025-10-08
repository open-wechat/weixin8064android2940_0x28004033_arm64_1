package t91;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f362656d;

    public k(z zVar) {
        this.f362656d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x0 x0Var;
        z zVar = this.f362656d;
        m2.j(zVar.f362730e, "recreate bizInstanceName:".concat(zVar.c()), null);
        synchronized (zVar) {
            x0Var = zVar.f362734i;
            zVar.f362734i = null;
        }
        if (x0Var != null) {
            x0Var.I();
        }
        zVar.a();
        di5.a aVar = zVar.f362735j;
        if (aVar != null) {
            aVar.invoke();
        }
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) zVar.f362726a.f70473p;
        if (c0Var != null) {
            c0Var.e("onMagicBrushFrameRecreate", new JSONObject().toString(), 0);
        }
    }
}
