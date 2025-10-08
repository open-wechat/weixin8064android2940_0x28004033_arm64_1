package com.tencent.mm.plugin.multitalk.ilinkservice;

import wq4.y40;

/* loaded from: classes13.dex */
public class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y40 f140874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u3 f140875e;

    public k3(u3 u3Var, y40 y40Var) {
        this.f140875e = u3Var;
        this.f140874d = y40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        u3 u3Var = this.f140875e;
        u3Var.f141031c.Y.getClass();
        com.tencent.mm.plugin.multitalk.model.e3.Ba().getClass();
        h83.b bVarMa = com.tencent.mm.plugin.multitalk.model.e3.ma();
        String str2 = u3Var.f141029a;
        wv0.j jVarX0 = bVarMa.x0(str2);
        if (jVarX0 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "getMultiTalkBannerCreator, roomid:" + jVarX0.field_roomId + " wxgroupid:" + str2 + ", creatorName:" + jVarX0.field_inviteUserName, null);
            str = jVarX0.field_inviteUserName;
        } else {
            str = null;
        }
        y40 y40Var = this.f140874d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "join success, imroomid:%d, roomid:%d, selfmemberid:%d, createName:%s", Long.valueOf(y40Var.f414886d), Long.valueOf(y40Var.f414887e), Integer.valueOf(y40Var.f414889g), str);
        i4 i4Var = u3Var.f141031c;
        i4Var.f140832n = 1;
        long j16 = y40Var.f414886d;
        c0 c0Var = i4Var.f140822f;
        c0Var.f140718c = j16;
        c0Var.f140717b = y40Var.f414887e;
        c0Var.f140721f = str;
        c0Var.f140723h = u3Var.f141030b;
        c0Var.f140719d = str2;
        i4Var.f140825g2 = true;
        if (i4Var.f140823f2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: join success! launch activity first!!!", null);
            i4Var.Y.b(i4Var.f140822f);
        }
        i4Var.U(new j3(this));
    }
}
