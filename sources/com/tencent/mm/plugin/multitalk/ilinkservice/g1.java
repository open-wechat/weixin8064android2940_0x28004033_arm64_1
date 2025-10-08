package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.nn6;
import wq4.s40;
import wq4.t40;

/* loaded from: classes13.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f140785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f140786e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f140787f;

    public g1(h1 h1Var, t40 t40Var, int i16) {
        this.f140787f = h1Var;
        this.f140785d = t40Var;
        this.f140786e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        LinkedList linkedList = new LinkedList();
        t40 t40Var = this.f140785d;
        Iterator it = t40Var.f410455g.iterator();
        while (it.hasNext()) {
            s40 s40Var = (s40) it.next();
            nn6 nn6Var = new nn6();
            nn6Var.f405853d = s40Var.f409579e;
            nn6Var.f405854e = s40Var.f409578d;
            nn6Var.f405855f = s40Var.f409581g;
            linkedList.add(nn6Var);
        }
        h1 h1Var = this.f140787f;
        LinkedList linkedListK = i4.k(h1Var.f140796a, linkedList, 4);
        if (linkedListK.size() == linkedList.size() && !linkedListK.isEmpty()) {
            i4.m(h1Var.f140796a, true);
            u4 u4Var = h1Var.f140796a.Z;
            if (u4Var != null) {
                u4Var.a(this.f140786e, null);
                return;
            }
            return;
        }
        if (!linkedListK.isEmpty()) {
            h1Var.f140796a.Y.f(linkedListK);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "invite success, roomid:%d, selfmemberid:%d, selfname:%s", Long.valueOf(t40Var.f410452d), Integer.valueOf(t40Var.f410454f), h1Var.f140796a.f140855y0);
        i4 i4Var = h1Var.f140796a;
        i4Var.f140832n = 1;
        c0 c0Var = i4Var.f140822f;
        c0Var.f140717b = t40Var.f410452d;
        c0Var.f140721f = i4Var.f140855y0;
        String str = t40Var.f410453e;
        i4Var.f140838q1 = str;
        c0Var.f140723h = str;
        i4Var.getClass();
        i4 i4Var2 = h1Var.f140796a;
        i4Var2.f140825g2 = true;
        c cVar = i4Var2.Y;
        c0 c0Var2 = i4Var2.f140822f;
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new k(cVar, c0Var2));
    }
}
