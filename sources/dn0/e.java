package dn0;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f215021e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ um0.a f215022f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f215023g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f0 f215024h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h0 f215025i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f215026m;

    public e(j jVar, h0 h0Var, um0.a aVar, h0 h0Var2, f0 f0Var, h0 h0Var3, di5.l lVar) {
        this.f215020d = jVar;
        this.f215021e = h0Var;
        this.f215022f = aVar;
        this.f215023g = h0Var2;
        this.f215024h = f0Var;
        this.f215025i = h0Var3;
        this.f215026m = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.sight.base.b bVarC;
        if (this.f215020d.f215058q) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("stopRecord ");
        kn0.b bVar = (kn0.b) this.f215021e.f292782d;
        sb6.append(bVar != null ? bVar.getFilePath() : null);
        sb6.append(' ');
        kn0.b bVar2 = (kn0.b) this.f215021e.f292782d;
        sb6.append(bVar2 != null ? bVar2.b() : null);
        m2.o("MicroMsg.CameraPreviewContainer", sb6.toString(), new Object[0]);
        this.f215022f.a();
        this.f215020d.g("HighRecordStopWaitTime", Long.valueOf(this.f215022f.f374252b.a()));
        kn0.b bVar3 = (kn0.b) this.f215021e.f292782d;
        String filePath = bVar3 != null ? bVar3.getFilePath() : null;
        kn0.b bVar4 = (kn0.b) this.f215021e.f292782d;
        String strB = bVar4 != null ? bVar4.b() : null;
        if (filePath == null || strB == null || (bVarC = com.tencent.mm.plugin.sight.base.e.c(filePath, true)) == null) {
            return;
        }
        h0 h0Var = this.f215023g;
        f0 f0Var = this.f215024h;
        j jVar = this.f215020d;
        h0 h0Var2 = this.f215025i;
        di5.l lVar = this.f215026m;
        fn0.b bVar5 = (fn0.b) h0Var.f292782d;
        bVar5.f231925c = true;
        bVar5.getClass();
        bVar5.f231923a = filePath;
        fn0.b bVar6 = (fn0.b) h0Var.f292782d;
        bVar6.getClass();
        bVar6.f231924b = strB;
        fn0.b bVar7 = (fn0.b) h0Var.f292782d;
        bVar7.f231926d = 0;
        bVar7.f231927e = bVarC.f152630a;
        f0Var.f292775d++;
        m2.j("MicroMsg.CameraPreviewContainer", "record video info main: " + bVarC, null);
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(985L, 169L, 1L, false);
        g0Var.idkeyStat(985L, 168L, bVarC.f152631b, false);
        g0Var.idkeyStat(985L, 170L, bVarC.f152634e, false);
        if (!(jVar.f215042a.g() && f0Var.f292775d == 2) && jVar.f215042a.g()) {
            x3.i((Runnable) h0Var2.f292782d, 3000L);
            return;
        }
        if (jVar.f215042a.g() && f0Var.f292775d == 2) {
            g0Var.idkeyStat(985L, 150L, 1L, false);
        }
        x3.l((Runnable) h0Var2.f292782d);
        jVar.f215058q = true;
        if (lVar != null) {
            lVar.invoke(h0Var.f292782d);
        }
    }
}
