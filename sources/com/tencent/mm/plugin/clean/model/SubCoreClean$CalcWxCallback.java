package com.tencent.mm.plugin.clean.model;

import android.os.Process;
import c70.a;
import c70.d;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$SchedulePolicy$Idle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import jo1.u;
import rd5.t0;
import vl1.e;
import vl1.x;

@AdpfAnno$SchedulePolicy$Idle
@AdpfAnno$Callbacks$OnLowEnergy
/* loaded from: classes10.dex */
public class SubCoreClean$CalcWxCallback extends d implements a {
    private static final String SERIAL_LIFECYCLE = "MicroMsg.SubCoreClean.CalcWxCallback";
    private static final String SERIAL_SERVICE_TASK = "MicroMsg.SubCoreClean.CalcWxCallback.Task";
    private volatile boolean mIsCanceled;
    private volatile int mWorkerTid;

    public SubCoreClean$CalcWxCallback() {
        super("CalcWx");
        this.mIsCanceled = false;
        this.mWorkerTid = 0;
    }

    public void lambda$onLowEnergy$3() {
        synchronized (this) {
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 3-1 onLowEnergy", null);
            if (this.mWorkerTid > 0) {
                tryRunWithLowEnergyMode(this.mWorkerTid);
            }
        }
    }

    public void lambda$onResume$0() {
        m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 2-3 prepare", null);
        u.aa().requireAccountInitialized();
        x xVar = x.f384279a;
        e eVar = x.f384283e;
        if (eVar != null) {
            eVar.a();
        }
        synchronized (this) {
            if (this.mIsCanceled) {
                m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 2-4 skip: canceled", null);
                return;
            }
            this.mWorkerTid = Process.myTid();
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 2-5 triggerCalc on worker thread: " + this.mWorkerTid, null);
            tryRunWithLowEnergyMode(this.mWorkerTid);
            xVar.v();
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 2-* done", null);
            this.mWorkerTid = 0;
        }
    }

    public void lambda$onResume$1() {
        synchronized (this) {
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 2-1 couldResume", null);
            this.mIsCanceled = false;
            if (this.mWorkerTid > 0) {
                m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 2-2 skip: running, tid=" + this.mWorkerTid, null);
            } else {
                ((t0) t0.f344539d).A(SERIAL_SERVICE_TASK);
                ((t0) t0.f344539d).h(new Runnable() { // from class: jo1.t$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f281602d.lambda$onResume$0();
                    }
                }, SERIAL_SERVICE_TASK);
            }
        }
    }

    public void lambda$onSuspend$2() {
        synchronized (this) {
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 1-1 shouldPause", null);
            this.mIsCanceled = true;
            this.mWorkerTid = 0;
            ((t0) t0.f344539d).A(SERIAL_SERVICE_TASK);
            x xVar = x.f384279a;
            e eVar = x.f384283e;
            if (eVar != null) {
                eVar.a();
            }
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 1-* cancelCalc", null);
        }
    }

    private void tryRunWithLowEnergyMode(int i16) {
        boolean z16;
        c70.e continuation = getContinuation();
        synchronized (continuation.f19834a) {
            z16 = continuation.a() == 3;
        }
        if (z16) {
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 3-2 onLowEnergy: tid=" + i16, null);
            m2.j("MicroMsg.SubCoreClean", "CalcWxCallback 3-* onLowEnergy: result=" + getContinuation().b(Collections.singletonList(Integer.valueOf(i16))), null);
        }
    }

    @Override // c70.a
    public void onLowEnergy() {
        ((t0) t0.f344539d).h(new Runnable() { // from class: jo1.t$$c
            @Override // java.lang.Runnable
            public final void run() {
                this.f281603d.lambda$onLowEnergy$3();
            }
        }, SERIAL_LIFECYCLE);
    }

    @Override // c70.d
    public void onResume() {
        ((t0) t0.f344539d).h(new Runnable() { // from class: jo1.t$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f281601d.lambda$onResume$1();
            }
        }, SERIAL_LIFECYCLE);
    }

    @Override // c70.d
    public void onSuspend() {
        ((t0) t0.f344539d).h(new Runnable() { // from class: jo1.t$$d
            @Override // java.lang.Runnable
            public final void run() {
                this.f281604d.lambda$onSuspend$2();
            }
        }, SERIAL_LIFECYCLE);
    }
}
