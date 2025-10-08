package pl3;

import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Printer;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class g implements Printer {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f328202d;

    public g(i iVar) {
        this.f328202d = iVar;
    }

    @Override // android.util.Printer
    public final void println(String str) {
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        kotlin.jvm.internal.o.d(str);
        boolean zW = wk5.i0.w(str, ">>>", false);
        i iVar = this.f328202d;
        if (!zW) {
            if (!wk5.i0.w(str, "<<<", false) || (q3Var = iVar.f328221b) == null) {
                return;
            }
            q3Var.removeCallbacks(iVar.f328223d);
            return;
        }
        if (iVar.f328220a == null) {
            HandlerThread handlerThread = new HandlerThread("RepairerBlockMonitorThread");
            handlerThread.start();
            iVar.f328221b = new com.tencent.mm.sdk.platformtools.q3(handlerThread.getLooper());
            iVar.f328220a = handlerThread;
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var2 = iVar.f328221b;
        if (q3Var2 != null) {
            q3Var2.removeCallbacks(iVar.f328223d);
        }
        iVar.f328223d = new h(iVar);
        boolean z16 = x8.f182599a;
        iVar.f328224e = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.q3 q3Var3 = iVar.f328221b;
        if (q3Var3 != null) {
            q3Var3.postAtTime(iVar.f328223d, SystemClock.uptimeMillis() + iVar.f328226g);
        }
    }
}
