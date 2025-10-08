package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class lp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tp f101449d;

    public lp(tp tpVar) {
        this.f101449d = tpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tp tpVar = this.f101449d;
        if (tpVar.f103244f.n().getLastBuffer() != null) {
            tpVar.f103244f.n().slideUpPullTop();
            return;
        }
        gp gpVar = tpVar.f103244f;
        gpVar.getClass();
        ep epVar = new ep(gpVar);
        long j16 = gpVar.f100968i;
        String str = gpVar.f100969m;
        MMActivity activity = gpVar.f100963d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        int integer = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3().getInteger(5);
        int i16 = gpVar.f100982z;
        String str2 = gpVar.f100973q;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        ma5.g gVarJ = new g32.w3(j16, str, integer, i16, "", true, null, null, 0L, null, false, false, str2, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, gpVar.f100972p, null, 0, 0, gpVar.f100971o, null, 49270720, null).j();
        gVarJ.m(activity);
        gVarJ.s(new pn(gpVar, epVar));
    }
}
