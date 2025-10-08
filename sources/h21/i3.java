package h21;

import android.util.Pair;

/* loaded from: classes8.dex */
public class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f258217d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.y4 f258218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f258219f;

    public i3(m3 m3Var, String str, com.tencent.mm.plugin.appbrand.service.y4 y4Var) {
        this.f258219f = m3Var;
        this.f258217d = str;
        this.f258218e = y4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f258217d;
        Pair pairI = com.tencent.mm.plugin.appbrand.config.p.i(str, false, null, new w3(str, null), null);
        com.tencent.mm.plugin.appbrand.service.y4 y4Var = this.f258218e;
        if (y4Var != null) {
            y4Var.a(pairI.first != null ? this.f258219f.aa(str) : null);
        }
    }
}
