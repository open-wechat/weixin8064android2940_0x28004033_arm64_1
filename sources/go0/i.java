package go0;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f254768d;

    public i(c cVar) {
        this.f254768d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f254768d;
        cVar.getClass();
        m2.j("MicroMsg.Record.MJAudioRecordMgr", "stopTimer", null);
        e4 e4Var = cVar.f254750l;
        if (e4Var != null) {
            e4Var.d();
        }
        cVar.f254750l = null;
    }
}
