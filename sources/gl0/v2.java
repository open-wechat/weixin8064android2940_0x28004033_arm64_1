package gl0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a3 f254238d;

    public v2(a3 a3Var) {
        this.f254238d = a3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a3 a3VarA = a3.f254075d.a();
        int i16 = (a3VarA.k() && nl.k.j(nl.k.E, null, 1, null) && a3VarA.i() > 0) ? 1 : -1;
        if (i16 <= 0 || i16 > 1440) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: continuous, delayMin=" + i16, null);
            return;
        }
        if (j2.f254113c.a()) {
            a3 a3Var = this.f254238d;
            t2 t2Var = a3Var.f254080a;
            if (t2Var != null && t2Var.f254225b) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "abort: continuous, has task with higher priority", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "recycle schedule: continuous, delayMin=" + i16, null);
            long j16 = (long) (i16 * CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL);
            if (a3Var.g()) {
                j16 = 30000;
            }
            a3Var.d("post-1");
            q3.j(q3.f254176h, j16, null, 2, null);
        }
    }
}
