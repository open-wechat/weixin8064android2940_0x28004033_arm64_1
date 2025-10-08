package lz1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f301512d;

    public t(w wVar) {
        this.f301512d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f301512d.f301532r) {
            if (this.f301512d.f301526l) {
                m2.j("MicroMsg.NumberFaceMotion", "hy: user already start. do nothing", null);
            } else {
                m2.s("MicroMsg.NumberFaceMotion", "hy: not triggered symbol. auto start", null);
                w wVar = this.f301512d;
                wVar.f301526l = true;
                w.k(wVar);
            }
        }
    }
}
