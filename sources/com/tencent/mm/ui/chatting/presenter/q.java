package com.tencent.mm.ui.chatting.presenter;

import android.os.Bundle;

/* loaded from: classes7.dex */
public class q implements rn0.i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f189974d;

    public q(r rVar) {
        this.f189974d = rVar;
    }

    @Override // rn0.i1
    public boolean C3() {
        return false;
    }

    @Override // rn0.i1
    public void d2(rn0.h1 h1Var) {
        if (h1Var == rn0.h1.del) {
            p pVar = new p(this);
            r rVar = this.f189974d;
            pVar.f186767d = rVar.f189985f.getMsgId();
            rVar.f189986g.f190000i.remove(pVar);
            rVar.f189986g.f190001m.remove(pVar);
        }
    }

    @Override // rn0.i1
    public void o6(rn0.h1 h1Var) {
    }

    @Override // rn0.i1
    public boolean w1() {
        return false;
    }

    @Override // rn0.i1
    public boolean x6() {
        return true;
    }

    @Override // rn0.i1
    public void z1(Bundle bundle) {
    }

    @Override // rn0.i1
    public void z6(rn0.h1 h1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseHistoryListPresenter", "[requestExitSelectedMode] %s del ", Thread.currentThread(), h1Var);
        if (h1Var == rn0.h1.del) {
            this.f189974d.f189986g.f189998g.notifyDataSetChanged();
        }
    }
}
