package com.tencent.mm.plugin.address.ui;

import android.content.DialogInterface;
import android.os.Looper;
import com.tencent.mm.autogen.events.NeedVerifyQQEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.nk;
import nt0.n8;

/* loaded from: classes10.dex */
public class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f70158d;

    public c3(d3 d3Var) {
        this.f70158d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        WalletSelectAddrUI walletSelectAddrUI = this.f70158d.f70163d;
        int i17 = WalletSelectAddrUI.A;
        walletSelectAddrUI.getClass();
        String str = (String) n8.b().q().l(46, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) n8.b().q().l(72, null);
        String str3 = str2 != null ? str2 : "";
        if (!x8.K0(str) || !x8.K0(str3)) {
            walletSelectAddrUI.f70126n.b(new o01.n(str, str3, walletSelectAddrUI.f70130r), true);
            return;
        }
        NeedVerifyQQEvent needVerifyQQEvent = new NeedVerifyQQEvent();
        nk nkVar = needVerifyQQEvent.f51862g;
        nkVar.f213674a = walletSelectAddrUI;
        nkVar.f213675b = new s2(walletSelectAddrUI, needVerifyQQEvent);
        needVerifyQQEvent.b(Looper.myLooper());
    }
}
