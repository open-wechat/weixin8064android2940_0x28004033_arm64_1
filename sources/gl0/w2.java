package gl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f254241d;

    public w2(a3 a3Var) {
        this.f254241d = a3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jF = a3.f254075d.a().f();
        if (jF < 0 || jF > 1440) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: deepBg, delayMin=" + jF, null);
            x0.f254243a.c("RECYCLE_DEEP_BG", "check-fail", "invalidPostMin");
            return;
        }
        if (j2.f254115e.a()) {
            a3 a3Var = this.f254241d;
            t2 t2Var = a3Var.f254080a;
            boolean z16 = false;
            if (t2Var != null && t2Var.f254225b) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: deepBg, has task with higher priority", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "recycle schedule: deepBg, delayMin=" + jF, null);
            long j16 = jF * ((long) CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            a3Var.d("post-3");
            q3.j(q3.f254178m, j16, null, 2, null);
        }
    }
}
