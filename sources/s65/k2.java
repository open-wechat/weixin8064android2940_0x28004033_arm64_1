package s65;

import android.view.View;
import com.tencent.mm.rfx.RfxPagView;
import java.util.concurrent.ConcurrentHashMap;
import org.libpag.PAGView;

/* loaded from: classes14.dex */
public final class k2 {

    /* renamed from: a */
    public static final k2 f352543a = new k2();

    /* renamed from: b */
    public static final oh5.g f352544b = oh5.h.a(j2.f352518d);

    static {
        new ConcurrentHashMap();
    }

    public final void a(View view, double d16, int i16) {
        if (view == null) {
            return;
        }
        h2 h2Var = (h2) ((oh5.n) f352544b).getValue();
        h2Var.getClass();
        if (h2Var.f352478a == 0) {
            return;
        }
        if (view instanceof PAGView) {
            g2 g2Var = h2Var.f352479b;
            g2Var.f352451f++;
            g2Var.f352452g += i16;
            g2Var.f352454i += d16;
            double d17 = d16 / i16;
            if (d17 > g2Var.f352453h) {
                g2Var.f352453h = d17;
                return;
            }
            return;
        }
        if (view instanceof RfxPagView) {
            g2 g2Var2 = h2Var.f352479b;
            g2Var2.f352447b++;
            g2Var2.f352448c += i16;
            g2Var2.f352450e += d16;
            double d18 = d16 / i16;
            if (d18 > g2Var2.f352449d) {
                g2Var2.f352449d = d18;
            }
        }
    }
}
