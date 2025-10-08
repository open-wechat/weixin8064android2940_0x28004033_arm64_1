package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.LinkedList;
import wq4.u46;
import wq4.v46;

/* loaded from: classes13.dex */
public class h3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Integer f140798d;

    /* renamed from: e */
    public final /* synthetic */ boolean f140799e;

    /* renamed from: f */
    public final /* synthetic */ i4 f140800f;

    public h3(i4 i4Var, Integer num, boolean z16) {
        this.f140800f = i4Var;
        this.f140798d = num;
        this.f140799e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140800f;
        int i16 = i4Var.f140832n;
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: not in room, status: %d", Integer.valueOf(i16));
            return;
        }
        Integer num = this.f140798d;
        if (num.intValue() < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: no subscribers, return,  status: %d", Integer.valueOf(i4Var.f140832n));
            return;
        }
        int i17 = this.f140799e ? 640 : 480;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        v46 v46Var = new v46();
        v46Var.f412242d = num.intValue();
        v46Var.f412243e = i17;
        int iX = i4Var.x(num.intValue());
        if (iX == 102 || iX == 101) {
            linkedList2.add(v46Var);
        } else {
            linkedList.add(v46Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "subscribeOneByUserMid, videoMembers memberId:%d", num);
        u46 u46Var = i4Var.L1;
        u46Var.f411330d = linkedList;
        if (iX == 102 || iX == 101) {
            v46Var.f412243e = 240;
        }
        u46Var.f411331e = linkedList2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: subscribeOneByUserMid, videoMembers %s", u46Var);
        g0.d(i4Var.L1);
    }
}
