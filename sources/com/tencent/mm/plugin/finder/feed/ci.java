package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import wq4.th1;

/* loaded from: classes3.dex */
public final class ci extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f100610d;

    /* renamed from: e */
    public final /* synthetic */ ei f100611e;

    /* renamed from: f */
    public final /* synthetic */ String f100612f;

    /* renamed from: g */
    public final /* synthetic */ String f100613g;

    /* renamed from: h */
    public final /* synthetic */ String f100614h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.h0 f100615i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci(boolean z16, ei eiVar, String str, String str2, String str3, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f100610d = z16;
        this.f100611e = eiVar;
        this.f100612f = str;
        this.f100613g = str2;
        this.f100614h = str3;
        this.f100615i = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String username;
        md2.n4 n4Var = !this.f100610d ? md2.n4.f304136f : md2.n4.f304134d;
        ei eiVar = this.f100611e;
        Activity context = eiVar.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = new com.tencent.mm.plugin.finder.live.widget.zm((AppCompatActivity) context, null, n4Var, 2, null);
        eiVar.f100800d = zmVar;
        zmVar.L = new yh(eiVar);
        zmVar.N = new zh(eiVar);
        zmVar.K = new ai(eiVar);
        String str = this.f100612f;
        if (!(str == null || str.length() == 0)) {
            zmVar.Q1 = str;
        }
        com.tencent.mm.plugin.finder.live.widget.zm zmVar2 = eiVar.f100800d;
        if (zmVar2 != null) {
            zmVar2.R();
        }
        long jY = ah0.v.Y(this.f100613g);
        String str2 = this.f100614h;
        long jY2 = ah0.v.Y(str2);
        th1 th1Var = (th1) this.f100615i.f292782d;
        bi biVar = new bi(eiVar, str2);
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        i62.q qVar = new i62.q(jY, jY2, username, 3, th1Var.getByteString(9), null, null);
        qp2.j.r(qVar, eiVar.getActivity(), null, 1000L, 2, null);
        ma5.g gVarJ = qVar.j();
        AppCompatActivity activity = eiVar.getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            gVarJ.m(mMActivity);
        }
        gVarJ.K(new di(username, th1Var, biVar));
        return oh5.f0.f319900a;
    }
}
