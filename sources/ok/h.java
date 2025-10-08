package ok;

import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes13.dex */
public class h extends g {

    /* renamed from: J, reason: collision with root package name */
    public sk.a f320313J;
    public final Object K;

    public h(rk.h hVar, tk.c cVar) {
        super(hVar, cVar);
        this.K = new Object();
    }

    @Override // ok.g
    public void C(kk.d dVar) {
        nk.k kVar = this.f320290e;
        if (kVar != null) {
            kVar.d();
        }
        B(dVar);
        dVar.a();
    }

    @Override // ok.g
    public void D(kk.d dVar, ByteBuffer byteBuffer, int i16) {
        E(dVar, byteBuffer, i16);
    }

    @Override // ok.d, ok.p
    public void a(int i16) {
        super.a(i16);
        synchronized (this.K) {
            sk.a aVar = this.f320313J;
            if (aVar != null) {
                Object[] objArr = {Integer.valueOf(aVar.f356925j)};
                int i17 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioPcmBasePlayComponent", "seek startPos:%d", objArr);
                aVar.f356925j = i16;
            }
        }
    }

    @Override // ok.g, ok.p
    public void b() {
        super.b();
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderMediaCodecPlay", "releasePlayComponent", null);
        synchronized (this.K) {
            sk.a aVar = this.f320313J;
            if (aVar != null) {
                aVar.e();
                aVar.f356924i = null;
                aVar.f356923h = null;
                aVar.f356917b = null;
                aVar.f356918c = 0;
                aVar.f356919d = 0;
                this.f320313J = null;
            }
        }
    }

    @Override // ok.d, ok.p
    public void c(float f16, float f17) {
        synchronized (this.K) {
            sk.a aVar = this.f320313J;
            if (aVar != null) {
                aVar.i(f16, f17);
            }
        }
    }

    @Override // ok.d, ok.p
    public void d() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderMediaCodecPlay", "pauseOnBackground", null);
        p(5);
        this.f320296k.set(true);
        this.f320298m.set(false);
        k();
    }

    @Override // ok.d, ok.p
    public long getCurrentPosition() {
        synchronized (this.K) {
            sk.a aVar = this.f320313J;
            if (aVar == null) {
                return -1L;
            }
            return aVar.a();
        }
    }

    @Override // ok.d
    public void o() {
    }

    @Override // ok.d, ok.p
    public void pause() {
        super.pause();
        synchronized (this.K) {
            sk.a aVar = this.f320313J;
            if (aVar != null) {
                aVar.b();
            }
        }
    }

    @Override // ok.d
    public void r() {
        AtomicBoolean atomicBoolean;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderMediaCodecPlay", "playAfter", null);
        sk.a aVar = this.f320313J;
        if (aVar != null) {
            aVar.d();
            if (this.f320313J instanceof sk.b) {
                do {
                    atomicBoolean = this.f320295j;
                    boolean z16 = atomicBoolean.get();
                    y();
                    AtomicBoolean atomicBoolean2 = this.f320296k;
                    if (atomicBoolean2.get()) {
                        return;
                    }
                    if (z16) {
                        int i17 = uk.b.f373543a;
                        m2.j("MicroMsg.Mix.AudioDecoderMediaCodecPlay", "need resume if not stop", null);
                        this.f320313J.g();
                    }
                    if (atomicBoolean2.get()) {
                        return;
                    }
                } while (atomicBoolean.get());
            }
        }
    }

    @Override // ok.d
    public void s() {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDecoderMediaCodecPlay", "playBefore", null);
        synchronized (this.K) {
            sk.a aVar = this.f320313J;
            if (aVar != null) {
                aVar.f();
            }
        }
    }

    @Override // ok.d
    public void t(kk.e eVar) {
        if (f().f290809e) {
            this.f320300o = 44100;
            this.f320301p = 2;
        } else {
            this.f320300o = eVar.f290821b;
            this.f320301p = eVar.f290822c;
        }
        byte[] bArr = eVar.f290825f;
        if (!this.f320293h.get()) {
            if (this.f320313J == null) {
                kk.d dVarF = f();
                if (!dVarF.f290806b || dVarF.f290808d > 2000) {
                    this.f320313J = new sk.c(this.f320300o, this.f320301p, dVarF, this);
                } else {
                    this.f320313J = new sk.b(this.f320300o, this.f320301p, dVarF, this);
                }
                this.f320313J.f356922g = this.f320288c.f439325m;
                this.f320313J.i((float) this.f320288c.f439324l, (float) this.f320288c.f439324l);
            }
            sk.a aVar = this.f320313J;
            if (aVar != null) {
                aVar.c(bArr);
            }
        }
        if (eVar.f290826g) {
            lk.h.a().c(eVar);
        }
    }
}
