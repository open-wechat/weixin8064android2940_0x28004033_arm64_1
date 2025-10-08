package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.View;

/* loaded from: classes7.dex */
public class q2 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Intent f195115d;

    /* renamed from: e */
    public final /* synthetic */ View f195116e;

    /* renamed from: f */
    public final /* synthetic */ int f195117f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.storage.p3 f195118g;

    /* renamed from: h */
    public final /* synthetic */ t2 f195119h;

    public q2(t2 t2Var, Intent intent, View view, int i16, com.tencent.mm.storage.p3 p3Var) {
        this.f195119h = t2Var;
        this.f195115d = intent;
        this.f195116e = view;
        this.f195117f = i16;
        this.f195118g = p3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        t2 t2Var = this.f195119h;
        t2Var.getClass();
        ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).ma(t2Var.f195220f, this.f195115d);
        String strL1 = this.f195118g.l1();
        t2Var.f195218d.P(this.f195116e, this.f195117f, strL1);
        return null;
    }
}
