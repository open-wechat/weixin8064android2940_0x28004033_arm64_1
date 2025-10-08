package l03;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f295021d;

    public g(v vVar) {
        this.f295021d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f295021d;
        long j16 = vVar.f295058q;
        vVar.l();
        m2.j("MicroMsg.LiteAppRecordMgr", "LiteAppRecorderManager startTimer", null);
        e4 e4Var = new e4(new o(vVar), false);
        vVar.f295056o = e4Var;
        e4Var.c(j16, j16);
    }
}
