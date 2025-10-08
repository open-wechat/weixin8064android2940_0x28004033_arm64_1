package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import wq4.aj1;

/* loaded from: classes3.dex */
public final class ne0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107553p;

    /* renamed from: q, reason: collision with root package name */
    public final String f107554q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.vd f107555r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107553p = statusMonitor;
        this.f107554q = "Finder.LiveVisitorExceptionPlugin";
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (i16 == 0) {
            ((zd2.v0) P0(zd2.v0.class)).E1 = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(String str) {
        if (this.f107555r == null) {
            this.f107555r = new com.tencent.mm.plugin.finder.live.widget.vd(this.f3734d, str, ((zd2.v0) S0().a(zd2.v0.class)).h4(), this);
        }
    }

    public final void t1(String anchorUserName, aj1 aj1Var, int i16) {
        kotlin.jvm.internal.o.g(anchorUserName, "anchorUserName");
        StringBuilder sb6 = new StringBuilder("showVisitorJoinForbidden anchorUserName:");
        sb6.append(anchorUserName);
        sb6.append(", errPage:");
        sb6.append(aj1Var != null ? ah0.b0.g(aj1Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f107554q, sb6.toString(), null);
        s1(anchorUserName);
        com.tencent.mm.plugin.finder.live.widget.vd vdVar = this.f107555r;
        if (vdVar != null) {
            vdVar.c(12, aj1Var, i16, new me0(this));
        }
    }
}
