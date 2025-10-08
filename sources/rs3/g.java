package rs3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f349215d;

    /* renamed from: e */
    public final /* synthetic */ float f349216e;

    public g(boolean z16, float f16) {
        this.f349215d = z16;
        this.f349216e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w65.d dVar;
        try {
            if (!this.f349215d || (dVar = i.f349219a) == null) {
                return;
            }
            dVar.a(this.f349216e);
        } catch (Throwable th6) {
            m2.e("AdHalfScreenLandingPageState", "onHalfScreenHeightChange, exp=" + th6.toString(), null);
        }
    }
}
