package ki1;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.ball.view.FloatMenuView;

/* loaded from: classes13.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u1 f289860d;

    public t1(u1 u1Var) {
        this.f289860d = u1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        u1 u1Var = this.f289860d;
        h3 h3Var = u1Var.f289867e;
        if (!(h3Var instanceof wh1.k) || ((wh1.k) h3Var).f392034d == null) {
            return;
        }
        FloatMenuView.b(u1Var.f289868f.f289876a, ((wh1.k) h3Var).f392034d, ((wh1.k) h3Var).f392035e);
    }
}
