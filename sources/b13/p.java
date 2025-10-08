package b13;

import android.content.Intent;
import com.tencent.mm.plugin.location.ui.RedirectUI;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f11043d;

    /* renamed from: e */
    public final /* synthetic */ double f11044e;

    /* renamed from: f */
    public final /* synthetic */ double f11045f;

    /* renamed from: g */
    public final /* synthetic */ RedirectUI f11046g;

    public p(RedirectUI redirectUI, Intent intent, double d16, double d17) {
        this.f11046g = redirectUI;
        this.f11043d = intent;
        this.f11044e = d16;
        this.f11045f = d17;
    }

    @Override // java.lang.Runnable
    public void run() {
        RedirectUI redirectUI = this.f11046g;
        Intent intent = this.f11043d;
        double d16 = this.f11044e;
        double d17 = this.f11045f;
        int i16 = RedirectUI.f135979o;
        redirectUI.B6(intent, d16, d17);
    }
}
