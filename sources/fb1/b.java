package fb1;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.platform.window.activity.r0;
import com.tencent.mm.plugin.appbrand.ui.ma;
import java.util.concurrent.atomic.AtomicReference;
import nb1.g;

/* loaded from: classes8.dex */
public abstract class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f227664a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f227665b;

    public b(p5 p5Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.f227665b = atomicReference;
        atomicReference.set(d.SHOWN);
        this.f227664a = p5Var;
    }

    @Override // fb1.e
    public void c() {
        Activity activityR;
        p5 p5Var = this.f227664a;
        g gVar = p5Var.Y;
        if (!(gVar instanceof r0) || (activityR = ((r0) gVar).r()) == null) {
            return;
        }
        ((ud.a) p5Var.b(ud.a.class)).getClass();
        ma.g(activityR, false);
    }

    @Override // fb1.e
    public d getCurrentState() {
        return (d) this.f227665b.get();
    }
}
