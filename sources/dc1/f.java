package dc1;

import android.view.MotionEvent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import zc1.k0;

/* loaded from: classes6.dex */
public final class f implements ga1.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f209947a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f209948b;

    public f(h0 h0Var, h0 h0Var2) {
        this.f209947a = h0Var;
        this.f209948b = h0Var2;
    }

    @Override // ga1.g
    public void a(int i16, int i17) {
        if (i16 <= 0 || i17 <= 0) {
            return;
        }
        f0 f0Var = new f0();
        f0Var.f292775d = i16;
        if (i16 > 4096) {
            m2.s("MicroMsg.SkylineNativeViewFactoryRichText", "width:" + f0Var.f292775d + " exceed the limit.", null);
            f0Var.f292775d = 4096;
        }
        f0 f0Var2 = new f0();
        f0Var2.f292775d = i17;
        if (i17 > 4096) {
            m2.s("MicroMsg.SkylineNativeViewFactoryRichText", "height:" + f0Var2.f292775d + " exceed the limit.", null);
            f0Var2.f292775d = 4096;
        }
        k0.b(new d(f0Var, f0Var2, this.f209947a, this.f209948b));
    }

    @Override // ga1.g
    public void b(String params) {
        o.g(params, "params");
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", "operateWithParams params:".concat(params), null);
    }

    @Override // ga1.g
    public void c(String params) {
        o.g(params, "params");
        k0.b(new c(this.f209948b, this.f209947a, params));
    }

    @Override // ga1.g
    public void d(String params) {
        o.g(params, "params");
        k0.b(new e(params, this.f209947a, this.f209948b));
    }

    @Override // ga1.g
    public void onTouchEvent(MotionEvent motionEvent) {
        o.g(motionEvent, "motionEvent");
    }

    @Override // ga1.g
    public void pause() {
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", "pause", null);
    }

    @Override // ga1.g
    public void resume() {
        m2.j("MicroMsg.SkylineNativeViewFactoryRichText", "resume", null);
    }
}
