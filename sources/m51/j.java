package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.o4;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f302629d;

    /* renamed from: e */
    public final /* synthetic */ int f302630e;

    /* renamed from: f */
    public final /* synthetic */ int f302631f;

    /* renamed from: g */
    public final /* synthetic */ k f302632g;

    public j(k kVar, WeakReference weakReference, int i16, int i17) {
        this.f302632g = kVar;
        this.f302629d = weakReference;
        this.f302630e = i16;
        this.f302631f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5Var = (p5) this.f302629d.get();
        if (p5Var == null) {
            return;
        }
        if (p5Var.S0() != null) {
            p5Var.S0().hideVKB();
        }
        o4 o4VarA = q1.a(p5Var, this.f302630e);
        p5Var.a(this.f302631f, this.f302632g.o(o4VarA != null && o4VarA.a() ? "ok" : "fail"));
    }
}
