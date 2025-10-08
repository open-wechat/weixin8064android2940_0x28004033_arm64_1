package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.plugin.mmsight.ui.a2;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f140256d;

    public n(o oVar) {
        this.f140256d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSightEditUI mMSightEditUI = this.f140256d.f140259d;
        int i16 = MMSightEditUI.f140054u;
        mMSightEditUI.getClass();
        a2 a2Var = new a2();
        mMSightEditUI.f140059i = a2Var;
        a2Var.f140487t = true;
        a2Var.f140491x = 2;
        a2Var.C = mMSightEditUI.f140065r;
        a2Var.f140483p = new m(mMSightEditUI);
        a2Var.f140490w = mMSightEditUI.f140062o;
        a2Var.B = true;
        a2Var.d(mMSightEditUI, 512, mMSightEditUI.f140058h, mMSightEditUI.f140057g, mMSightEditUI.f140056f, mMSightEditUI.f140055e, mMSightEditUI.f140060m, mMSightEditUI.f140064q);
    }
}
