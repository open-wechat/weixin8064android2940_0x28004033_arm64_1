package com.tencent.mm.plugin.account.ui;

import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public class dg extends rw4.k {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69487b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69488c;

    public dg(RegSetInfoUI regSetInfoUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f69488c = regSetInfoUI;
        this.f69487b = n1Var;
    }

    @Override // rw4.k
    public void a() {
        RegSetInfoUI regSetInfoUI = this.f69488c;
        regSetInfoUI.hideVKB();
        int i16 = RegSetInfoUI.W;
        int iM6 = regSetInfoUI.M6();
        String strL6 = regSetInfoUI.L6();
        rg0.j1.d().a(v2helper.EMethodSetIosMicAbCheckOff, regSetInfoUI);
        rg0.j1.d().g(new rz0.l1(strL6, regSetInfoUI.f69329p, iM6, "", "", ((rz0.k1) ((rz0.l1) this.f69487b).f350958d).f350950b.f351055a.f395525f, ""));
    }

    @Override // rw4.k
    public void b() {
    }
}
