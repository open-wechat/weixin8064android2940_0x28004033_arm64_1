package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.u46;
import wq4.v46;

/* loaded from: classes13.dex */
public class g3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f140790d;

    /* renamed from: e */
    public final /* synthetic */ boolean f140791e;

    /* renamed from: f */
    public final /* synthetic */ i4 f140792f;

    public g3(i4 i4Var, ArrayList arrayList, boolean z16) {
        this.f140792f = i4Var;
        this.f140790d = arrayList;
        this.f140791e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140792f;
        int i16 = i4Var.f140832n;
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: not in room, status: %d", Integer.valueOf(i16));
            return;
        }
        ArrayList arrayList = this.f140790d;
        if (arrayList == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: no subscribers, return,  status: %d", Integer.valueOf(i16));
            return;
        }
        int size = arrayList.size();
        boolean z16 = this.f140791e;
        if (size != 1 || z16) {
            int i17 = z16 ? 640 : 480;
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                v46 v46Var = new v46();
                v46Var.f412242d = num.intValue();
                v46Var.f412243e = i17;
                int iX = i4Var.x(num.intValue());
                if (iX == 102 || iX == 101) {
                    v46Var.f412243e = 240;
                    linkedList2.add(v46Var);
                } else {
                    linkedList.add(v46Var);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "subscribeByUserMids, videoMembers memberId:%d", num);
            }
            u46 u46Var = i4Var.L1;
            u46Var.f411330d = linkedList;
            u46Var.f411331e = linkedList2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: subscribeByUserMids, videoMembers %s", u46Var);
            g0.d(i4Var.L1);
            return;
        }
        int i18 = i4Var.f140832n;
        if (i18 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "steve: not in room, status: %d", Integer.valueOf(i18));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayListA = i4Var.f140822f.a();
        if (arrayListA == null || arrayListA.size() == 0) {
            return;
        }
        LinkedList linkedList3 = new LinkedList();
        LinkedList linkedList4 = new LinkedList();
        Iterator it5 = arrayListA.iterator();
        while (it5.hasNext()) {
            w wVar = (w) it5.next();
            if (i4Var.f140855y0.equals(wVar.f141041c)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "subscribeAll, skip myself memberId:%d,memberName%s", Integer.valueOf(wVar.f141039a), wVar.f141041c);
            } else {
                int i19 = wVar.f141039a;
                v46 v46Var2 = new v46();
                v46Var2.f412242d = i19;
                v46Var2.f412243e = 480;
                int iX2 = i4Var.x(i19);
                if (iX2 == 102 || iX2 == 101) {
                    v46Var2.f412243e = 240;
                    linkedList4.add(v46Var2);
                } else {
                    linkedList3.add(v46Var2);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "subscribeAll, videoMembers memberId:%d,memberName%s", Integer.valueOf(i19), wVar.f141041c);
            }
        }
        u46 u46Var2 = i4Var.L1;
        u46Var2.f411330d = linkedList3;
        u46Var2.f411331e = linkedList4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: subscribe, videoMembers %s", arrayList2);
        g0.d(u46Var2);
    }
}
