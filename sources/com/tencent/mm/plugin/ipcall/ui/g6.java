package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes13.dex */
public class g6 implements i2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l6 f134365a;

    public g6(l6 l6Var) {
        this.f134365a = l6Var;
    }

    @Override // com.tencent.mm.plugin.ipcall.ui.i2
    public void a(boolean z16) {
        if (!com.tencent.mm.plugin.ipcall.model.r.Ia().b()) {
            if ((!com.tencent.mm.plugin.ipcall.model.r.Fa().f318807e) || com.tencent.mm.plugin.ipcall.model.r.Ia().c()) {
                return;
            }
            com.tencent.mm.plugin.ipcall.model.r.Fa().d(z16);
            return;
        }
        this.f134365a.getClass();
        sy2.b bVarDa = com.tencent.mm.plugin.ipcall.model.r.da();
        if (bVarDa != null) {
            bVarDa.f359552p = z16;
        }
        sy2.b bVarDa2 = com.tencent.mm.plugin.ipcall.model.r.da();
        if (bVarDa2 != null) {
            bVarDa2.f359553q = z16;
        }
        com.tencent.mm.plugin.ipcall.model.r.ga().b(z16);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12057, 0, 1, 0, 0);
    }
}
