package com.tencent.mm.plugin.product.ui;

import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.np;
import wq4.u4;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RcptRecentAddrEvent f144552d;

    /* renamed from: e */
    public final /* synthetic */ w f144553e;

    public u(w wVar, RcptRecentAddrEvent rcptRecentAddrEvent) {
        this.f144553e = wVar;
        this.f144552d = rcptRecentAddrEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        RcptRecentAddrEvent rcptRecentAddrEvent = this.f144552d;
        int i16 = rcptRecentAddrEvent.f51992h.f213687a;
        boolean z16 = rcptRecentAddrEvent.f51992h.f213688b;
        int i17 = rcptRecentAddrEvent.f51992h.f213687a;
        w wVar = this.f144553e;
        if (i17 == 0) {
            nf3.j jVar = wVar.f144563g;
            jVar.getClass();
            u4 u4Var = new u4();
            np npVar = rcptRecentAddrEvent.f51992h;
            String str = npVar.f213691e;
            u4Var.f411295h = str;
            u4Var.f411296i = npVar.f213690d;
            u4Var.f411297m = npVar.f213692f;
            u4Var.f411292e = npVar.f213693g;
            u4Var.f411293f = npVar.f213694h;
            u4Var.f411291d = npVar.f213695i;
            u4Var.f411294g = npVar.f213697k;
            if (!x8.K0(str) && !x8.K0(u4Var.f411296i)) {
                jVar.f310906i = u4Var;
            }
        }
        wVar.f144561e = false;
    }
}
