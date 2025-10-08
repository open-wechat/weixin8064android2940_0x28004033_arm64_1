package wk4;

import aw0.b3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import gb0.i1;
import hb0.v0;
import hu0.c3;

/* loaded from: classes7.dex */
public class j0 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f393207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393208e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f393209f;

    public j0(g0 g0Var, i8 i8Var, int i16) {
        this.f393209f = g0Var;
        this.f393207d = i8Var;
        this.f393208e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f393207d;
        m2.j("MicroMsg.MultiTerminalSyncMgr", "autoDownload video, msgId=%d, totalLen:%d", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(this.f393208e));
        this.f393209f.f393190e.put(i8Var.I0(), i8Var);
        v0 v0Var = (v0) bv4.n0.c(v0.class);
        String strI0 = i8Var.I0();
        ((i1) v0Var).getClass();
        b3.M(strI0);
        c3.Ma().f265160u.add("video_" + i8Var.getMsgId());
    }
}
