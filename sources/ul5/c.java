package ul5;

import bm5.f0;
import bm5.j0;
import bm5.k;
import bm5.r;
import com.tencent.midas.comm.log.util.APLogFileUtil;

/* loaded from: classes14.dex */
public final class c implements f0 {

    /* renamed from: d, reason: collision with root package name */
    public final r f374134d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f374135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f374136f;

    public c(h hVar) {
        this.f374136f = hVar;
        this.f374134d = new r(hVar.f374150d.h());
    }

    @Override // bm5.f0
    public void C1(k kVar, long j16) {
        if (this.f374135e) {
            throw new IllegalStateException("closed");
        }
        if (j16 == 0) {
            return;
        }
        h hVar = this.f374136f;
        hVar.f374150d.U(j16);
        hVar.f374150d.J0(APLogFileUtil.SEPARATOR_LINE);
        hVar.f374150d.C1(kVar, j16);
        hVar.f374150d.J0(APLogFileUtil.SEPARATOR_LINE);
    }

    @Override // bm5.f0, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f374135e) {
            return;
        }
        this.f374135e = true;
        this.f374136f.f374150d.J0("0\r\n\r\n");
        h hVar = this.f374136f;
        r rVar = this.f374134d;
        hVar.getClass();
        j0 j0Var = rVar.f17074e;
        rVar.f17074e = j0.f17061d;
        j0Var.a();
        j0Var.b();
        this.f374136f.f374151e = 3;
    }

    @Override // bm5.f0, java.io.Flushable
    public synchronized void flush() {
        if (this.f374135e) {
            return;
        }
        this.f374136f.f374150d.flush();
    }

    @Override // bm5.f0
    public j0 h() {
        return this.f374134d;
    }
}
