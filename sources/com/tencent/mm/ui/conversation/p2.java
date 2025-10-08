package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.View;

/* loaded from: classes7.dex */
public class p2 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Intent f195073d;

    /* renamed from: e */
    public final /* synthetic */ View f195074e;

    /* renamed from: f */
    public final /* synthetic */ int f195075f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.storage.p3 f195076g;

    /* renamed from: h */
    public final /* synthetic */ t2 f195077h;

    public p2(t2 t2Var, Intent intent, View view, int i16, com.tencent.mm.storage.p3 p3Var) {
        this.f195077h = t2Var;
        this.f195073d = intent;
        this.f195074e = view;
        this.f195075f = i16;
        this.f195076g = p3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            t2 t2Var = this.f195077h;
            t2Var.a(this.f195073d);
            qo4.o.f338546a.b().clear();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "do clearQueue", null);
            String strL1 = this.f195076g.l1();
            t2Var.f195218d.P(this.f195074e, this.f195075f, strL1);
        }
        return null;
    }
}
