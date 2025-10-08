package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes3.dex */
public final class h2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EasySimpleLivingCardView f111948d;

    /* renamed from: e */
    public final /* synthetic */ FinderObject f111949e;

    /* renamed from: f */
    public final /* synthetic */ z2 f111950f;

    public h2(EasySimpleLivingCardView easySimpleLivingCardView, FinderObject finderObject, z2 z2Var) {
        this.f111948d = easySimpleLivingCardView;
        this.f111949e = finderObject;
        this.f111950f = z2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EasySimpleLivingCardView.e(this.f111948d, this.f111949e, 0, 1.0f, 0, 8, null);
        z2 z2Var = this.f111950f;
        z2Var.getClass();
        FinderObject finderObject = this.f111949e;
        EasySimpleLivingCardView easySimpleLivingCardView = this.f111948d;
        easySimpleLivingCardView.post(new o2(finderObject, easySimpleLivingCardView, z2Var));
    }
}
