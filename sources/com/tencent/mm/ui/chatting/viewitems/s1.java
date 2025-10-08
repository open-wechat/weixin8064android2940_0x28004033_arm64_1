package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f192359d;

    public s1(u1 u1Var) {
        this.f192359d = u1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageUtil", "appmsg is expired or clean!!!", null);
        u1 u1Var = this.f192359d;
        tw4.e1.s(u1Var.f192763d.g(), u1Var.f192763d.g().getString(R.string.cex), u1Var.f192763d.g().getString(R.string.f46545yv), new r1(this));
    }
}
