package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderPopupBubbleView;
import wq4.eh2;
import wq4.u04;

/* loaded from: classes2.dex */
public final class ef implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f97698d;

    /* renamed from: e */
    public final /* synthetic */ FinderPopupBubbleView f97699e;

    /* renamed from: f */
    public final /* synthetic */ pf f97700f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f97701g;

    public ef(boolean z16, FinderPopupBubbleView finderPopupBubbleView, pf pfVar, c75.s0 s0Var) {
        this.f97698d = z16;
        this.f97699e = finderPopupBubbleView;
        this.f97700f = pfVar;
        this.f97701g = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16;
        boolean z17;
        boolean z18 = this.f97698d;
        c75.s0 s0Var = this.f97701g;
        pf pfVar = this.f97700f;
        if (!z18) {
            pfVar.r(s0Var, true, true);
            return;
        }
        Context context = this.f97699e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.viewmodel.component.kv kvVar = (com.tencent.mm.plugin.finder.viewmodel.component.kv) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.kv.class);
        kvVar.F3("popup_show", pfVar.f98556e.f105321p, false);
        sf2.n4 n4Var = sf2.n4.f355482a;
        eh2 eh2Var = (eh2) ((oh5.n) kvVar.f126939m).getValue();
        kotlin.jvm.internal.o.g(eh2Var, "<this>");
        if (eh2Var.getInteger(0) > 0 || eh2Var.getInteger(1) > 0) {
            oh5.g gVar = kvVar.f126940n;
            u04 u04Var = (u04) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.g(u04Var, "<this>");
            boolean zA = n4Var.a(u04Var);
            long jC = nt0.kc.c();
            if (u04Var.getInteger(1) <= 0) {
                u04Var.set(1, 1);
                u04Var.set(0, Long.valueOf(jC));
            } else {
                u04Var.set(1, Integer.valueOf(u04Var.getInteger(1) + 1));
            }
            u04Var.set(2, Long.valueOf(nt0.kc.c()));
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupLogic", "finderPopupExpose overDay=" + zA + ",expose_cnt=" + u04Var.getInteger(1) + ",first_expose_time=" + u04Var.getLong(0) + ",last_expose_time=" + u04Var.getLong(2), null);
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_POPUP_EXPOSE_INFO_STRING, com.tencent.mm.sdk.platformtools.x8.l(((u04) ((oh5.n) gVar).getValue()).toByteArray()));
        }
        pfVar.r(s0Var, false, true);
    }
}
