package com.tencent.mm.console;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class t0 implements Runnable {
    public t0(u0 u0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Cursor cursorN8 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().n8(StateEvent.Name.MESSAGE, new String[]{"msgId", "msgSvrId", "lvbuffer"}, 3);
        int i16 = 0;
        long j16 = 0;
        while (cursorN8.moveToNext()) {
            i8 i8Var = new i8();
            i8Var.convertFrom(cursorN8);
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0());
            if (((t30.b) ((qr.s0) bv4.n0.c(qr.s0.class))).Ra(i8Var, e0VarN2.f66882g) || e0VarN2.f66896u == 1) {
                String strCa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.t.f378974a.d(e0VarN2.l()), e0VarN2.f66880e, "", "", true, false);
                String strCa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ca(i8Var, v55.w.f378984i, e0VarN2.f66882g, "", "", true, false);
                if (w6.k(strCa2) && (w6.k(strCa) || i8Var.C2())) {
                    com.tencent.mm.vfs.x1 x1VarN = w6.n(strCa2 + "hd");
                    if (x1VarN != null) {
                        boolean zB = x1VarN.b(true);
                        if (zB) {
                            vl1.x.f384279a.o(i8Var.getMsgId());
                            i16++;
                            j16 += x1VarN.f199920d;
                        }
                        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                        com.tencent.mm.modelimage.o0 o0VarYa = com.tencent.mm.modelimage.c2.ya();
                        o0VarYa.getClass();
                        boolean z16 = x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "clearUrlToFullPathMaps, stack:%s", new com.tencent.mm.sdk.platformtools.c4());
                        ((HashMap) o0VarYa.f67019n).clear();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "clean hd thumb, path = " + x1VarN.f199917a + ", deleteRet = " + zB, null);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "clean hd thumb, total count = " + i16 + ", diskSpace = " + j16, null);
    }
}
