package com.tencent.mm.plugin.fts.ui.widget;

import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts2.f f129950e;

    public k(n nVar, ts2.f fVar) {
        this.f129949d = nVar;
        this.f129950e = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        n nVar = this.f129949d;
        s sVar = nVar.f129962y;
        ts2.f inputActionConfig = this.f129950e;
        kotlin.jvm.internal.o.f(inputActionConfig, "$inputActionConfig");
        sVar.getClass();
        long j16 = inputActionConfig.f366803d * 1000;
        if (((ArrayList) inputActionConfig.f366805f).size() > 1) {
            i1 i1Var = new i1(sVar.f129977a, false, 1);
            i1Var.f198461i = new p(inputActionConfig);
            i1Var.f198469q = new q(inputActionConfig, sVar, j16);
            i1Var.A = new r(inputActionConfig, sVar);
            i1Var.u();
        } else {
            ts2.i iVar = inputActionConfig.f366804e;
            if (iVar != null) {
                sVar.b(iVar, j16);
            }
        }
        String str = inputActionConfig.f366801b;
        if (kotlin.jvm.internal.o.b(str, "add")) {
            nVar.f129962y.f129978b.W3(ph4.a.f327347q, ph4.b.f327364p);
        } else if (kotlin.jvm.internal.o.b(str, "photo")) {
            nVar.f129962y.f129978b.W3(ph4.a.f327347q, ph4.b.f327360i);
        }
    }
}
