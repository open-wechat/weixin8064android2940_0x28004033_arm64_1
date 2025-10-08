package mk;

import ok.m;
import ok.n;

/* loaded from: classes13.dex */
public class d extends n {

    /* renamed from: g, reason: collision with root package name */
    public e f305671g;

    public d(e eVar, String str, int i16) {
        super(str, i16);
        this.f305671g = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f305671g;
        if (eVar != null) {
            eVar.a();
            this.f305671g.end();
        }
        this.f305671g = null;
        m.c(this);
    }
}
