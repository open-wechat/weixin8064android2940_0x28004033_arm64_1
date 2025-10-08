package qh;

import com.tencent.matrix.util.JavaMemInfo;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.NativeMemInfo;
import kotlin.jvm.internal.c0;

/* loaded from: classes11.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f336955d;

    public m(o oVar) {
        this.f336955d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        o oVar = this.f336955d;
        oVar.getClass();
        MemInfo memInfoB = MemInfo.f34508p.b();
        c0 c0Var = new c0();
        c0Var.f292771d = false;
        p pVar = oVar.f336959c;
        q qVar = pVar.f336960a;
        JavaMemInfo javaMemInfo = memInfoB.f34512g;
        kotlin.jvm.internal.o.d(javaMemInfo);
        oh5.l lVar = new oh5.l("java", Boolean.valueOf(qVar.a(javaMemInfo.f34504f, new i(memInfoB, c0Var))));
        NativeMemInfo nativeMemInfo = memInfoB.f34513h;
        kotlin.jvm.internal.o.d(nativeMemInfo);
        oh5.l lVar2 = new oh5.l("native", Boolean.valueOf(pVar.f336961b.a(nativeMemInfo.f34520f, new j(memInfoB, c0Var))));
        kotlin.jvm.internal.o.d(memInfoB.f34516n);
        oh5.l lVar3 = new oh5.l("debugPss", Boolean.valueOf(pVar.f336962c.a(r4.f34527d, new k(memInfoB, c0Var))));
        kotlin.jvm.internal.o.d(memInfoB.f34515m);
        oh5.l[] lVarArr = {lVar, lVar2, lVar3, new oh5.l("amsPss", Boolean.valueOf(pVar.f336963d.a(r4.f34527d, new l(memInfoB, c0Var))))};
        for (int i16 = 0; i16 < 4; i16++) {
            vi.j.c("Matrix.monitor.BackgroundMemoryMonitor", "is over threshold ? " + lVarArr[i16], new Object[0]);
        }
        int i17 = 0;
        while (true) {
            if (i17 >= 4) {
                z16 = false;
                break;
            } else {
                if (((Boolean) lVarArr[i17].f319908e).booleanValue()) {
                    z16 = true;
                    break;
                }
                i17++;
            }
        }
        vi.j.c("Matrix.monitor.BackgroundMemoryMonitor", "check: overThreshold: " + z16 + ", shouldCallback: " + c0Var.f292771d + ' ' + memInfoB, new Object[0]);
        if (z16 && c0Var.f292771d) {
            vi.j.c("Matrix.monitor.BackgroundMemoryMonitor", "report over threshold", new Object[0]);
            pVar.f336967h.invoke(memInfoB);
        }
    }
}
