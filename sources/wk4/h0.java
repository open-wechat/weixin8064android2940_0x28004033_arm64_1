package wk4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class h0 implements d30.a0 {

    /* renamed from: d */
    public final /* synthetic */ i0 f393198d;

    public h0(i0 i0Var) {
        this.f393198d = i0Var;
    }

    @Override // d30.a0
    public void f(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, String str2, n1 n1Var) {
        m2.j("MicroMsg.MultiTerminalSyncMgr", "download image msgid:%d, [%d,%d]", Long.valueOf(j17), Integer.valueOf(i18), Integer.valueOf(i19));
        if (i18 == 0 && i19 == 0) {
            g0 g0Var = this.f393198d.f393203g;
            g0Var.getClass();
            ((rd5.t0) rd5.t0.f344539d).h(new g0$$a(g0Var, j17), "MultiTerminalSyncMgr");
        }
    }

    @Override // d30.a0
    public void p(long j16, long j17, String str, int i16, int i17, Object obj) {
    }

    @Override // d30.a0
    public void q(long j16, long j17, String str, int i16, int i17, Object obj, int i18, int i19, n1 n1Var) {
    }
}
