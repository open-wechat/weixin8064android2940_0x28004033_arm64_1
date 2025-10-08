package kn0;

import android.opengl.GLES20;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import w63.e1;

/* loaded from: classes13.dex */
public class x implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f291717d;

    public x(c0 c0Var) {
        this.f291717d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        synchronized (this.f291717d.f291600a) {
            if (this.f291717d.f291608i != null) {
                GLES20.glFinish();
                c0 c0Var = this.f291717d;
                jm0.w wVar = c0Var.f291608i;
                long j16 = c0Var.f291609j;
                boolean z16 = x8.f182599a;
                wVar.b((SystemClock.elapsedRealtime() - j16) * 1000000);
            }
            c0 c0Var2 = this.f291717d;
            jm0.w wVar2 = c0Var2.f291608i;
            if (wVar2 != null && c0Var2.f291615p.f389237a == w63.l.WaitStop) {
                wVar2.d();
                a aVar = this.f291717d.f291607h;
                if (aVar != null) {
                    aVar.f(new w(this));
                }
                this.f291717d.F.e();
                c0 c0Var3 = this.f291717d;
                c0Var3.getClass();
                m2.o("MicroMsg.Media.X264MP4MuxRecorder", "stopImpl", new Object[0]);
                ot4.d.b(new a0(c0Var3), "X264MP4MuxRecorder_stop");
                e1 e1Var = this.f291717d.f291615p;
                if (e1Var != null) {
                    e1Var.a(w63.l.Stop);
                }
            }
        }
        return null;
    }
}
