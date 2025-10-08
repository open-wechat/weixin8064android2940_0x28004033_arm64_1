package bf;

import android.view.KeyEvent;
import com.tencent.mm.plugin.appbrand.ec;

/* loaded from: classes8.dex */
public final class w1 extends ec {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c2 f15002c;

    public w1(c2 c2Var) {
        this.f15002c = c2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ec
    public boolean a(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (1 == event.getAction()) {
            return false;
        }
        c2 c2Var = this.f15002c;
        c2.b(c2Var, null, 0);
        c2Var.f();
        return true;
    }
}
