package gl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a3 f254246d;

    /* renamed from: e */
    public final /* synthetic */ boolean f254247e;

    public x2(a3 a3Var, boolean z16) {
        this.f254246d = a3Var;
        this.f254247e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (j2.f254116f.a()) {
            a3 a3Var = this.f254246d;
            if (a3Var.f254081b < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: periodical, loop=" + a3Var.f254081b, null);
                return;
            }
            t2 t2Var = a3Var.f254080a;
            int i16 = 0;
            if (t2Var != null && t2Var.f254225b) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: periodical, has task with higher priority", null);
                return;
            }
            if (this.f254247e) {
                a3Var.f254081b = 0;
            }
            int i17 = a3Var.f254081b + 1;
            a3Var.f254081b = i17;
            int i18 = 1;
            int i19 = 0;
            while (i16 < i17) {
                int i26 = i19 + i18;
                i16++;
                i19 = i18;
                i18 = i26;
            }
            long j16 = i18;
            long jL = nl.k.l(nl.k.H, null, 1, null);
            if (jL <= j16) {
                j16 = jL;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "recycle schedule: periodical, loop=" + a3Var.f254081b + ", delayMin=" + j16, null);
            long jLongValue = j16 * (a3.f254075d.a().g() ? 10000L : Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)).longValue();
            a3Var.d("post-40");
            q3.j(q3.f254179n, jLongValue, null, 2, null);
        }
    }
}
