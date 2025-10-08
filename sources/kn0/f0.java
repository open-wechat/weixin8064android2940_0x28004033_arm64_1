package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import w63.y0;

/* loaded from: classes13.dex */
public class f0 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f291630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f291631e;

    public f0(o0 o0Var, Runnable runnable) {
        this.f291631e = o0Var;
        this.f291630d = runnable;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MMSightFFMpegRecorder_stop";
    }

    @Override // java.lang.Runnable
    public void run() {
        n0 n0Var;
        n0 n0Var2;
        o0 o0Var = this.f291631e;
        Runnable runnable = this.f291630d;
        o0Var.f291662c.a(w63.l.WaitStop);
        y0 y0Var = o0Var.f291661b;
        if (y0Var != null) {
            int i16 = y0Var.f389389a;
            float fA = (y0Var.f389390b * 1000.0f) / o0Var.f291661b.a();
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "stop, bufID %d, frameCount %d, duration %dms, %.6ffps", Integer.valueOf(i16), Integer.valueOf(o0Var.f291661b.f389390b), Long.valueOf(o0Var.f291661b.a()), Float.valueOf(fA));
            m2.j("MicroMsg.X264YUVMP4MuxRecorder", "stop, accumulatePauseTime:%s", Long.valueOf(o0Var.K));
            int iA = (int) o0Var.f291661b.a();
            o0Var.f291667h = iA;
            long j16 = o0Var.K;
            if (j16 > 0) {
                o0Var.f291667h = (int) (iA - j16);
            }
            o0Var.f291668i = fA;
            o0Var.f291661b.c();
            n0 n0Var3 = o0Var.f291663d;
            if (n0Var3 != null) {
                n0Var3.f291649g = fA;
                n0Var3.f291650h = o0Var.f291667h;
                n0Var3.f291656q = runnable;
                n0Var3.f291651i = true;
                n0Var3.b();
            }
        }
        a aVar = o0Var.f291660a;
        if (aVar != null && !o0Var.f291659J) {
            aVar.f(new g0(o0Var));
        } else if (o0Var.M && (n0Var = o0Var.f291663d) != null) {
            n0Var.f291652m = true;
        }
        o0Var.f291662c.a(w63.l.Stop);
        o0Var.F = yj.k.b(o0Var.f291666g);
        if (o0Var.f291663d == null) {
            m2.e("MicroMsg.X264YUVMP4MuxRecorder", "encodeRunnable is null!, directly call stopcallback", null);
            o0Var.reset();
            x3.h(runnable);
        }
        if (!o0Var.f291659J || (n0Var2 = o0Var.f291663d) == null) {
            return;
        }
        n0Var2.f291652m = true;
    }
}
