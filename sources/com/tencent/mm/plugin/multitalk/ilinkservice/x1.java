package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.j40;
import wq4.k40;

/* loaded from: classes13.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k40 f141055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f141056e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1 f141057f;

    public x1(y1 y1Var, k40 k40Var, int i16) {
        this.f141057f = y1Var;
        this.f141055d = k40Var;
        this.f141056e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        k40 k40Var = this.f141055d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "update avmembers, imroomid:%d roomid:%d memberList:%s", Long.valueOf(k40Var.f402872d), Long.valueOf(k40Var.f402873e), k40Var.f402874f);
        y1 y1Var = this.f141057f;
        if (y1Var.f141060a.f140832n != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: not in room. do not notify", null);
            return;
        }
        if (this.f141056e != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "hy: invalid avmember list change. will ignore", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = k40Var.f402874f.iterator();
        while (it.hasNext()) {
            j40 j40Var = (j40) it.next();
            if ((j40Var.f402073e & 2) != 0) {
                arrayList.add(Integer.valueOf(j40Var.f402072d));
            }
            int i16 = j40Var.f402073e;
            if ((i16 & 4) != 0 || (i16 & 8) != 0) {
                arrayList2.add(Integer.valueOf(j40Var.f402072d));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "avmemberchange, mid:%d, avstatus:%d", Integer.valueOf(j40Var.f402072d), Integer.valueOf(j40Var.f402073e));
        }
        i4 i4Var = y1Var.f141060a;
        if (!i4Var.K1) {
            i4Var.Y.e(i4Var.f140822f, k40Var.f402874f);
        }
        i4 i4Var2 = y1Var.f141060a;
        LinkedList linkedList = k40Var.f402874f;
        i4Var2.I1 = linkedList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "update avmembers, cachedMemberList:%s", linkedList);
    }
}
