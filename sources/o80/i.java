package o80;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.d1;
import com.tencent.mm.ui.widget.dialog.r3;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes7.dex */
public final class i implements u0 {

    /* renamed from: d */
    public final /* synthetic */ d1 f317298d;

    public i(d1 d1Var) {
        this.f317298d = d1Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        r3 r3Var;
        d1 d1Var = this.f317298d;
        if (o.b(n1Var, d1Var)) {
            s1 s1VarD = j1.d();
            d1Var.getClass();
            s1VarD.s(594, this);
            WeakReference weakReference = k.f317305b;
            if (weakReference == null || (r3Var = (r3) weakReference.get()) == null) {
                return;
            }
            r3Var.dismiss();
        }
    }
}
