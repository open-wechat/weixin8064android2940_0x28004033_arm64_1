package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class p implements DialogInterface.OnClickListener {
    public p(BakOperatingUI bakOperatingUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ng1.u uVarK = ng1.a.h().k();
        int i17 = uVarK.f311125n;
        if (i17 == 1) {
            ng1.j jVar = uVarK.f311122h;
            jVar.getClass();
            m2.j("MicroMsg.BakPCServer", "resume", null);
            jVar.f311102f = false;
            synchronized (jVar.f311100d) {
                jVar.f311100d.notifyAll();
            }
            return;
        }
        if (i17 != 6) {
            m2.e("MicroMsg.BakPcProcessMgr", "cancel in error state, %d", Integer.valueOf(i17));
            return;
        }
        ng1.d0 d0Var = uVarK.f311123i;
        d0Var.getClass();
        m2.j("MicroMsg.RecoverPCServer", "resume", null);
        d0Var.f311065g = false;
        synchronized (d0Var.f311064f) {
            d0Var.f311064f.notifyAll();
        }
    }
}
