package aw0;

import com.tencent.mm.storage.i8;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f10037d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2 f10038e;

    public y1(a2 a2Var, t0 t0Var) {
        this.f10038e = a2Var;
        this.f10037d = t0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f10037d.f9939b;
        synchronized (this.f10038e.f9677a) {
            Iterator it = this.f10038e.f9677a.iterator();
            while (it.hasNext()) {
                i8 i8Var = (i8) it.next();
                if (i8Var != null && i8Var.getMsgId() == j16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PreloadVideoService", "%d find msg[%d], remove now", Integer.valueOf(this.f10038e.hashCode()), Long.valueOf(j16));
                    it.remove();
                }
            }
        }
        this.f10038e.e(true);
        a2 a2Var = this.f10038e;
        t0 t0Var = a2Var.f9685i;
        if (t0Var != null) {
            t0Var.f9955r = null;
        }
        a2Var.f9685i = null;
        a2.b(a2Var, 111, 1);
        a2 a2Var2 = this.f10038e;
        a2Var2.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new x1(a2Var2));
    }
}
