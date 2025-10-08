package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.u46;
import wq4.v46;

/* loaded from: classes13.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f140777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f140778e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f140779f;

    public f3(i4 i4Var, ArrayList arrayList, ArrayList arrayList2) {
        this.f140779f = i4Var;
        this.f140777d = arrayList;
        this.f140778e = arrayList2;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140779f;
        int i16 = i4Var.f140832n;
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: not in room, status: %d", Integer.valueOf(i16));
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = this.f140777d.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            w wVarB = i4Var.f140822f.b(str);
            if (wVarB != null) {
                int i17 = wVarB.f141039a;
                v46 v46Var = new v46();
                v46Var.f412242d = i17;
                v46Var.f412243e = 480;
                int iX = i4Var.x(i17);
                if (iX == 102 || iX == 101) {
                    v46Var.f412243e = 240;
                    linkedList2.add(v46Var);
                } else {
                    linkedList.add(v46Var);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "subscribeByUserList, small memberId:%d,memberName:%s,len:%d", Integer.valueOf(i17), str, Integer.valueOf(v46Var.f412243e));
            }
        }
        Iterator it5 = this.f140778e.iterator();
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            w wVarB2 = i4Var.f140822f.b(str2);
            if (wVarB2 != null) {
                int i18 = wVarB2.f141039a;
                v46 v46Var2 = new v46();
                v46Var2.f412242d = i18;
                v46Var2.f412243e = 640;
                int iX2 = i4Var.x(i18);
                if (iX2 == 102 || iX2 == 101) {
                    v46Var2.f412243e = 1920;
                    linkedList2.add(v46Var2);
                } else {
                    linkedList.add(v46Var2);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "subscribeByUserList, small memberId:%d,memberName:%s,len:%d", Integer.valueOf(i18), str2, Integer.valueOf(v46Var2.f412243e));
            }
        }
        u46 u46Var = i4Var.L1;
        u46Var.f411330d = linkedList;
        u46Var.f411331e = linkedList2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: subscribeByUsernames, videoMembers %s", u46Var);
        g0.d(i4Var.L1);
    }
}
