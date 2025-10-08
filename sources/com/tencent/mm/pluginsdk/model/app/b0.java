package com.tencent.mm.pluginsdk.model.app;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import nt0.n8;

/* loaded from: classes7.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i8 f178613d;

    public b0(i8 i8Var) {
        this.f178613d = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i8 i8Var = this.f178613d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "autoDownloadFile2 %s %s", Long.valueOf(i8Var.P0()), Long.valueOf(i8Var.getMsgId()));
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU != null) {
            String str = t0.e(vj0.b.t(), qVarU.f347423f, qVarU.f347455n) + "_lan_tmp";
            if (x8.K0(str) || !w6.k(str)) {
                Object[] objArr = new Object[2];
                objArr[0] = str != null ? str : "";
                objArr[1] = Boolean.valueOf(w6.k(str));
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "startToDownloadFile tmpFile:%s, %s", objArr);
            } else {
                d dVarR0 = ((e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).R0(i8Var.getMsgId(), i8Var.V0());
                if (dVarR0 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "startToDownloadFile info is null", null);
                } else if (w6.l(str) == dVarR0.field_totalLen) {
                    boolean zM = oh3.l0.M(i8Var, str);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "startToDownloadFile use lan, status:%s", Long.valueOf(dVarR0.field_status));
                    if (zM) {
                        return;
                    }
                } else {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = str != null ? str : "";
                    objArr2[1] = Long.valueOf(w6.l(str));
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "startToDownloadFile tmpFile:%s, length:%s", objArr2);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "startToDownloadFile content is null", null);
        }
        Pair pairR = c0.r(i8Var, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "autoDownloadFile3 %s %s, tryInitAttach:%s meidaId:%s", Long.valueOf(i8Var.P0()), Long.valueOf(i8Var.getMsgId()), pairR.first, pairR.second);
        if (((Boolean) pairR.first).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "startToDownloadFile", null);
            n8.e().g(new oh3.l0(i8Var.getMsgId(), i8Var.V0(), (String) pairR.second, null));
            com.tencent.mm.modelsimple.h1.P(i8Var);
        }
        ep4.h.f223017a.c(i8Var);
    }
}
