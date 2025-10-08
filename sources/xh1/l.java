package xh1;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l implements tw4.d {

    /* renamed from: a */
    public final /* synthetic */ boolean f423767a;

    /* renamed from: b */
    public final /* synthetic */ Activity f423768b;

    public l(boolean z16, Activity activity) {
        this.f423767a = z16;
        this.f423768b = activity;
    }

    @Override // tw4.d
    public final void onComplete(boolean z16) {
        StringBuilder sb6 = new StringBuilder("convertActivityToTranslucent onComplete: ");
        sb6.append(z16);
        sb6.append(", retry: ");
        boolean z17 = this.f423767a;
        sb6.append(z17);
        m2.j("MicroMsg.FloatBallPageAnimationUtils", sb6.toString(), null);
        if (z16 || z17) {
            return;
        }
        m.a(this.f423768b, true);
    }
}
