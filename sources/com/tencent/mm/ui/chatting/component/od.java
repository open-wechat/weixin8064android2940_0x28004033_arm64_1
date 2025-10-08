package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class od implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f187897d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f187898e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sd f187899f;

    public od(sd sdVar, boolean z16, boolean z17) {
        this.f187899f = sdVar;
        this.f187897d = z16;
        this.f187898e = z17;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        boolean z16 = this.f187897d;
        sd sdVar = this.f187899f;
        if (z16) {
            g4Var.f(1, sdVar.f186947d.q().getString(R.string.ggx));
            g4Var.f(2, sdVar.f186947d.q().getString(R.string.ggy));
            return;
        }
        if (!((sdVar.f186947d.s().o2() || com.tencent.mm.storage.d3.p4(sdVar.f186947d.v()) || com.tencent.mm.storage.d3.w4(sdVar.f186947d.v()) || com.tencent.mm.storage.d3.j4(sdVar.f186947d.v()) || com.tencent.mm.storage.d3.E3(sdVar.f186947d.v()) || sdVar.f186947d.v().equals(nt0.w1.s())) ? false : true) || this.f187898e) {
            g4Var.f(1, sdVar.f186947d.q().getString(R.string.ggx));
        } else {
            g4Var.f(1, sdVar.f186947d.q().getString(R.string.ggx));
            g4Var.f(2, sdVar.f186947d.q().getString(R.string.ggy));
        }
    }
}
