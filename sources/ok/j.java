package ok;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public abstract class j {
    public static p a(rk.h hVar, tk.c cVar, int i16, boolean z16) {
        d hVar2 = i16 != 2 ? i16 != 3 ? (cVar == null || !cVar.a().f439338z) ? new h(hVar, cVar) : new g(hVar, cVar) : new i(hVar, cVar) : new f(hVar, cVar);
        hVar2.f320302q = hVar2.f320287b.a().f439317e;
        hVar2.f320295j.set(false);
        hVar2.f320296k.set(false);
        if (hVar2.f320287b != null) {
            hVar2.f320287b.connect();
        }
        hVar2.p(1);
        if (z16) {
            int i17 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioDecoderBase", "preload", null);
            hVar2.f320293h.set(true);
            hVar2.p(10);
        }
        return hVar2;
    }
}
