package ul5;

import bm5.k;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import pl5.k0;

/* loaded from: classes14.dex */
public class d extends b {

    /* renamed from: h, reason: collision with root package name */
    public final k0 f374137h;

    /* renamed from: i, reason: collision with root package name */
    public long f374138i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f374139m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h f374140n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, k0 k0Var) {
        super(hVar, null);
        this.f374140n = hVar;
        this.f374138i = -1L;
        this.f374139m = true;
        this.f374137h = k0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        boolean zQ;
        if (this.f374131e) {
            return;
        }
        if (this.f374139m) {
            try {
                zQ = ql5.e.q(this, 100, TimeUnit.MILLISECONDS);
            } catch (IOException unused) {
                zQ = false;
            }
            if (!zQ) {
                a(false, null);
            }
        }
        this.f374131e = true;
    }

    @Override // ul5.b, bm5.h0
    public long f0(k kVar, long j16) throws InterruptedException, IOException, NumberFormatException {
        if (j16 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j16);
        }
        if (this.f374131e) {
            throw new IllegalStateException("closed");
        }
        if (!this.f374139m) {
            return -1L;
        }
        long j17 = this.f374138i;
        if (j17 == 0 || j17 == -1) {
            h hVar = this.f374140n;
            if (j17 != -1) {
                hVar.f374149c.V0();
            }
            try {
                this.f374138i = hVar.f374149c.t0();
                String strTrim = hVar.f374149c.V0().trim();
                if (this.f374138i < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f374138i + strTrim + "\"");
                }
                if (this.f374138i == 0) {
                    this.f374139m = false;
                    tl5.g.d(hVar.f374147a.f328570o, this.f374137h, hVar.h());
                    a(true, null);
                }
                if (!this.f374139m) {
                    return -1L;
                }
            } catch (NumberFormatException e16) {
                throw new ProtocolException(e16.getMessage());
            }
        }
        long jF0 = super.f0(kVar, Math.min(j16, this.f374138i));
        if (jF0 != -1) {
            this.f374138i -= jF0;
            return jF0;
        }
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        a(false, protocolException);
        throw protocolException;
    }
}
