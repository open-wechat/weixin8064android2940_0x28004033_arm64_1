package t74;

import b94.b1;
import b94.c1;
import b94.h3;
import b94.i3;
import bv4.n0;
import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingRedDotSyncEnable;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.k1;
import f74.k8;
import kotlin.Result;
import kotlin.ResultKt;
import pa0.z2;
import u01.w0;
import u01.x0;
import urgen.ur_0025.UR_B0D8;
import urgen.ur_0025.UR_E533;
import urgen.ur_C563.UR_379F;
import vj.i9;
import vj.q8;
import wq4.d54;

/* loaded from: classes9.dex */
public final class b extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f362036d;

    public b() {
        super(0);
        this.f362036d = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigTingRedDotSyncEnable()) == 1;
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        b1 b1Var;
        BypNotifyActionEvent event = (BypNotifyActionEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        k1 k1Var = event.f51366g;
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (k1Var.f213372a == 8) {
            boolean zCa = ((z2) ((q8) n0.c(q8.class))).Ca();
            if (zCa) {
                z84.c cVar = (z84.c) ((k8) ((i9) n0.c(i9.class))).f226803i.getValue();
                long j16 = k1Var.f213372a;
                byte[] bArr = k1Var.f213373b;
                if (!cVar.b()) {
                    m2.s("MicroMsg.TingSyncExtension", "handleNotifySync no need do sync", null);
                } else if (bArr == null) {
                    m2.s("MicroMsg.TingSyncExtension", "syncOnNotify data is null", null);
                } else {
                    m2.j("MicroMsg.TingSyncExtension", "handleNotifySync doSync", null);
                    w0 w0VarA = cVar.a();
                    if (w0VarA != null) {
                        UR_379F.UR_DE8E(((x0) w0VarA).getCppPointer(), j16, bArr);
                    }
                }
            }
            d54 d54Var = new d54();
            d54Var.parseFrom(k1Var.f213373b);
            m2.j("MicroMsg.BypListenRedDotNotifyEventListener", "notify from bypListen dataSize = " + k1Var.f213373b.length + ", notifyType = " + d54Var.f397135d, null);
            int i16 = d54Var.f397135d;
            a[] aVarArr = a.f362035d;
            if (i16 == 1) {
                if (!zCa) {
                    if (this.f362036d) {
                        com.tencent.mm.protobuf.g gVar = d54Var.f397136e;
                        byte[] bArrG = gVar != null ? gVar.g() : null;
                        if (bArrG != null) {
                            if (!(bArrG.length == 0)) {
                                ((k8) ((i9) n0.c(i9.class))).getClass();
                                int i17 = i3.f13466d;
                                h3 h3Var = (h3) UR_E533.UR_1332();
                                if (h3Var != null) {
                                    UR_E533.UR_D729(((i3) h3Var).getCppPointer(), bArrG, 3);
                                }
                            }
                        }
                        m2.j("MicroMsg.BypListenRedDotNotifyEventListener", "try requestSyncItem  syncBuffer is empty", null);
                    } else {
                        m2.j("MicroMsg.BypListenRedDotNotifyEventListener", "try requestSyncItem not enable fetch red dot", null);
                    }
                }
                return true;
            }
            if (i16 == 3 && (b1Var = (b1) ((oh5.n) ((k8) ((i9) n0.c(i9.class))).f226800f).getValue()) != null) {
                UR_B0D8.UR_2A8C(((c1) b1Var).getCppPointer(), true, null);
            }
        }
        objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.BypListenRedDotNotifyEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
        }
        return true;
    }
}
