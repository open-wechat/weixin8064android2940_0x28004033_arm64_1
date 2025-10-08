package com.tencent.mm.plugin.address.ui;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;

/* loaded from: classes10.dex */
public class r2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s2 f70248d;

    public r2(s2 s2Var) {
        this.f70248d = s2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        s2 s2Var = this.f70248d;
        if (s2Var.f70251d.f51863h.f213770a) {
            String str = (String) n8.b().q().l(46, null);
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            String str2 = (String) n8.b().q().l(72, null);
            String str3 = str2 != null ? str2 : "";
            int i16 = WalletSelectAddrUI.A;
            WalletSelectAddrUI walletSelectAddrUI = s2Var.f70252e;
            walletSelectAddrUI.f70126n.b(new o01.n(str, str3, walletSelectAddrUI.f70130r), true);
        }
    }
}
