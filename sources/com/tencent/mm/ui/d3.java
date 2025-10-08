package com.tencent.mm.ui;

/* loaded from: classes10.dex */
public class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g3 f195384d;

    /* renamed from: e */
    public final /* synthetic */ l3 f195385e;

    public d3(l3 l3Var, g3 g3Var) {
        this.f195385e = l3Var;
        this.f195384d = g3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f195385e.f195893d, "select db count: %d", Integer.valueOf(this.f195384d.a()));
        com.tencent.mm.sdk.platformtools.x3.h(new c3(this));
    }
}
