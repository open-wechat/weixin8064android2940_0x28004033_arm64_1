package la4;

import android.content.Context;
import com.tencent.mm.vfs.w6;
import rd5.t0;
import wq4.c96;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c96 f297034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f297035e;

    public m(o oVar, c96 c96Var, Context context) {
        this.f297034d = c96Var;
        this.f297035e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        c96 c96Var = this.f297034d;
        if (c96Var != null) {
            int i16 = c96Var.f396257t;
            if ((i16 == 4 || i16 == 3) && w6.k(c96Var.f396245e) && yj.b.a(this.f297034d.f396245e) && ly2.e.n(this.f297034d.f396245e)) {
                ((t0) t0.f344539d).B(new l(this));
            }
        }
    }
}
