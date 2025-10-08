package dn0;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ um0.a f215028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f215029f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f215030g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h0 f215031h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f215032i;

    public f(j jVar, um0.a aVar, h0 h0Var, f0 f0Var, h0 h0Var2, di5.l lVar) {
        this.f215027d = jVar;
        this.f215028e = aVar;
        this.f215029f = h0Var;
        this.f215030g = f0Var;
        this.f215031h = h0Var2;
        this.f215032i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.sight.base.b bVarC;
        if (this.f215027d.f215058q) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("stop daemonRecorder ");
        kn0.b bVar = this.f215027d.f215045d;
        sb6.append(bVar != null ? bVar.getFilePath() : null);
        sb6.append(' ');
        kn0.b bVar2 = this.f215027d.f215045d;
        sb6.append(bVar2 != null ? bVar2.b() : null);
        m2.o("MicroMsg.CameraPreviewContainer", sb6.toString(), new Object[0]);
        this.f215028e.a();
        this.f215027d.g("LowRecordStopWaitTime", Long.valueOf(this.f215028e.f374252b.a()));
        kn0.b bVar3 = this.f215027d.f215045d;
        String filePath = bVar3 != null ? bVar3.getFilePath() : null;
        kn0.b bVar4 = this.f215027d.f215045d;
        String strB = bVar4 != null ? bVar4.b() : null;
        if (filePath == null || strB == null || (bVarC = com.tencent.mm.plugin.sight.base.e.c(filePath, true)) == null) {
            return;
        }
        h0 h0Var = this.f215029f;
        f0 f0Var = this.f215030g;
        h0 h0Var2 = this.f215031h;
        j jVar = this.f215027d;
        di5.l lVar = this.f215032i;
        fn0.b bVar5 = (fn0.b) h0Var.f292782d;
        bVar5.f231925c = true;
        bVar5.getClass();
        bVar5.f231928f = filePath;
        fn0.b bVar6 = (fn0.b) h0Var.f292782d;
        bVar6.getClass();
        bVar6.f231929g = strB;
        fn0.b bVar7 = (fn0.b) h0Var.f292782d;
        bVar7.f231930h = 0;
        bVar7.f231931i = bVarC.f152630a;
        f0Var.f292775d++;
        m2.j("MicroMsg.CameraPreviewContainer", "record video info daemon: " + bVarC, null);
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(985L, 174L, 1L, false);
        g0Var.idkeyStat(985L, 173L, bVarC.f152631b, false);
        g0Var.idkeyStat(985L, 175L, bVarC.f152634e, false);
        if (f0Var.f292775d != 2) {
            x3.i((Runnable) h0Var2.f292782d, 3000L);
            return;
        }
        g0Var.idkeyStat(985L, 150L, 1L, false);
        x3.l((Runnable) h0Var2.f292782d);
        jVar.f215058q = true;
        if (lVar != null) {
            lVar.invoke(h0Var.f292782d);
        }
    }
}
