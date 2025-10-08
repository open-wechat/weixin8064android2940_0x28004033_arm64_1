package jw1;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import nl.g0;
import ph5.b0;

/* loaded from: classes6.dex */
public final /* synthetic */ class c$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        m2.s("MicroMsg.KillselfMonitor", "on kill proc: runtimeExit, pid=" + Process.myPid(), null);
        g0.f312543a.d(b0.c(Integer.valueOf(Process.myPid())));
    }
}
