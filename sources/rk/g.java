package rk;

import java.util.Arrays;
import v93.p;

/* loaded from: classes13.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kk.c f346687d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f346688e;

    public g(h hVar, kk.c cVar) {
        this.f346688e = hVar;
        this.f346687d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f346688e;
        if (hVar.f346698j != null) {
            kk.c cVar = this.f346687d;
            cVar.f290802b = 2;
            hVar.getClass();
            cVar.f290801a = 44100;
            b bVar = this.f346688e.f346698j;
            kk.c cVar2 = this.f346687d;
            v93.i iVar = ((p) bVar).f380422a;
            v93.b bVar2 = iVar.L;
            if (bVar2 != null) {
                bVar2.a(iVar.M, 1, cVar2.f290802b, cVar2.f290801a, cVar2.f290803c);
            }
            if (lk.g.f298509d == null) {
                synchronized (lk.g.class) {
                    if (lk.g.f298509d == null) {
                        lk.g.f298509d = new lk.g();
                    }
                }
            }
            lk.g gVar = lk.g.f298509d;
            synchronized (gVar) {
                if (cVar2 != null) {
                    if (cVar2.f290803c != null) {
                        cVar2.f290802b = 0;
                        cVar2.f290801a = 0;
                        cVar2.f290804d.clear();
                        byte[] bArr = cVar2.f290803c;
                        Arrays.fill(bArr, 0, bArr.length, (byte) 0);
                        gVar.f298510a.add(0, cVar2);
                        gVar.f298512c--;
                    }
                }
            }
        }
    }
}
