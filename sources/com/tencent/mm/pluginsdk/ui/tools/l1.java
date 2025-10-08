package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes9.dex */
public final class l1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f181311d;

    public l1(n1 n1Var) {
        this.f181311d = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n1 n1Var = this.f181311d;
        boolean z16 = n1Var.f181416h;
        if (z16) {
            n1Var.d();
        } else {
            n1Var.f181416h = true;
            if (n1Var.f181333p != null) {
                ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(n1Var.f181333p);
            }
            fs2.t tVar = new fs2.t();
            tVar.f233111c = "query_app_msg_file";
            tVar.f233112d = null;
            tVar.f233116h = new int[]{42};
            tVar.f233121m = n1Var;
            tVar.f233122n = n1Var.f181332o;
            tVar.f233110b = 256;
            n1Var.f181333p = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(3, tVar);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "do search %s", "query_app_msg_file");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "[isInit:" + z16 + "] chatting load data end:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", startIndex:" + n1Var.f181417i, null);
    }
}
