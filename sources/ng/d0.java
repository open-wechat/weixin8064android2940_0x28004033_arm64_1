package ng;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingQueue;
import r11.m0;
import r11.n0;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f311004d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Object obj) {
        super(1);
        this.f311004d = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge.n nVarQ;
        t it = (t) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if ((it instanceof v) && (nVarQ = ((hd.d) ((v) it)).f260583a.Q()) != null && nVarQ.M != null) {
            nVarQ.M.f341413a.E.set(true);
            r11.f0 f0Var = nVarQ.M.f341413a;
            f0Var.getClass();
            LinkedList linkedList = new LinkedList(f0Var.D);
            ((LinkedBlockingQueue) f0Var.D).clear();
            while (!linkedList.isEmpty()) {
                n0 n0Var = (n0) linkedList.poll();
                q3 q3Var = n0Var.f341434g;
                if (q3Var != null) {
                    n0Var.f341434g.removeCallbacks(n0Var.f341433f);
                    if (Looper.myLooper() == q3Var.getLooper()) {
                        ((m0) n0Var.f341433f).run();
                    } else {
                        n0Var.c(n0Var.f341428a);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
