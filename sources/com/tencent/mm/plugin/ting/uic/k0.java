package com.tencent.mm.plugin.ting.uic;

import android.content.Context;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import f74.v4;
import gf5.fz;
import gf5.kb0;
import gf5.za0;
import vj.o6;

/* loaded from: classes9.dex */
public final class k0 {
    public k0(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(k0 k0Var, MultiTaskInfo multiTaskInfo, Context context) {
        fz fzVar;
        k0Var.getClass();
        try {
            za0 from = new za0().parseFrom(multiTaskInfo.field_data);
            fzVar = from.f246617e[1] ? from.f246616d : new fz();
        } catch (Exception e16) {
            v4.f("TingMultiTaskRegisterUIC listenItem parseError " + e16.getStackTrace() + ", " + e16.getMessage(), null);
            fzVar = null;
        }
        if (fzVar != null) {
            kb0 kb0Var = new kb0();
            kb0Var.j(fzVar);
            kb0Var.g(String.valueOf(System.currentTimeMillis()));
            bv4.m mVarC = bv4.n0.c(o6.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            o6 o6Var = (o6) mVarC;
            Context context2 = context == null ? a3.f181960a : context;
            kotlin.jvm.internal.o.d(context2);
            o6.y7(o6Var, context2, true, kb0Var, new x74.e(null, 0, 0, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388599, null), null, null, null, null, null, null, null, 2032, null);
        }
    }
}
