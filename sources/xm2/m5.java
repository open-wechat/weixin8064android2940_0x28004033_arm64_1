package xm2;

import java.util.HashMap;
import java.util.Objects;
import java.util.Stack;

/* loaded from: classes14.dex */
public final class m5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o5 f425057d;

    /* renamed from: e */
    public final /* synthetic */ s5 f425058e;

    /* renamed from: f */
    public final /* synthetic */ boolean f425059f;

    public m5(o5 o5Var, s5 s5Var, boolean z16) {
        this.f425057d = o5Var;
        this.f425058e = s5Var;
        this.f425059f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o5 o5Var = this.f425057d;
        Objects.toString(o5Var);
        s5 s5Var = this.f425058e;
        Objects.toString(s5Var);
        if (this.f425059f) {
            s5Var.f425168a.quit();
            for (q5 q5Var : s5Var.f425172e) {
                q5Var.f425130d = null;
                q5Var.f425129c.a();
                q5Var.f425128b.release();
            }
            s5Var.f425170c.release();
        } else {
            long j16 = o5Var.f425102e;
            if (j16 != 0) {
                s5Var.f425170c.releaseSwapChain(j16);
                o5Var.f425102e = 0L;
            }
            long j17 = o5Var.f425100c;
            if (j17 != 0) {
                if (j17 == 0) {
                    s5Var.getClass();
                } else {
                    s5Var.f425173f.push(Long.valueOf(j17));
                }
                o5Var.f425100c = 0L;
            }
            q5 q5Var2 = o5Var.f425101d;
            if (q5Var2 != null) {
                s5Var.getClass();
                q5Var2.f425130d = null;
                s5Var.f425172e.push(q5Var2);
            }
            o5Var.f425101d = null;
            r5 r5Var = o5Var.f425099b;
            if (r5Var != null) {
                HashMap map = s5Var.f425171d;
                int i16 = r5Var.f425148a;
                Stack stack = (Stack) map.get(Integer.valueOf(i16));
                if (stack == null) {
                    stack = new Stack();
                    map.put(Integer.valueOf(i16), stack);
                }
                stack.push(Long.valueOf(r5Var.f425149b));
            }
            o5Var.f425099b = null;
        }
        Objects.toString(o5Var);
        Objects.toString(s5Var);
    }
}
