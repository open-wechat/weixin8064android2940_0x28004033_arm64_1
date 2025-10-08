package qk;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f337701d;

    public a(b bVar) {
        this.f337701d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(-19);
        if (this.f337701d.e()) {
            int i16 = uk.b.f373543a;
            m2.e("MicroMsg.Mix.AudioMixController", "stop and exit", null);
            return;
        }
        while (!this.f337701d.e()) {
            b bVar = this.f337701d;
            synchronized (bVar.f337708g) {
                while (!bVar.e() && bVar.f337705d.get()) {
                    try {
                        int i17 = uk.b.f373543a;
                        m2.j("MicroMsg.Mix.AudioMixController", "waitMix", null);
                        bVar.f337708g.wait();
                    } catch (Exception e16) {
                        int i18 = uk.b.f373543a;
                        m2.n("MicroMsg.Mix.AudioMixController", e16, "waitMix", new Object[0]);
                    } finally {
                    }
                }
            }
            if (this.f337701d.e()) {
                return;
            }
            System.nanoTime();
            ArrayList arrayList = (ArrayList) this.f337701d.h();
            if (arrayList.size() > 0) {
                long jNanoTime = System.nanoTime();
                kk.b bVarA = ((c) this.f337701d.f337702a).a(arrayList);
                long jNanoTime2 = System.nanoTime();
                b bVar2 = this.f337701d;
                bVar2.f337723v++;
                bVar2.f337724w += jNanoTime2 - jNanoTime;
                if (bVarA != null) {
                    bVarA.f290804d.addAll(bVar2.f337721t);
                    bVar2.f337721t.clear();
                    rk.h hVar = bVar2.f337703b;
                    if (hVar.f346692d.get()) {
                        int i19 = uk.b.f373543a;
                        m2.e("MicroMsg.Mix.AudioMixPlayerImpl", "exit, not to add MixBuff queue", null);
                    } else {
                        synchronized (hVar.f346694f) {
                            while (((ArrayDeque) hVar.f346693e).size() >= 2 && !hVar.f346692d.get()) {
                                try {
                                    hVar.f346694f.wait();
                                } catch (InterruptedException e17) {
                                    int i26 = uk.b.f373543a;
                                    m2.n("MicroMsg.Mix.AudioMixPlayerImpl", e17, "enqueueMixBuffer", new Object[0]);
                                }
                            }
                            ((ArrayDeque) hVar.f346693e).add(bVarA);
                            hVar.f346694f.notifyAll();
                        }
                    }
                }
                this.f337701d.i(arrayList);
                arrayList.clear();
            }
        }
        int i27 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioMixController", "mix thread stop and exit", null);
    }
}
