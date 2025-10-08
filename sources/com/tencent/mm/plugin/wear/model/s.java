package com.tencent.mm.plugin.wear.model;

import com.tencent.mm.autogen.events.OpenChattingUIEvent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.uv6;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenChattingUIEvent f171416d;

    public s(WearLogic$3 wearLogic$3, OpenChattingUIEvent openChattingUIEvent) {
        this.f171416d = openChattingUIEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        uv6 uv6Var;
        b0 b0VarMa = g.ma();
        String str = this.f171416d.f51940g.f213685a;
        synchronized (b0VarMa) {
            m2.j("MicroMsg.Wear.WearNotificationMap", "reset notification talker=%s", str);
            z16 = false;
            if (b0VarMa.f171380a.containsKey(str)) {
                ((a0) b0VarMa.f171380a.get(str)).f171377e = z.INIT;
                ((a0) b0VarMa.f171380a.get(str)).f171376d = 0;
            }
        }
        a0 a0VarA = g.ma().a(this.f171416d.f51940g.f213685a);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(a0VarA.f171374b));
        g.ya().a(new gh4.i(arrayList));
        if (!this.f171416d.f51940g.f213685a.equals("gh_43f2581f6fd6") || (uv6Var = g.fa().f171413c.f229384a) == null) {
            return;
        }
        o oVarDa = g.da();
        if (oVarDa.f171407d && oVarDa.c(uv6Var.f412014d)) {
            z16 = true;
        }
        if (z16) {
            g.da().d(uv6Var);
        } else {
            g.da().a();
        }
    }
}
