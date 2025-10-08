package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.nn6;
import wq4.s40;
import wq4.t40;

/* loaded from: classes13.dex */
public class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t40 f140947e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r2 f140948f;

    public q2(r2 r2Var, int i16, t40 t40Var) {
        this.f140948f = r2Var;
        this.f140946d = i16;
        this.f140947e = t40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f140946d;
        boolean z16 = i16 == 0;
        r2 r2Var = this.f140948f;
        t40 t40Var = this.f140947e;
        if (t40Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "roomInfo is NULL, errcode:%d", Integer.valueOf(i16));
            r2Var.f140956a.f140979e.Y.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "add member error.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "addmember errcode:%d, roomid:%d, selfmemberid:%d, selfname:%s, groupid:%s", Integer.valueOf(i16), Long.valueOf(t40Var.f410452d), Integer.valueOf(t40Var.f410454f), r2Var.f140956a.f140979e.f140855y0, t40Var.f410453e);
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = t40Var.f410455g;
        Iterator it = linkedList2.iterator();
        while (it.hasNext()) {
            s40 s40Var = (s40) it.next();
            nn6 nn6Var = new nn6();
            nn6Var.f405853d = s40Var.f409579e;
            nn6Var.f405854e = s40Var.f409578d;
            nn6Var.f405855f = s40Var.f409581g;
            linkedList.add(nn6Var);
        }
        s2 s2Var = r2Var.f140956a;
        LinkedList linkedListK = i4.k(s2Var.f140979e, linkedList, 4);
        if (linkedListK.size() == linkedList2.size()) {
            s2Var.f140979e.Y.f(linkedListK);
            return;
        }
        if (!linkedListK.isEmpty()) {
            s2Var.f140979e.Y.f(linkedListK);
        }
        s2Var.f140979e.Y.getClass();
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "add member ok.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILink2MtCallBack", "add member error.", null);
        }
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "add fail %d", Integer.valueOf(i16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "danialguo add success, roomid:%d selfmemberid:%d ", Long.valueOf(t40Var.f410452d), Integer.valueOf(t40Var.f410454f));
        }
    }
}
