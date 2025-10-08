package p23;

import com.tencent.mm.plugin.magicbrush.u3;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class x0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f323929d;

    /* renamed from: e */
    public final /* synthetic */ int f323930e;

    /* renamed from: f */
    public final /* synthetic */ boolean f323931f;

    public x0(a1 a1Var, int i16, boolean z16) {
        this.f323929d = a1Var;
        this.f323930e = i16;
        this.f323931f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u3 u3Var;
        a1 a1Var = this.f323929d;
        HashMap map = a1Var.f323786i;
        int i16 = this.f323930e;
        String str = (String) map.get(Integer.valueOf(i16));
        if (str == null || (u3Var = (u3) ((oh5.l) a1Var.f323780c.invoke(str)).f319908e) == null) {
            return;
        }
        u3Var.A7(str, i16, this.f323931f);
    }
}
