package com.tencent.mm.plugin.appbrand.media.record;

import android.os.Looper;
import com.tencent.mm.autogen.events.OperateRecordEvent;
import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.platformtools.m2;
import dl.wn;

/* loaded from: classes15.dex */
public class p implements k {

    /* renamed from: a */
    public final /* synthetic */ a0 f80889a;

    public p(a0 a0Var) {
        this.f80889a = a0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.media.record.k
    public void a() {
        a0 a0Var = this.f80889a;
        if (a0Var.f80859q) {
            m2.j("MicroMsg.Record.AudioRecordMgr", "is interrupting", null);
        } else {
            a0Var.i();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.media.record.k
    public void b() {
        a0 a0Var = this.f80889a;
        if (!a0Var.f80859q) {
            m2.j("MicroMsg.Record.AudioRecordMgr", "not call onInterruptionEnd", null);
            return;
        }
        a0Var.f80859q = false;
        m2.j("MicroMsg.Record.AudioRecordMgr", "onInterruptionEnd", null);
        OperateRecordEvent operateRecordEvent = new OperateRecordEvent();
        wn wnVar = operateRecordEvent.f51949g;
        wnVar.f214476a = 7;
        wnVar.f214478c = "interruptionEnd";
        RecordParam recordParam = a0Var.f80846d;
        if (recordParam != null) {
            wnVar.f214485j = recordParam.f80900p;
        }
        operateRecordEvent.b(Looper.getMainLooper());
    }
}
