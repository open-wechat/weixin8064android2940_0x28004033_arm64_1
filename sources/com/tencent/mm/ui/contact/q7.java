package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.OpenIMAddressUI;

/* loaded from: classes7.dex */
public class q7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ OpenIMAddressUI.OpenIMAddressUIFragment f194193d;

    public q7(OpenIMAddressUI.OpenIMAddressUIFragment openIMAddressUIFragment) {
        this.f194193d = openIMAddressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        a8 a8Var = this.f194193d.f193595f;
        com.tencent.mm.sdk.platformtools.m2.j(a8Var.f195893d, "newcursor resume ", null);
        a8Var.f195894e = true;
        a8Var.a("resume", true);
    }
}
