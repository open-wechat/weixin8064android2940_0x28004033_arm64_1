package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.th1;

/* loaded from: classes3.dex */
public final class nm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zm f112619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm(zm zmVar) {
        super(0);
        this.f112619d = zmVar;
    }

    @Override // di5.a
    public Object invoke() {
        String username;
        aj0.c cVar;
        FinderContact finderContact;
        FinderContact finderContact2;
        String nickname;
        FinderContact finderContact3;
        Bundle bundle = new Bundle();
        zm zmVar = this.f112619d;
        th1 th1Var = zmVar.P;
        String str = "";
        if (th1Var == null || (finderContact3 = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact3.getUsername()) == null) {
            username = "";
        }
        bundle.putString("PARAM_FINDER_LIVE_LINK_USERNAME", username);
        th1 th1Var2 = zmVar.P;
        if (th1Var2 != null && (finderContact2 = (FinderContact) th1Var2.getCustom(0)) != null && (nickname = finderContact2.getNickname()) != null) {
            str = nickname;
        }
        bundle.putString("PARAM_FINDER_LIVE_LINK_NICKNAME", str);
        th1 th1Var3 = zmVar.P;
        bundle.putString("PARAM_FINDER_LIVE_LINK_AVATAR", (th1Var3 == null || (finderContact = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact.getHeadUrl());
        com.tencent.mm.plugin.finder.live.plugin.i iVar = zmVar.H;
        if (iVar != null && (cVar = iVar.f106920g) != null) {
            cVar.statusChange(aj0.b.M1, bundle);
        }
        return bundle;
    }
}
