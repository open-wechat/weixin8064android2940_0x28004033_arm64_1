package de2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.ps1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f210505d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(k4 k4Var) {
        super(1);
        this.f210505d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        FinderContact finderContact4;
        FinderContact finderContact5;
        ps1 micPkInfo = (ps1) obj;
        kotlin.jvm.internal.o.g(micPkInfo, "micPkInfo");
        k4 k4Var = this.f210505d;
        zd2.d4 d4Var = (zd2.d4) k4Var.c(zd2.d4.class);
        String string = micPkInfo.getString(2);
        th1 th1Var = (th1) micPkInfo.getCustom(3);
        String headUrl = (th1Var == null || (finderContact5 = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact5.getHeadUrl();
        th1 th1Var2 = (th1) micPkInfo.getCustom(3);
        String username = (th1Var2 == null || (finderContact4 = (FinderContact) th1Var2.getCustom(0)) == null) ? null : finderContact4.getUsername();
        th1 th1Var3 = (th1) micPkInfo.getCustom(3);
        d4Var.v4(new xd2.p(string, headUrl, username, (th1Var3 == null || (finderContact3 = (FinderContact) th1Var3.getCustom(0)) == null) ? null : finderContact3.getNickname(), 2, micPkInfo.getString(0), null, true, micPkInfo.getInteger(6), null, null, 0, 0, false, null, false, 0L, (th1) micPkInfo.getCustom(3), false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147352064, null));
        ((zd2.d4) k4Var.c(zd2.d4.class)).C = 4;
        com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "checkLinkMicStateWhenJoin has unfinished mic pk, will close. curPkUser:" + ((zd2.d4) k4Var.c(zd2.d4.class)).V3(), null);
        th1 th1Var4 = (th1) micPkInfo.getCustom(3);
        String username2 = (th1Var4 == null || (finderContact2 = (FinderContact) th1Var4.getCustom(0)) == null) ? null : finderContact2.getUsername();
        zb2.h hVar = zb2.h.f443354a;
        hVar.d(username2);
        hVar.f();
        k4 k4Var2 = this.f210505d;
        th1 th1Var5 = (th1) micPkInfo.getCustom(3);
        k4.o(k4Var2, (th1Var5 == null || (finderContact = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact.getUsername(), false, false, null, 14, null);
        return oh5.f0.f319900a;
    }
}
