package go0;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f254767d;

    public h(c cVar) {
        this.f254767d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f254767d;
        long j16 = cVar.f254752n;
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "stopTimer", null);
        e4 e4Var = cVar.f254750l;
        if (e4Var != null) {
            e4Var.d();
        }
        cVar.f254750l = null;
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "startTimer", null);
        e4 e4Var2 = new e4(new f(cVar), false);
        cVar.f254750l = e4Var2;
        e4Var2.c(j16, j16);
    }
}
