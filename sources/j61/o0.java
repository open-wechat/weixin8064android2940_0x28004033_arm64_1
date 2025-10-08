package j61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p5 f277555d;

    /* renamed from: e */
    public final /* synthetic */ int f277556e;

    /* renamed from: f */
    public final /* synthetic */ long f277557f;

    public o0(p0 p0Var, p5 p5Var, int i16, long j16) {
        this.f277555d = p5Var;
        this.f277556e = i16;
        this.f277557f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        za zaVar = this.f277555d.L;
        if (zaVar == null) {
            return;
        }
        zaVar.H(this.f277556e, this.f277557f);
    }
}
