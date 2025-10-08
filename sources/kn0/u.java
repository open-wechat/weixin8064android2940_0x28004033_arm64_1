package kn0;

import com.tencent.mm.sdk.platformtools.m2;
import w63.e1;

/* loaded from: classes13.dex */
public class u implements v63.o {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f291716d;

    public u(c0 c0Var) {
        this.f291716d = c0Var;
    }

    @Override // v63.o
    public boolean a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            m2.e("MicroMsg.Media.X264MP4MuxRecorder", "preview callback data is null", null);
            return false;
        }
        c0 c0Var = this.f291716d;
        e1 e1Var = c0Var.f291615p;
        w63.l lVar = e1Var.f389237a;
        w63.l lVar2 = w63.l.Start;
        w63.l lVar3 = w63.l.PrepareStop;
        if (lVar != lVar2 && lVar != lVar3) {
            return false;
        }
        if (lVar == lVar3) {
            e1Var.f389237a = w63.l.WaitStop;
        }
        c0Var.f291622w.a(1L);
        a aVar = c0Var.f291607h;
        if (aVar != null) {
            aVar.f389331j = true;
        }
        long jNanoTime = System.nanoTime();
        t tVar = new t(this);
        om0.k kVar = c0Var.F;
        kVar.getClass();
        kVar.d(new om0.f(kVar, bArr, jNanoTime, tVar));
        c0Var.f291621v.a(1L);
        return true;
    }
}
