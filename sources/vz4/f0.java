package vz4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import nt0.kc;
import nt0.n8;

/* loaded from: classes7.dex */
public abstract class f0 {
    public static final void a(i8 i8Var, String str) {
        com.tencent.mm.pluginsdk.model.app.d dVarR0;
        if (dy4.a.f217019b) {
            e00.i iVar = (e00.i) bv4.n0.c(e00.i.class);
            long jP0 = i8Var.P0();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.d(strV0);
            h00.f fVar = new h00.f(strV0, jP0);
            fVar.f257214f = h00.b.f257193i;
            ((d00.e) iVar).Fa(fVar);
        } else {
            com.tencent.mm.pluginsdk.model.app.e eVarAa = l5.aa();
            if (eVarAa != null && (dVarR0 = eVarAa.R0(i8Var.getMsgId(), i8Var.V0())) != null) {
                StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = false, stack = ");
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
                dVarR0.field_status = 101;
                dVarR0.field_lastModifyTime = kc.e();
                com.tencent.mm.pluginsdk.model.app.e eVarAa2 = l5.aa();
                if (eVarAa2 != null) {
                    eVarAa2.update(dVarR0, new String[0]);
                }
                n8.e().g(new oh3.l0(i8Var.getMsgId(), i8Var.V0(), str, null));
                ep4.h.f223017a.c(i8Var);
            }
        }
        com.tencent.mm.ui.report.a.f196447a.b(i8Var, true);
    }

    public static final void b(i8 i8Var, rn0.q qVar) {
        LifecycleScope lifecycleScope;
        if (dy4.a.f217019b) {
            e00.i iVar = (e00.i) bv4.n0.c(e00.i.class);
            long jP0 = i8Var.P0();
            String strV0 = i8Var.V0();
            kotlin.jvm.internal.o.d(strV0);
            ((d00.e) iVar).Ca(new h00.f(strV0, jP0));
        } else {
            long msgId = i8Var.getMsgId();
            String strV02 = i8Var.V0();
            String str = qVar.f347423f;
            com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(msgId, strV02);
            if (dVarR0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
            } else {
                long j16 = dVarR0.field_status;
                com.tencent.mm.pluginsdk.model.app.t0.m(false);
                if (j16 != 101) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + dVarR0.field_status, null);
                } else {
                    dVarR0.field_status = 102L;
                    dVarR0.field_lastModifyTime = kc.e();
                    l5.aa().update(dVarR0, new String[0]);
                    String mediaId = oh3.l0.N(dVarR0.field_createTime, strV02, msgId);
                    WeakReference weakReference = new WeakReference(null);
                    kotlin.jvm.internal.o.g(mediaId, "mediaId");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSCJavaHelper", "cancelDownloadTask taskInfo field_mediaId:".concat(mediaId), null);
                    hu0.v vVarCa = hu0.c3.Ca();
                    kotlinx.coroutines.flow.m2 m2VarJ3 = vVarCa != null ? vVarCa.J3(mediaId) : null;
                    if (m2VarJ3 != null && (lifecycleScope = rg0.j1.b().f345549g.f345451e) != null) {
                        us4.i.d(lifecycleScope, null, new hu0.x(m2VarJ3, weakReference, null), 1, null);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "pauseDownloadAttach %s %s %s %s", Long.valueOf(msgId), strV02, str, mediaId);
                }
            }
            ep4.h.f223017a.a(i8Var);
        }
        com.tencent.mm.ui.report.a.f196447a.b(i8Var, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:309:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final ju0.h c(com.tencent.mm.storage.i8 r23, nx4.c r24) {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.f0.c(com.tencent.mm.storage.i8, nx4.c):ju0.h");
    }
}
