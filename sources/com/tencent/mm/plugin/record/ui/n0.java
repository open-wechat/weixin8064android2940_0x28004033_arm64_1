package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.g9;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public class n0 implements com.tencent.mm.modelbase.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgDetailUI f146231d;

    public n0(RecordMsgDetailUI recordMsgDetailUI) {
        this.f146231d = recordMsgDetailUI;
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, com.tencent.mm.modelbase.n1 n1Var) {
        if (j16 == j17) {
            r3 r3Var = this.f146231d.G;
            if (r3Var != null) {
                r3Var.dismiss();
                this.f146231d.G = null;
            }
            RecordMsgDetailUI recordMsgDetailUI = this.f146231d;
            i8 i8VarCh = sn0.g0.ch(recordMsgDetailUI.f146061z, recordMsgDetailUI.f146060y);
            String strJ = i8VarCh.j();
            if (d3.E4(i8VarCh.V0())) {
                strJ = g9.u(i8VarCh.j());
            }
            rn0.q qVarU = rn0.q.u(strJ);
            if (qVarU != null) {
                RecordMsgDetailUI recordMsgDetailUI2 = this.f146231d;
                String str = qVarU.f347428g0;
                recordMsgDetailUI2.A = str;
                recordMsgDetailUI2.f146058w = oh3.g2.A(str);
                s95 s95Var = this.f146231d.f146058w;
                if (s95Var != null && !s95Var.f409735f.isEmpty()) {
                    RecordMsgDetailUI recordMsgDetailUI3 = this.f146231d;
                    if (recordMsgDetailUI3.Y6(recordMsgDetailUI3.f146058w) != null) {
                        RecordMsgDetailUI recordMsgDetailUI4 = this.f146231d;
                        recordMsgDetailUI4.D = recordMsgDetailUI4.Y6(recordMsgDetailUI4.f146058w);
                    } else {
                        RecordMsgDetailUI recordMsgDetailUI5 = this.f146231d;
                        recordMsgDetailUI5.D = recordMsgDetailUI5.f146058w.f409733d;
                    }
                    RecordMsgDetailUI recordMsgDetailUI6 = this.f146231d;
                    recordMsgDetailUI6.E = ((zk0) recordMsgDetailUI6.f146058w.f409735f.getFirst()).D1;
                    RecordMsgDetailUI recordMsgDetailUI7 = this.f146231d;
                    recordMsgDetailUI7.F = ((zk0) recordMsgDetailUI7.f146058w.f409735f.getLast()).D1;
                }
                RecordMsgDetailUI recordMsgDetailUI8 = this.f146231d;
                v vVar = recordMsgDetailUI8.f146057J;
                s95 s95Var2 = recordMsgDetailUI8.f146058w;
                vVar.getClass();
                new u(s95Var2, false, vVar).invoke();
                if (this.f146231d.isFinishing() || this.f146231d.isDestroyed()) {
                    return;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.record.ui.n0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f146232d.f146231d.Z6();
                    }
                });
            }
        }
    }
}
