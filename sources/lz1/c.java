package lz1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements hw0.c {

    /* renamed from: a */
    public final /* synthetic */ f f301472a;

    public c(f fVar) {
        this.f301472a = fVar;
    }

    @Override // hw0.c
    public void a(short[] sArr, int i16) {
    }

    @Override // hw0.c
    public void b() {
        e eVar = this.f301472a.f301476a;
        if (eVar != null) {
            ((v) eVar).a(11);
        }
    }

    @Override // hw0.c
    public void c(long j16) {
    }

    @Override // hw0.c
    public void d(long j16) {
        e eVar = this.f301472a.f301476a;
        if (eVar != null) {
            v vVar = (v) eVar;
            synchronized (vVar.f301514a.f301532r) {
                m2.j("MicroMsg.NumberFaceMotion", "hy: triggered read symbol", null);
                w wVar = vVar.f301514a;
                if (!wVar.f301526l && wVar.f301527m) {
                    wVar.f301526l = true;
                    w.k(wVar);
                }
            }
        }
    }
}
