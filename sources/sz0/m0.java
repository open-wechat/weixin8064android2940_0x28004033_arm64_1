package sz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.friend.ui.RecommendFriendUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.x8;
import r53.i3;
import wq4.jq3;

/* loaded from: classes8.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o0 f359751d;

    public m0(o0 o0Var) {
        this.f359751d = o0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RecommendFriendUI recommendFriendUI = this.f359751d.f359763d;
        for (int i17 = 0; i17 < recommendFriendUI.f68931f.a().length; i17++) {
            jq3 jq3Var = new jq3();
            String str = recommendFriendUI.f68931f.a()[i17];
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            jq3Var.f402627h = str;
            jq3Var.f402628i = recommendFriendUI.f68936n;
            ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(22, jq3Var));
            rz0.u0 u0Var = new rz0.u0();
            u0Var.f351020a = recommendFriendUI.f68931f.a()[i17];
            u0Var.f351021b = recommendFriendUI.f68936n;
            u0Var.f351022c = (int) x8.i1();
            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
            nz0.k.ma().q0(u0Var);
        }
        tw4.e1.m(recommendFriendUI.getContext(), R.string.g28, R.string.yv, new s0(recommendFriendUI));
    }
}
