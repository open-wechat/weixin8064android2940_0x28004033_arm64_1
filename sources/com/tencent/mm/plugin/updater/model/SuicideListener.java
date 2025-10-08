package com.tencent.mm.plugin.updater.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nb;
import qp4.o;
import qp4.p;
import ur.b1;

/* loaded from: classes9.dex */
public class SuicideListener extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m2.j("Tinker.TinkerResponseProcessor", "do suicide", null);
        o oVar = p.f338844a;
        Context context2 = a3.f181960a;
        ((b1) oVar).getClass();
        nb.c(context2);
    }
}
