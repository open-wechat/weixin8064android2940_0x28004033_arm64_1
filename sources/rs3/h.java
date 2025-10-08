package rs3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f349217d;

    /* renamed from: e */
    public final /* synthetic */ boolean f349218e;

    public h(boolean z16, boolean z17) {
        this.f349217d = z16;
        this.f349218e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            w65.d dVar = i.f349219a;
            if (dVar == null) {
                return;
            }
            boolean z16 = this.f349217d;
            boolean z17 = this.f349218e;
            if (z16) {
                dVar.c(true, z17, 0);
            } else {
                dVar.c(false, z17, 0);
                if (!z17) {
                    i.f349219a.b();
                    i.e(null);
                }
            }
        } catch (Throwable th6) {
            m2.e("AdHalfScreenLandingPageState", "onHalfScreenAnimationChange, exp=" + th6.toString(), null);
        }
    }
}
