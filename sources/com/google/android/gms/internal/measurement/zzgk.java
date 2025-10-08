package com.google.android.gms.internal.measurement;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes11.dex */
final class zzgk extends Thread {
    private final /* synthetic */ zzgg zzalz;
    private final Object zzamc;
    private final BlockingQueue<zzgj<?>> zzamd;

    public zzgk(zzgg zzggVar, String str, BlockingQueue<zzgj<?>> blockingQueue) {
        this.zzalz = zzggVar;
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(blockingQueue);
        this.zzamc = new Object();
        this.zzamd = blockingQueue;
        setName(str);
    }

    private final void zza(InterruptedException interruptedException) {
        this.zzalz.zzge().zzip().zzg(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException {
        boolean z16 = false;
        while (!z16) {
            try {
                this.zzalz.zzalv.acquire();
                z16 = true;
            } catch (InterruptedException e16) {
                zza(e16);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                zzgj<?> zzgjVarPoll = this.zzamd.poll();
                if (zzgjVarPoll == null) {
                    synchronized (this.zzamc) {
                        if (this.zzamd.peek() == null && !this.zzalz.zzalw) {
                            try {
                                this.zzamc.wait(30000L);
                            } catch (InterruptedException e17) {
                                zza(e17);
                            }
                        }
                    }
                    synchronized (this.zzalz.zzalu) {
                        if (this.zzamd.peek() == null) {
                            break;
                        }
                    }
                } else {
                    Process.setThreadPriority(zzgjVarPoll.zzamb ? threadPriority : 10);
                    zzgjVarPoll.run();
                }
            }
            synchronized (this.zzalz.zzalu) {
                this.zzalz.zzalv.release();
                this.zzalz.zzalu.notifyAll();
                if (this == this.zzalz.zzalo) {
                    zzgg.zza(this.zzalz, null);
                } else if (this == this.zzalz.zzalp) {
                    zzgg.zzb(this.zzalz, null);
                } else {
                    this.zzalz.zzge().zzim().log("Current scheduler thread is neither worker nor network");
                }
            }
        } catch (Throwable th6) {
            synchronized (this.zzalz.zzalu) {
                this.zzalz.zzalv.release();
                this.zzalz.zzalu.notifyAll();
                if (this == this.zzalz.zzalo) {
                    zzgg.zza(this.zzalz, null);
                } else if (this == this.zzalz.zzalp) {
                    zzgg.zzb(this.zzalz, null);
                } else {
                    this.zzalz.zzge().zzim().log("Current scheduler thread is neither worker nor network");
                }
                throw th6;
            }
        }
    }

    public final void zzjn() {
        synchronized (this.zzamc) {
            this.zzamc.notifyAll();
        }
    }
}
